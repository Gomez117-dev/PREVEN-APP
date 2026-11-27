package com.example.preven_app.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityRegisterTipBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.TipDto
import kotlinx.coroutines.launch

class RegisterTipActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterTipBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterTipBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Dropdown Categories
        val categories = arrayOf(
            "Información General",
            "Predefined",
            "Medicamentos",
            "Seguros",
            "Contactos De Emergencia"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, categories)
        binding.actvCategoriaTip.setAdapter(adapter)

        binding.btnAdjuntarArchivo.setOnClickListener {
            Toast.makeText(this, "Seleccionando archivo adjunto...", Toast.LENGTH_SHORT).show()
        }

        binding.btnPublicar.setOnClickListener {
            val titulo = binding.etTituloTip.text.toString().trim()
            val desc = binding.etDescripcionTip.text.toString().trim()
            val cat = binding.actvCategoriaTip.text.toString().ifEmpty { "Información General" }
            val fuente = binding.etFuenteEnlace.text.toString().trim()

            if (titulo.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this, "Completa el título y la descripción", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Post Tip via Retrofit API to MongoDB
            lifecycleScope.launch {
                try {
                    val tip = TipDto(titulo = titulo, descripcion = desc, categoria = cat, fuenteEnlace = fuente)
                    ApiClient.apiService.createTip(tip)
                } catch (e: Exception) {
                    // TODO: conectar backend - Fallback
                }
                UiNavigation.openTipPublishedSuccess(this@RegisterTipActivity)
                finish()
            }
        }

        binding.btnCancelar.setOnClickListener {
            finish()
        }
    }
}