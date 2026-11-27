package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.EpsAdapter
import com.example.preven_app.adapters.ProfessionalAdapter
import com.example.preven_app.databinding.ActivityHomeBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.EpsDto
import com.example.preven_app.network.ProfessionalDto
import kotlinx.coroutines.launch
import retrofit2.Response

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Bottom Nav Navigation
        UiNavigation.setupBottomNav(
            this,
            binding.bottomNavigationView.findViewById(com.example.preven_app.R.id.navInicio),
            binding.bottomNavigationView.findViewById(com.example.preven_app.R.id.navEmergencia),
            binding.bottomNavigationView.findViewById(com.example.preven_app.R.id.navChat),
            binding.bottomNavigationView.findViewById(com.example.preven_app.R.id.navChatbot),
            binding.bottomNavigationView.findViewById(com.example.preven_app.R.id.navRecursos),
            binding.bottomNavigationView.findViewById(com.example.preven_app.R.id.navPerfil)
        )

        binding.btnEmergencia.setOnClickListener {
            UiNavigation.openEmergency(this)
        }

        binding.btnVerTodosProfesionales.setOnClickListener {
            UiNavigation.openServicesSearch(this)
        }

        binding.btnVerTodosEps.setOnClickListener {
            UiNavigation.openServicesSearch(this)
        }

        setupLists()
    }

    private fun setupLists() {
        val defaultProfessionals = listOf(
            ProfessionalDto("1", "Dra. Ana López", "Ginecóloga", "Centro Médico Sur"),
            ProfessionalDto("2", "Dr. Juan Rivera", "Psicólogo", "Clínica Central"),
            ProfessionalDto("3", "Dra. María Gómez", "Pediatra", "Hospital Materno")
        )

        val defaultEps = listOf(
            EpsDto("1", "Sura EPS", "Régimen Contributivo", "018000518888"),
            EpsDto("2", "Nueva EPS", "Régimen Subsidiado / Contributivo", "018000954400"),
            EpsDto("3", "Sanitas EPS", "Régimen Contributivo", "018000919100")
        )

        val profAdapter = ProfessionalAdapter(defaultProfessionals) {
            UiNavigation.openMeetingChat(this)
        }
        binding.rvProfesionales.adapter = profAdapter

        val epsAdapter = EpsAdapter(defaultEps) { eps ->
            Toast.makeText(this, "Llamando a ${eps.nombre}: ${eps.telefono}", Toast.LENGTH_SHORT).show()
        }
        binding.rvEps.adapter = epsAdapter

        // Fetch live data from MongoDB backend via Retrofit
        lifecycleScope.launch {
            try {
                val profRes: Response<ApiResponse<List<ProfessionalDto>>> = ApiClient.apiService.getProfessionals()
                if (profRes.isSuccessful) {
                    val list = profRes.body()?.data
                    if (!list.isNullOrEmpty()) {
                        profAdapter.updateData(list)
                    }
                }

                val epsRes: Response<ApiResponse<List<EpsDto>>> = ApiClient.apiService.getEpsList()
                if (epsRes.isSuccessful) {
                    val epsList = epsRes.body()?.data
                    if (!epsList.isNullOrEmpty()) {
                        epsAdapter.updateData(epsList)
                    }
                }
            } catch (_: Exception) {
                // TODO: conectar backend - Fallback on default mock data
            }
        }
    }
}