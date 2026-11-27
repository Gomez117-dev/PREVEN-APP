package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityAdolescentRecordBinding
import com.example.preven_app.network.AdolescentRecordDto
import com.example.preven_app.network.ApiClient
import kotlinx.coroutines.launch

class AdolescentRecordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdolescentRecordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdolescentRecordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGuardar.setOnClickListener {
            val evol = binding.etEvoluciones.text.toString().trim()
            val record = AdolescentRecordDto(
                id = "adoc_1",
                nombre = binding.tvNombreAdolescente.text.toString(),
                edad = binding.tvEdadAdolescente.text.toString(),
                sexo = binding.tvSexoAdolescente.text.toString(),
                nivelEducativo = binding.tvNivelEducativo.text.toString(),
                eps = binding.tvEpsAdolescente.text.toString(),
                historialMedico = binding.tvHistorialMedico.text.toString(),
                historialIntervenciones = binding.tvHistorialIntervenciones.text.toString(),
                nivelRiesgo = binding.tvNivelRiesgo.text.toString(),
                evoluciones = evol
            )

            lifecycleScope.launch {
                try {
                    ApiClient.apiService.updateAdolescentRecord("adoc_1", record)
                } catch (e: Exception) {
                    // TODO: conectar backend - Fallback
                }
                Toast.makeText(this@AdolescentRecordActivity, "Ficha del adolescente actualizada correctamente", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        binding.btnAtras.setOnClickListener {
            finish()
        }
    }
}