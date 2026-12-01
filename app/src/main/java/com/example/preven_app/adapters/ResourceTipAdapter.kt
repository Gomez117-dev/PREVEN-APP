package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemChatbotMessageBinding
import com.example.preven_app.models.TipItem
import com.example.preven_app.network.TipDto

class ResourceTipAdapter(
    private var items: List<TipDto>,
    private val onItemClick: (TipDto) -> Unit
) : RecyclerView.Adapter<ResourceTipAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemChatbotMessageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChatbotMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvPreguntaMensaje.text = item.titulo
        holder.binding.tvRespuestaMensaje.text = item.descripcion
        holder.binding.cardBurbujaChatbot.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<TipDto>) {
        items = newItems
        notifyDataSetChanged()
    }

    fun updateFromDjango(newItems: List<TipItem>) {
        items = newItems.map {
            TipDto(
                id = it.id?.toString(),
                titulo = it.titulo ?: "",
                descripcion = it.contenido ?: "",
                categoria = it.categoria ?: "",
                fuenteEnlace = it.fuente ?: "",
                autor = it.autor
            )
        }
        notifyDataSetChanged()
    }
}
