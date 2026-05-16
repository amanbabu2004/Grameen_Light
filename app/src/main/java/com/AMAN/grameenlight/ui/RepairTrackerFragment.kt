package com.AMAN.grameenlight.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.AMAN.grameenlight.MainActivity
import com.AMAN.grameenlight.databinding.FragmentRepairTrackerBinding
import com.AMAN.grameenlight.viewmodel.PoleViewModel

class RepairTrackerFragment : Fragment() {

    private var _binding: FragmentRepairTrackerBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PoleViewModel
    private lateinit var adapter: ComplaintAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRepairTrackerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = (activity as MainActivity).poleViewModel

        adapter = ComplaintAdapter()

        binding.recyclerViewComplaints.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewComplaints.adapter = adapter

        viewModel.allComplaints.observe(viewLifecycleOwner) { complaints ->
            adapter.submitList(complaints)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}