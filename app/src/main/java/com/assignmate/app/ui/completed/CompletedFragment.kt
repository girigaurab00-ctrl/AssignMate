package com.assignmate.app.ui.completed

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.assignmate.app.AssignMateApplication
import com.assignmate.app.databinding.FragmentCompletedBinding
import com.assignmate.app.ui.adapter.CompletedAdapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CompletedFragment : Fragment() {
    private var _binding: FragmentCompletedBinding? = null
    private val binding get() = _binding!!
    private val assignmentRepo by lazy { (requireActivity().application as AssignMateApplication).assignmentRepository }

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, b: Bundle?): View {
        _binding = FragmentCompletedBinding.inflate(inflater, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerCompleted.layoutManager = LinearLayoutManager(requireContext())
        val adapter = CompletedAdapter()
        binding.recyclerCompleted.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            assignmentRepo.completed.collectLatest { adapter.submitList(it) }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
