package com.example.securambu

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.securambu.databinding.ItemDemandeBinding

data class Demande(
    val id: String,
    val nomPatient: String,
    val distance: String,
    val urgent: Boolean = true
)

class DemandeAdapter(
    private val demandes: MutableList<Demande>,
    private val onAccepter: (Demande) -> Unit,
    private val onRefuser: (Demande) -> Unit
) : RecyclerView.Adapter<DemandeAdapter.DemandeViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DemandeViewHolder {
        val binding = ItemDemandeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DemandeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DemandeViewHolder, position: Int) {
        holder.bind(demandes[position])
    }

    override fun getItemCount() = demandes.size

    fun removeDemande(demande: Demande) {
        val index = demandes.indexOf(demande)
        if (index != -1) {
            demandes.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    inner class DemandeViewHolder(private val binding: ItemDemandeBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(demande: Demande) {
            binding.tvNomPatient.text = demande.nomPatient
            binding.tvDistance.text = demande.distance
            binding.tvUrgence.text = if (demande.urgent) "🚨 Urgent" else "⚡ Normal"

            binding.btnAccepter.setOnClickListener { onAccepter(demande) }
            binding.btnRefuser.setOnClickListener { onRefuser(demande) }
        }
    }
}