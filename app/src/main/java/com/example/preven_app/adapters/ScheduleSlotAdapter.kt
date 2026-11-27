package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemScheduleSlotBinding
import com.example.preven_app.network.ScheduleSlotDto

class ScheduleSlotAdapter(
    private var items: List<ScheduleSlotDto>,
    private val onBookClick: (ScheduleSlotDto) -> Unit
) : RecyclerView.Adapter<ScheduleSlotAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemScheduleSlotBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemScheduleSlotBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvHoraSlot.text = item.hora
        holder.binding.tvEstadoDisponibilidad.text = if (item.disponible) "Disponible" else "Reservada"
        holder.binding.btnAgendarSlot.isEnabled = item.disponible
        holder.binding.btnAgendarSlot.setOnClickListener { onBookClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ScheduleSlotDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}