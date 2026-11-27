package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.ChatMessageAdapter
import com.example.preven_app.databinding.ActivityMeetingChatBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ChatMessageDto
import com.example.preven_app.network.SessionManager
import kotlinx.coroutines.launch

class MeetingChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMeetingChatBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMeetingChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val defaultMessages = listOf(
            ChatMessageDto("1", "chat_1", "Dr. Juan Carlos Rivera", "Hola, bienvenido a la consulta de orientación. ¿En qué te puedo colaborar hoy?", "10:00 am"),
            ChatMessageDto("2", "chat_1", SessionManager.getUserName(), "Hola doctor, quisiera hacerle una consulta sobre mis controles prenatales.", "10:02 am")
        )

        val adapter = ChatMessageAdapter(defaultMessages)
        binding.rvMensajes.adapter = adapter

        binding.btnVerInfoReunion.setOnClickListener {
            UiNavigation.openMeetingsManagement(this)
        }

        binding.btnEnviarMensaje.setOnClickListener {
            val text = binding.etMensajeChat.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(this, "Escribe un mensaje antes de enviar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newMsg = ChatMessageDto(
                remitente = SessionManager.getUserName(),
                mensaje = text,
                hora = "Ahora"
            )
            adapter.addMessage(newMsg)
            binding.etMensajeChat.setText("")
            binding.rvMensajes.smoothScrollToPosition(adapter.itemCount - 1)

            lifecycleScope.launch {
                try {
                    ApiClient.apiService.sendMessage(newMsg)
                } catch (e: Exception) {
                    // TODO: conectar backend - Fallback
                }
            }
        }
    }
}