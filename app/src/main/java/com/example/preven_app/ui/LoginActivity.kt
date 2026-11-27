package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityLoginBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.AuthResponse
import com.example.preven_app.network.LoginRequest
import com.example.preven_app.network.SessionManager
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConfirmar.setOnClickListener {
            val email = binding.etCorreo.text.toString().trim()
            val pass = binding.etContrasena.text.toString().trim()

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Perform REST API Login (Connected to MongoDB)
            lifecycleScope.launch {
                try {
                    val response = ApiClient.apiService.login(LoginRequest(email, pass))
                    if (response.isSuccessful && response.body()?.success == true) {
                        val authData = response.body()?.data as? AuthResponse
                        if (authData != null) {
                            SessionManager.saveSession(
                                authData.token,
                                authData.userId,
                                authData.nombres,
                                authData.correo,
                                authData.role ?: "user"
                            )
                        }
                        UiNavigation.openHome(this@LoginActivity)
                        finish()
                    } else {
                        // TODO: conectar backend - Fallback UI Navigation
                        SessionManager.saveSession("mock_token", "user_123", "Usuario Test", email)
                        UiNavigation.openHome(this@LoginActivity)
                        finish()
                    }
                } catch (_: Exception) {
                    // TODO: conectar backend - Fallback for offline / demo mode
                    SessionManager.saveSession("mock_token", "user_123", "Usuario Test", email)
                    UiNavigation.openHome(this@LoginActivity)
                    finish()
                }
            }
        }

        binding.tvOlvidasteContrasena.setOnClickListener {
            UiNavigation.openPasswordRecovery(this)
        }

        binding.tvLinkRegistro.setOnClickListener {
            UiNavigation.openRegister(this)
        }
    }
}