package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityMeetingsManagementBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.MeetingDto
import kotlinx.coroutines.launch

class MeetingsManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMeetingsManagementBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMeetingsManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnIrAlChat.setOnClickListener {
            UiNavigation.openMeetingChat(this)
        }

        binding.btnConfirmar.setOnClickListener {
            val titulo = binding.etTituloReunion.text.toString().trim()
            val tema = binding.etTemaReunion.text.toString().trim()
            val camara = binding.rbCamaraSi.isChecked

            if (titulo.isEmpty() || tema.isEmpty()) {
                Toast.makeText(this, "Por favor completa el título y tema de la reunión", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val dto = MeetingDto(titulo = titulo, tema = tema, camaraPermitida = camara)
                    ApiClient.apiService.createMeeting(dto)
                } catch (e: Exception) {
                    // TODO: conectar backend - Fallback
                }
                Toast.makeText(this@MeetingsManagementActivity, "Reunión creada exitosamente", Toast.LENGTH_SHORT).show()
                UiNavigation.openMeetingChat(this@MeetingsManagementActivity)
                finish()
            }
        }

        binding.btnVolver.setOnClickListener {
            finish()
        }
    }
}