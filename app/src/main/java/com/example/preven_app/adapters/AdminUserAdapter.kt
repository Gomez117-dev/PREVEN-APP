package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemAdminUserRowBinding
import com.example.preven_app.network.UserProfile

class AdminUserAdapter(
    private var items: List<UserProfile>,
    private val onEditClick: (UserProfile) -> Unit,
    private val onUpdateClick: (UserProfile) -> Unit
) : RecyclerView.Adapter<AdminUserAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemAdminUserRowBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAdminUserRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvNombreUser.text = item.nombres
        holder.binding.tvApellidoUser.text = item.apellidos
        holder.binding.tvCorreoUser.text = item.correo
        holder.binding.btnEditar.setOnClickListener { onEditClick(item) }
        holder.binding.btnActualizar.setOnClickListener { onUpdateClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<UserProfile>) {
        items = newItems
        notifyDataSetChanged()
    }
}