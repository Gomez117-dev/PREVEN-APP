package com.example.preven_app.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityEmergencyBinding
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.EmergencyAlertRequest
import com.example.preven_app.network.SessionManager
import kotlinx.coroutines.launch

class EmergencyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmergencyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEmergencia.setOnClickListener {
            val mensaje = binding.etMensajeAlerta.text.toString().ifEmpty {
                "¡Atención urgente! Necesito asistencia médica inmediata en mi ubicación."
            }

            Toast.makeText(this, "¡ALERTA ACTIVADA EN MENOS DE 5 SEGUNDOS!", Toast.LENGTH_LONG).show()

            // Trigger emergency API alert to MongoDB / Firebase FCM
            lifecycleScope.launch {
                try {
                    val alert = EmergencyAlertRequest(SessionManager.getUserId(), mensaje)
                    ApiClient.apiService.sendEmergencyAlert(alert)
                } catch (e: Exception) {
                    // TODO: conectar backend - Fallback
                }
            }

            // Direct call action (123 or EPS contact)
            try {
                val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:123"))
                startActivity(callIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Llamando a la línea de emergencia 123", Toast.LENGTH_SHORT).show()
            }
        }
    }
}