package com.AMAN.grameenlight.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.AMAN.grameenlight.MainActivity
import com.AMAN.grameenlight.databinding.FragmentPoleMapBinding
import com.AMAN.grameenlight.model.Pole
import com.AMAN.grameenlight.viewmodel.PoleViewModel

class PoleMapFragment : Fragment() {

    private var _binding: FragmentPoleMapBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PoleViewModel
    private lateinit var adapter: PoleAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPoleMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = (activity as MainActivity).poleViewModel

        adapter = PoleAdapter { pole ->
            showStatusDialog(pole)
        }

        binding.recyclerViewPoles.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewPoles.adapter = adapter

        viewModel.allPoles.observe(viewLifecycleOwner) { poles ->
            adapter.submitList(poles)
            val reportCount = poles.count { it.status != "Working" }
            binding.tvComplaintCount.text = "Reports: $reportCount"
            val energySaved = reportCount * 0.4
            binding.tvEnergySaved.text = "⚡ Energy Saved: ${"%.1f".format(energySaved)} kWh"
        }
    }

    private fun showStatusDialog(pole: Pole) {
        val statuses = arrayOf("✅ Working", "🔴 Fused", "🌞 Burning in Day")
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Report: ${pole.name}")
            .setItems(statuses) { _, which ->
                val status = when (which) {
                    0 -> "Working"
                    1 -> "Fused"
                    else -> "Burning in Day"
                }
                viewModel.reportPoleStatus(pole, status)
                Toast.makeText(requireContext(),
                    "✅ Reported! Complaint ID generated.", Toast.LENGTH_LONG).show()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
