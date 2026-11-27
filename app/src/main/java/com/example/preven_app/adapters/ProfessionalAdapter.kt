package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemProfessionalCardBinding
import com.example.preven_app.network.ProfessionalDto

class ProfessionalAdapter(
    private var items: List<ProfessionalDto>,
    private val onItemClick: (ProfessionalDto) -> Unit
) : RecyclerView.Adapter<ProfessionalAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemProfessionalCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProfessionalCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNombreProfesional.text = item.nombre
        holder.binding.tvEspecialidadProfesional.text = item.especialidad
        holder.binding.tvUbicacionProfesional.text = item.ubicacion
        holder.binding.btnContactarProfesional.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ProfessionalDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}