package com.assignmate.app.ui.addassignment

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.assignmate.app.AssignMateApplication
import com.assignmate.app.R
import com.assignmate.app.data.entity.AssignmentEntity
import com.assignmate.app.data.entity.CourseEntity
import com.assignmate.app.databinding.FragmentAddAssignmentBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar

class AddAssignmentFragment : Fragment() {
    private var _binding: FragmentAddAssignmentBinding? = null
    private val binding get() = _binding!!
    private val courseRepo by lazy { (requireActivity().application as AssignMateApplication).courseRepository }
    private val assignmentRepo by lazy { (requireActivity().application as AssignMateApplication).assignmentRepository }
    private val args: AddAssignmentFragmentArgs by navArgs()

    // Latest course list shown in the spinner, and the assignment being edited (null when adding)
    private var courses: List<CourseEntity> = emptyList()
    private var editing: AssignmentEntity? = null

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, b: Bundle?): View {
        _binding = FragmentAddAssignmentBinding.inflate(inflater, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etDueDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(requireContext(), { _, y, m, d ->
                binding.etDueDate.setText("${y}-${String.format("%02d", m + 1)}-${String.format("%02d", d)}")
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        // Edit mode: load the existing assignment and fill the form
        if (args.assignmentId != -1L) {
            viewLifecycleOwner.lifecycleScope.launch {
                assignmentRepo.getById(args.assignmentId)?.let { a ->
                    editing = a
                    binding.etTitle.setText(a.title)
                    binding.etDueDate.setText(a.dueDate)
                    binding.etNotes.setText(a.notes)
                    binding.rgPriority.check(
                        when (a.priority) {
                            "HIGH" -> R.id.rb_high
                            "LOW" -> R.id.rb_low
                            else -> R.id.rb_medium
                        }
                    )
                    selectCourse(a.courseId)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            courseRepo.allCourses.collectLatest { list ->
                courses = list
                val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, list.map { it.name })
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                binding.spinnerCourse.adapter = adapter
                editing?.let { selectCourse(it.courseId) }
            }
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etTitle.text?.toString()?.trim() ?: ""
            val due = binding.etDueDate.text?.toString()?.trim() ?: ""
            val notes = binding.etNotes.text?.toString()?.trim() ?: ""
            if (name.isEmpty() || due.isEmpty()) {
                Toast.makeText(requireContext(), "Title and due date required", Toast.LENGTH_SHORT).show(); return@setOnClickListener
            }
            // Every assignment must belong to a course (foreign key), so stop here if none exist yet
            val pos = binding.spinnerCourse.selectedItemPosition
            val course = courses.getOrNull(pos)
            if (course == null) {
                Toast.makeText(requireContext(), "Add a course first (Courses tab)", Toast.LENGTH_LONG).show(); return@setOnClickListener
            }
            val priority = when (binding.rgPriority.checkedRadioButtonId) {
                R.id.rb_high -> "HIGH"; R.id.rb_low -> "LOW"; else -> "MEDIUM"
            }
            viewLifecycleOwner.lifecycleScope.launch {
                val existing = editing
                if (existing != null) {
                    assignmentRepo.update(existing.copy(title = name, courseId = course.courseId, dueDate = due, priority = priority, notes = notes))
                } else {
                    assignmentRepo.insert(AssignmentEntity(title = name, courseId = course.courseId, dueDate = due, priority = priority, notes = notes))
                }
                findNavController().popBackStack()
            }
        }

        binding.btnCancel.setOnClickListener { findNavController().popBackStack() }
    }

    private fun selectCourse(courseId: Long) {
        val index = courses.indexOfFirst { it.courseId == courseId }
        if (index >= 0) binding.spinnerCourse.setSelection(index)
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
