package com.assignmate.app.ui.dashboard

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.assignmate.app.AssignMateApplication
import com.assignmate.app.R
import com.assignmate.app.databinding.FragmentDashboardBinding
import com.assignmate.app.ui.adapter.AssignmentAdapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val assignmentRepo by lazy { (requireActivity().application as AssignMateApplication).assignmentRepository }
    private val courseRepo by lazy { (requireActivity().application as AssignMateApplication).courseRepository }
    private val args: DashboardFragmentArgs by navArgs()
    private val adapter = AssignmentAdapter { assignment ->
        val dir = DashboardFragmentDirections.actionDashboardToDetail(assignment.assignmentId)
        findNavController().navigate(dir)
    }

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, b: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerDashboard.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerDashboard.adapter = adapter

        // courseId = -1 means "all courses"; a real id comes from tapping a course on the Courses tab
        val courseId = args.courseId
        val source = if (courseId != -1L) assignmentRepo.getPendingByCourse(courseId) else assignmentRepo.pending

        if (courseId != -1L) {
            viewLifecycleOwner.lifecycleScope.launch {
                val course = courseRepo.getById(courseId)
                binding.tvTitle.text = "Upcoming: ${course?.name ?: "Course"}"
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            source.collectLatest { adapter.submitList(it) }
        }

        binding.fabAddAssignment.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_addAssignmentFragment)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
