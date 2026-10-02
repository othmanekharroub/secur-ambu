package com.example.securambu

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.securambu.databinding.ItemInterventionBinding

class InterventionAdapter : ListAdapter<Intervention, InterventionAdapter.InterventionViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InterventionViewHolder {
        val binding = ItemInterventionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return InterventionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InterventionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class InterventionViewHolder(private val binding: ItemInterventionBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(intervention: Intervention) {
            binding.tvDate.text = "${intervention.date} - ${intervention.heure}"
            binding.tvAdresse.text = intervention.adresse
            binding.tvStatut.text = intervention.statut
            binding.tvDistance.text = "${intervention.distance} • ${intervention.duree}"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Intervention>() {
        override fun areItemsTheSame(oldItem: Intervention, newItem: Intervention) =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Intervention, newItem: Intervention) =
            oldItem == newItem
    }
}