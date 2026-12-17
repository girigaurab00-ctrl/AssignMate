package com.assignmate.app.ui.courses

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.assignmate.app.AssignMateApplication
import com.assignmate.app.R
import com.assignmate.app.databinding.FragmentCoursesBinding
import com.assignmate.app.ui.adapter.CourseAdapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CoursesFragment : Fragment() {
    private var _binding: FragmentCoursesBinding? = null
    private val binding get() = _binding!!
    private val courseRepo by lazy { (requireActivity().application as AssignMateApplication).courseRepository }
    private val assignmentRepo by lazy { (requireActivity().application as AssignMateApplication).assignmentRepository }

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, b: Bundle?): View {
        _binding = FragmentCoursesBinding.inflate(inflater, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerCourses.layoutManager = LinearLayoutManager(requireContext())
        val adapter = CourseAdapter { course ->
            val dir = CoursesFragmentDirections.actionCoursesToDashboardFiltered(course.courseId)
            findNavController().navigate(dir)
        }
        binding.recyclerCourses.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            courseRepo.allCourses.collectLatest { adapter.submitList(it) }
        }

        binding.fabAddCourse.setOnClickListener {
            val editText = android.widget.EditText(requireContext())
            editText.hint = "Course name"
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Add Course")
                .setView(editText)
                .setPositiveButton("Save") { _, _ ->
                    val name = editText.text.toString().trim()
                    if (name.isNotEmpty()) {
                        lifecycleScope.launch {
                            courseRepo.insert(com.assignmate.app.data.entity.CourseEntity(name = name))
                        }
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
