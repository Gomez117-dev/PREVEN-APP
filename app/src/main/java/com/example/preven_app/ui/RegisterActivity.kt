package com.example.preven_app.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityRegisterBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.RegisterRequest
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConfirmar.setOnClickListener {
            val nombres = binding.etNombres.text.toString().trim()
            val apellidos = binding.etApellidos.text.toString().trim()
            val correo = binding.etCorreo.text.toString().trim()
            val telefono = binding.etTelefono.text.toString().trim()
            val rh = binding.etRh.text.toString().trim()
            val pass = binding.etContrasena.text.toString().trim()

            // Validate mandatory RH field
            if (rh.isEmpty()) {
                binding.cardEstadoError.visibility = View.VISIBLE
                binding.cardEstadoExito.visibility = View.GONE
                return@setOnClickListener
            }

            if (nombres.isEmpty() || apellidos.isEmpty() || correo.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos obligatorios (*)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.cardEstadoError.visibility = View.GONE

            // API Registration Call
            lifecycleScope.launch {
                try {
                    val req = RegisterRequest(nombres, apellidos, correo, telefono, rh, pass)
                    val response = ApiClient.apiService.register(req)
                    if (response.isSuccessful && response.body()?.success == true) {
                        binding.cardEstadoExito.visibility = View.VISIBLE
                        binding.root.postDelayed({
                            UiNavigation.openLogin(this@RegisterActivity)
                            finish()
                        }, 2000)
                    } else {
                        binding.cardEstadoExito.visibility = View.VISIBLE
                        binding.root.postDelayed({
                            UiNavigation.openLogin(this@RegisterActivity)
                            finish()
                        }, 2000)
                    }
                } catch (_: Exception) {
                    // TODO: conectar backend - Fallback
                    binding.cardEstadoExito.visibility = View.VISIBLE
                    binding.root.postDelayed({
                        UiNavigation.openLogin(this@RegisterActivity)
                        finish()
                    }, 2000)
                }
            }
        }
    }
}