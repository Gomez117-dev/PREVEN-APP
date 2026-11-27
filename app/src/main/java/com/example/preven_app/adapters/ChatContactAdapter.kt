package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemChatContactBinding
import com.example.preven_app.network.ChatContactDto

class ChatContactAdapter(
    private var items: List<ChatContactDto>,
    private val onItemClick: (ChatContactDto) -> Unit
) : RecyclerView.Adapter<ChatContactAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemChatContactBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChatContactBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNombreContacto.text = item.nombre
        holder.binding.tvRolContacto.text = item.rol
        holder.binding.tvEstadoDisponibilidad.text = item.disponibilidad
        holder.binding.cardChatContacto.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ChatContactDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}