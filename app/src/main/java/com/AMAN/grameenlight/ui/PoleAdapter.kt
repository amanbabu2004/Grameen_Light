package com.AMAN.grameenlight.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.AMAN.grameenlight.R
import com.AMAN.grameenlight.model.Pole

class PoleAdapter(private val onClick: (Pole) -> Unit) :
    ListAdapter<Pole, PoleAdapter.PoleViewHolder>(DiffCallback()) {

    inner class PoleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvPoleName: TextView = itemView.findViewById(R.id.tvPoleName)
        val tvPoleStatus: TextView = itemView.findViewById(R.id.tvPoleStatus)
        val tvPoleId: TextView = itemView.findViewById(R.id.tvPoleId)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PoleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pole, parent, false)
        return PoleViewHolder(view)
    }

    override fun onBindViewHolder(holder: PoleViewHolder, position: Int) {
        val pole = getItem(position)
        holder.tvPoleName.text = pole.name
        holder.tvPoleId.text = "ID: ${pole.id}"

        val (emoji, color) = when (pole.status) {
            "Fused" -> Pair("🔴 Fused", "#D32F2F")
            "Burning in Day" -> Pair("🌞 Burning in Day", "#F57F17")
            else -> Pair("✅ Working", "#2E7D32")
        }
        holder.tvPoleStatus.text = emoji
        holder.tvPoleStatus.setTextColor(android.graphics.Color.parseColor(color))
        holder.itemView.setOnClickListener { onClick(pole) }
    }

    class DiffCallback : DiffUtil.ItemCallback<Pole>() {
        override fun areItemsTheSame(oldItem: Pole, newItem: Pole) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Pole, newItem: Pole) = oldItem == newItem
    }
}