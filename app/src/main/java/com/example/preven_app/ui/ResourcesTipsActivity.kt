package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.ResourceTipAdapter
import com.example.preven_app.databinding.ActivityResourcesTipsBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.TipDto
import kotlinx.coroutines.launch
import retrofit2.Response

class ResourcesTipsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResourcesTipsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResourcesTipsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegistrarTip.setOnClickListener {
            UiNavigation.openRegisterTip(this)
        }

        val defaultTips = listOf(
            TipDto("1", "Alimentación balanceada en el embarazo", "Consume alimentos ricos en hierro, calcio y proteínas.", "Nutrición y dieta", "https://salud.org"),
            TipDto("2", "Importancia de los controles prenatales", "Asiste puntualmente a tus citas para prevenir complicaciones.", "Información General", "https://salud.org"),
            TipDto("3", "Ejercicios leves y estiramientos", "La caminata diaria de 20 minutos mejora la circulación materna.", "Ejercicios para embarazadas", "https://salud.org")
        )

        val adapter = ResourceTipAdapter(defaultTips) { tip ->
            Toast.makeText(this, tip.titulo, Toast.LENGTH_SHORT).show()
        }

        binding.rvRecursos.adapter = adapter

        binding.btnVerMas.setOnClickListener {
            Toast.makeText(this, "Cargando más recursos...", Toast.LENGTH_SHORT).show()
        }

        // Fetch live tips from MongoDB
        lifecycleScope.launch {
            try {
                val res: Response<ApiResponse<List<TipDto>>> = ApiClient.apiService.getTips()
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