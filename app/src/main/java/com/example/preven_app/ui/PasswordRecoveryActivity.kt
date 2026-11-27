package com.example.preven_app.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.databinding.ActivityPasswordRecoveryBinding
import com.example.preven_app.navigation.UiNavigation

class PasswordRecoveryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPasswordRecoveryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPasswordRecoveryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEnviarCodigo.setOnClickListener {
            val email = binding.etCorreo.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Ingresa tu correo de recuperación", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Código enviado a $email", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnReenviarCodigo.setOnClickListener {
            Toast.makeText(this, "Reenviando código...", Toast.LENGTH_SHORT).show()
        }

        binding.btnConfirmar.setOnClickListener {
            val codigo = binding.etCodigo.text.toString().trim()
            val newPass = binding.etNuevaContrasena.text.toString().trim()
            val confirmPass = binding.etConfirmarContrasena.text.toString().trim()

            if (codigo.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPass != confirmPass) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Show success dialog overlay
            binding.cardEstadoExito.visibility = View.VISIBLE
        }

        binding.btnVolverInicio.setOnClickListener {
            UiNavigation.openLogin(this)
            finish()
        }
    }
}