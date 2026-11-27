package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemProfessionalValidationBinding
import com.example.preven_app.network.ProfessionalDto

class ProfessionalValidationAdapter(
    private var items: List<ProfessionalDto>,
    private val onValidateClick: (ProfessionalDto) -> Unit
) : RecyclerView.Adapter<ProfessionalValidationAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemProfessionalValidationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProfessionalValidationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNombreProfesional.text = item.nombre
        holder.binding.tvEspecialidad.text = item.especialidad
        holder.binding.tvEstadoCuenta.text = "Estado: ${item.estado ?: "Pendiente"}"
        holder.binding.btnValidarCuenta.setOnClickListener { onValidateClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ProfessionalDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}