package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityProfessionalLoginBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.AuthResponse
import com.example.preven_app.network.LoginRequest
import com.example.preven_app.network.SessionManager
import kotlinx.coroutines.launch

class ProfessionalLoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfessionalLoginBinding
    private var failedAttempts = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfessionalLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAdjuntarCredencial.setOnClickListener {
            binding.etCredencialArchivo.setText("credencial_medica_verificada.pdf")
            Toast.makeText(this, "Credencial adjuntada correctamente", Toast.LENGTH_SHORT).show()
        }

        binding.btnIniciarSesion.setOnClickListener {
            val email = binding.etCorreo.text.toString().trim()
            val pass = binding.etContrasena.text.toString().trim()
            val doc = binding.etNumeroDocumento.text.toString().trim()

            if (email.isEmpty() || pass.isEmpty() || doc.isEmpty()) {
                failedAttempts++
                if (failedAttempts >= 3) {
                    binding.cardBloqueoWarn.visibility = android.view.View.VISIBLE
                    Toast.makeText(this, "3 intentos fallidos → BLOQUEO TEMPORAL", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                }
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val req = LoginRequest(email, pass, doc)
                    val res = ApiClient.apiService.loginProfesional(req)
                    if (res.isSuccessful && res.body()?.success == true) {
                        val authData = res.body()?.data as? AuthResponse
                        if (authData != null) {
                            SessionManager.saveSession(
                                authData.token,
                                authData.userId,
                                authData.nombres,
                                authData.correo,
                                "profesional"
                            )
                        }
                        UiNavigation.openProfessionalsManagement(this@ProfessionalLoginActivity)
                        finish()
                    } else {
                        // TODO: conectar backend - Fallback
                        SessionManager.saveSession("prof_token", "prof_1", "Dr. Profesional", email, "profesional")
                        UiNavigation.openProfessionalsManagement(this@ProfessionalLoginActivity)
                        finish()
                    }
                } catch (_: Exception) {
                    // TODO: conectar backend - Fallback
                    SessionManager.saveSession("prof_token", "prof_1", "Dr. Profesional", email, "profesional")
                    UiNavigation.openProfessionalsManagement(this@ProfessionalLoginActivity)
                    finish()
                }
            }
        }

        binding.tvRecuperarContrasena.setOnClickListener {
            UiNavigation.openPasswordRecovery(this)
        }

        binding.btnAtras.setOnClickListener {
            finish()
        }
    }
}