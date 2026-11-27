package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemChatMessageBinding
import com.example.preven_app.network.ChatMessageDto

class ChatMessageAdapter(
    private var items: List<ChatMessageDto>
) : RecyclerView.Adapter<ChatMessageAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemChatMessageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChatMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvMensajeChat.text = item.mensaje
        holder.binding.tvHoraMensaje.text = item.hora
    }

    override fun getItemCount(): Int = items.size

    fun addMessage(message: ChatMessageDto) {
        val list = items.toMutableList()
        list.add(message)
        items = list
        notifyItemInserted(items.size - 1)
    }

    fun updateData(newItems: List<ChatMessageDto>) {
        items = newItems
        notifyDataSetChanged()
    }
}