package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.ServiceAdapter
import com.example.preven_app.databinding.ActivityServicesSearchBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.ServiceDto
import kotlinx.coroutines.launch
import retrofit2.Response

class ServicesSearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivityServicesSearchBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityServicesSearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Bottom Nav Navigation
        UiNavigation.setupBottomNav(this, binding.root, UiNavigation.NavTab.SERVICES)

        val defaultServices = listOf(
            ServiceDto("1", "Centro de Orientación Psicológica", "Orientación Psicológica", "Atención telefónica y presencial 24/7 para mujeres en gestación y soporte familiar."),
            ServiceDto("2", "Unidad de Atención Médica Maternal", "Atención Médica", "Consultas ginecológicas y seguimiento de embarazo de alto y bajo riesgo."),
            ServiceDto("3", "Taller de Educación Sexual y Prenatal", "Educación Sexual", "Talleres comunitarios de prevención, autocuidado y salud sexual responsable.")
        )

        val adapter = ServiceAdapter(
            defaultServices,
            onMapClick = { Toast.makeText(this, "Abriendo mapa para ${it.nombre}", Toast.LENGTH_SHORT).show() },
            onCallClick = { Toast.makeText(this, "Llamando a ${it.nombre}", Toast.LENGTH_SHORT).show() },
            onChatClick = { UiNavigation.openMeetingChat(this) }
        )

        binding.rvServicios.adapter = adapter

        binding.btnVerMapa.setOnClickListener {
            Toast.makeText(this, "Visualizando mapa de todos los servicios", Toast.LENGTH_SHORT).show()
        }

        binding.btnLlamar.setOnClickListener {
            Toast.makeText(this, "Llamando a la central de servicios", Toast.LENGTH_SHORT).show()
        }

        binding.btnAbrirChat.setOnClickListener {
            UiNavigation.openMeetingChat(this)
        }

        binding.btnEditarServicios.setOnClickListener {
            UiNavigation.openAdminUsers(this)
        }

        // Fetch live services from backend
        lifecycleScope.launch {
            try {
                val res: Response<ApiResponse<List<ServiceDto>>> = ApiClient.apiService.getServices()
                if (res.isSuccessful) {
                    val list = res.body()?.data
                    if (!list.isNullOrEmpty()) {
                        adapter.updateData(list)
                    }
                }
            } catch (_: Exception) {
                // Fallback
            }
        }
    }
}
