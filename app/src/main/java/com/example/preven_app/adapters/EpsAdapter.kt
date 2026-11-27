package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemEpsCardBinding
import com.example.preven_app.network.EpsDto

class EpsAdapter(
    private var items: List<EpsDto>,
    private val onCallClick: (EpsDto) -> Unit
) : RecyclerView.Adapter<EpsAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemEpsCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEpsCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNombreEps.text = item.nombre
        holder.binding.tvTipoEps.text = item.tipo
        holder.binding.btnLlamarEps.setOnClickListener { onCallClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<EpsDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}