package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.ProfessionalValidationAdapter
import com.example.preven_app.databinding.ActivityProfessionalsManagementBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.ProfessionalDto
import kotlinx.coroutines.launch
import retrofit2.Response

class ProfessionalsManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfessionalsManagementBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfessionalsManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnHistorialAcciones.setOnClickListener {
            Toast.makeText(this, "Historial de acciones cargado", Toast.LENGTH_SHORT).show()
        }

        binding.chipPacientes.setOnClickListener {
            UiNavigation.openAdolescentRecord(this)
        }

        val defaultList = listOf(
            ProfessionalDto("1", "Dr. Carlos Mendoza", "Pediatría / Medicina Adolescente", "Medellín", "Pendiente de validación"),
            ProfessionalDto("2", "Dra. Sofía Restrepo", "Ginecología Obstétrica", "Cali", "Validado")
        )

        val adapter = ProfessionalValidationAdapter(defaultList) { prof ->
            lifecycleScope.launch {
                try {
                    ApiClient.apiService.validateProfessional(prof.id)
                } catch (_: Exception) {
                    // TODO: conectar backend - Fallback
                }
                Toast.makeText(this@ProfessionalsManagementActivity, "Cuenta del ${prof.nombre} validada", Toast.LENGTH_SHORT).show()
            }
        }

        binding.rvProfesionalesValidacion.adapter = adapter

        // Fetch professionals to validate
        lifecycleScope.launch {
            try {
                val res: Response<ApiResponse<List<ProfessionalDto>>> = ApiClient.apiService.getProfessionals()
                if (res.isSuccessful) {
                    val list = res.body()?.data
                    if (!list.isNullOrEmpty()) {
                        adapter.updateData(list)
                    }
                }
            } catch (_: Exception) {
                // TODO: conectar backend - Fallback
            }
        }
    }
}