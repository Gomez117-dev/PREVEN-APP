package com.example.preven_app.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.ChatContactAdapter
import com.example.preven_app.databinding.ActivityChatsListBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.ChatContactDto
import kotlinx.coroutines.launch
import retrofit2.Response

class ChatsListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatsListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatsListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val chatTypes = arrayOf("Chats personales", "Chats grupales")
        val typeAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, chatTypes)
        binding.actvTipoChat.setAdapter(typeAdapter)

        binding.btnCrearChat.setOnClickListener {
            UiNavigation.openCreatePersonalChat(this)
        }

        val defaultChats = listOf(
            ChatContactDto("1", "Juan Carlos Rivera", "Psicólogo", "Disponible"),
            ChatContactDto("2", "Lorena Diaz", "Ginecóloga", "No disponible")
        )

        val adapter = ChatContactAdapter(defaultChats) {
            UiNavigation.openMeetingChat(this)
        }

        binding.rvChats.adapter = adapter

        // Fetch chats list from backend
        lifecycleScope.launch {
            try {
                val res: Response<ApiResponse<List<ChatContactDto>>> = ApiClient.apiService.getChats()
                if (res.isSuccessful) {
                    val list = res.body()?.data
                    if (!list.isNullOrEmpty()) {
                        adapter.updateData(list)
                    }
                }
            } catch (_: Exception) {
                // TODO: conectar backend - Fallback
            }
        }
    }
}