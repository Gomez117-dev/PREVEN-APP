package com.example.preven_app.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityCreatePersonalChatBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ChatContactDto
import kotlinx.coroutines.launch

class CreatePersonalChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreatePersonalChatBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreatePersonalChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val profs = arrayOf("Juan Carlos Rivera", "Lorena Diaz", "Ana López", "Carlos Mendoza")
        val profAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, profs)
        binding.actvProfesional.setAdapter(profAdapter)

        val roles = arrayOf("Psicólogo", "Ginecóloga", "Pediatra", "Médico General")
        val roleAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, roles)
        binding.actvProfesion.setAdapter(roleAdapter)

        binding.btnCrearChat.setOnClickListener {
            val profName = binding.actvProfesional.text.toString()
            val profRole = binding.actvProfesion.text.toString()
            val topic = binding.etTemaChat.text.toString().trim()

            if (topic.isEmpty()) {
                Toast.makeText(this, "Por favor escribe un tema para el chat", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val dto = ChatContactDto("new", profName, profRole, "Disponible")
                    ApiClient.apiService.createChat(dto)
                } catch (e: Exception) {
                    // TODO: conectar backend - Fallback
                }
                UiNavigation.openMeetingChat(this@CreatePersonalChatActivity)
                finish()
            }
        }

        binding.btnVolver.setOnClickListener {
            finish()
        }
    }
}