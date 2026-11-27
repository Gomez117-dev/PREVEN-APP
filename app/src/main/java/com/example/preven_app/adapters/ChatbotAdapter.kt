package com.example.preven_app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.preven_app.databinding.ItemChatbotMessageBinding

data class ChatbotMessage(val pregunta: String, val respuesta: String)

class ChatbotAdapter(
    private var items: List<ChatbotMessage>
) : RecyclerView.Adapter<ChatbotAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemChatbotMessageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChatbotMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvPreguntaMensaje.text = item.pregunta
        holder.binding.tvRespuestaMensaje.text = item.respuesta
    }

    override fun getItemCount(): Int = items.size

    fun addMessage(msg: ChatbotMessage) {
        val list = items.toMutableList()
        list.add(msg)
        items = list
        notifyItemInserted(items.size - 1)
    }
}