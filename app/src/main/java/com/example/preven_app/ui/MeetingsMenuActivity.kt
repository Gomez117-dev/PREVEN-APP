package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.databinding.ActivityMeetingsMenuBinding
import com.example.preven_app.navigation.UiNavigation

class MeetingsMenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMeetingsMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMeetingsMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.cardMenuProfesionales.setOnClickListener {
            UiNavigation.openProfessionalsManagement(this)
        }

        binding.cardMenuReuniones.setOnClickListener {
            UiNavigation.openMeetingsManagement(this)
        }

        binding.cardMenuEstadisticas.setOnClickListener {
            Toast.makeText(this, "Módulo de Estadísticas de Reuniones", Toast.LENGTH_SHORT).show()
        }

        binding.cardMenuConfiguracion.setOnClickListener {
            UiNavigation.openUserProfile(this)
        }

        binding.btnVolver.setOnClickListener {
            finish()
        }
    }
}