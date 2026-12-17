package com.assignmate.app.ui.detail

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.assignmate.app.AssignMateApplication
import com.assignmate.app.R
import com.assignmate.app.databinding.FragmentDetailBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val assignmentRepo by lazy { (requireActivity().application as AssignMateApplication).assignmentRepository }
    private val courseRepo by lazy { (requireActivity().application as AssignMateApplication).courseRepository }
    private val args: DetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, b: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val id = args.assignmentId

        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            val a = assignmentRepo.getById(id)
            if (a != null) {
                val course = courseRepo.getById(a.courseId)
                withContext(Dispatchers.Main) {
                    binding.tvTitle.text = a.title
                    binding.tvCourse.text = course?.name ?: "Unknown"
                    binding.tvDueDate.text = "Due: ${a.dueDate}"
                    binding.tvPriority.text = a.priority
                    binding.tvStatus.text = a.status
                    binding.tvNotes.text = a.notes
                }
            }
        }

        binding.btnMarkComplete.setOnClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                assignmentRepo.markComplete(id, LocalDate.now().toString())
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Marked complete!", Toast.LENGTH_SHORT).show()
                    findNavController().popBackStack()
                }
            }
        }

        binding.btnDelete.setOnClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                val a = assignmentRepo.getById(id)
                a?.let {
                    assignmentRepo.update(it.copy(status = "DELETED"))
                    withContext(Dispatchers.Main) { findNavController().popBackStack() }
                }
            }
        }

        binding.btnEdit.setOnClickListener {
            val dir = DetailFragmentDirections.actionDetailToAddAssignment(id)
            findNavController().navigate(dir)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
