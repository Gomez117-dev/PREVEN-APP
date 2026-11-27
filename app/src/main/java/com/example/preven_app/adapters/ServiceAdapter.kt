package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemServiceCardBinding
import com.example.preven_app.network.ServiceDto

class ServiceAdapter(
    private var items: List<ServiceDto>,
    private val onMapClick: (ServiceDto) -> Unit,
    private val onCallClick: (ServiceDto) -> Unit,
    private val onChatClick: (ServiceDto) -> Unit
) : RecyclerView.Adapter<ServiceAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemServiceCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemServiceCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNombreServicio.text = item.nombre
        holder.binding.tvCategoriaServicio.text = item.categoria
        holder.binding.tvDescripcionServicio.text = item.descripcion
        holder.binding.btnVerMapa.setOnClickListener { onMapClick(item) }
        holder.binding.btnLlamar.setOnClickListener { onCallClick(item) }
        holder.binding.btnAbrirChat.setOnClickListener { onChatClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ServiceDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}