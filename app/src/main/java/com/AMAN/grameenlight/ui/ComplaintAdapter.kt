package com.AMAN.grameenlight.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.AMAN.grameenlight.R
import com.AMAN.grameenlight.model.Complaint

class ComplaintAdapter :
    ListAdapter<Complaint, ComplaintAdapter.ComplaintViewHolder>(DiffCallback()) {

    inner class ComplaintViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvComplaintId: TextView = itemView.findViewById(R.id.tvComplaintId)
        val tvPoleName: TextView = itemView.findViewById(R.id.tvComplaintPole)
        val tvRepairStatus: TextView = itemView.findViewById(R.id.tvRepairStatus)
        val tvReportedStatus: TextView = itemView.findViewById(R.id.tvReportedStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComplaintViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_complaint, parent, false)
        return ComplaintViewHolder(view)
    }

    override fun onBindViewHolder(holder: ComplaintViewHolder, position: Int) {
        val complaint = getItem(position)
        holder.tvComplaintId.text = "🎫 ${complaint.complaintId}"
        holder.tvPoleName.text = "📍 ${complaint.poleName}"
        holder.tvReportedStatus.text = "Issue: ${complaint.reportedStatus}"

        val (statusText, color) = when (complaint.repairStatus) {
            "Assigned" -> Pair("🔧 Assigned", "#F57F17")
            "Fixed" -> Pair("✅ Fixed", "#2E7D32")
            else -> Pair("📋 Reported", "#1565C0")
        }
        holder.tvRepairStatus.text = statusText
        holder.tvRepairStatus.setTextColor(android.graphics.Color.parseColor(color))
    }

    class DiffCallback : DiffUtil.ItemCallback<Complaint>() {
        override fun areItemsTheSame(oldItem: Complaint, newItem: Complaint) =
            oldItem.complaintId == newItem.complaintId
        override fun areContentsTheSame(oldItem: Complaint, newItem: Complaint) =
            oldItem == newItem
    }
}