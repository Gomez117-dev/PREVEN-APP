package com.example.preven_app.ui

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.preven_app.adapters.ResourceTipAdapter
import com.example.preven_app.databinding.ActivityResourcesTipsBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.RetrofitClient
import com.example.preven_app.network.TipDto
import kotlinx.coroutines.launch

class ResourcesTipsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResourcesTipsBinding
    private lateinit var adapter: ResourceTipAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResourcesTipsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar navegación inferior
        UiNavigation.setupBottomNav(this, binding.root, UiNavigation.NavTab.RESOURCES)

        binding.btnRegistrarTip.setOnClickListener {
            UiNavigation.openRegisterTip(this)
        }

        // 1. Asignar LinearLayoutManager antes del adaptador para renderizar el RecyclerView
        binding.rvRecursos.layoutManager = LinearLayoutManager(this)

        // Lista por defecto (Mock inicial)
        val defaultTips = listOf(
            TipDto("1", "Alimentación balanceada en el embarazo", "Consume alimentos ricos en hierro, calcio y proteínas.", "Nutrición y dieta", "https://salud.org"),
            TipDto("2", "Importancia de los controles prenatales", "Asiste puntualmente a tus citas para prevenir complicaciones.", "Información General", "https://salud.org"),
            TipDto("3", "Ejercicios leves y estiramientos", "La caminata diaria de 20 minutos mejora la circulación materna.", "Ejercicios para embarazadas", "https://salud.org")
        )

        adapter = ResourceTipAdapter(defaultTips) { tip ->
            Toast.makeText(this, tip.titulo, Toast.LENGTH_SHORT).show()
        }
        binding.rvRecursos.adapter = adapter

        binding.btnVerMas.setOnClickListener {
            Toast.makeText(this, "Cargando más recursos...", Toast.LENGTH_SHORT).show()
        }

        // Cargar Tips desde Django GET /api/tips/
        cargarTipsDesdeDjango()
    }

    private fun cargarTipsDesdeDjango() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getTips()

                if (response.isSuccessful) {
                    val tipsResponse = response.body()

                    // 2. Filtrar nulos para evitar discrepancias de tipo con List<TipItem>
                    val tipsList = tipsResponse?.results.orEmpty().filterNotNull()
                    val totalCount = tipsResponse?.count ?: 0

                    Log.d("ResourcesTipsActivity", "Tips recibidos exitosamente ($totalCount total): ${tipsList.size} ítems")
                    Toast.makeText(this@ResourcesTipsActivity, "Tips cargados: ${tipsList.size}", Toast.LENGTH_SHORT).show()

                    // Conectar la lista adaptada al RecyclerView
                    adapter.updateFromDjango(tipsList)
                } else {
                    val errorCode = response.code()
                    Log.e("ResourcesTipsActivity", "Error en servidor Django. HTTP: $errorCode")
                    Toast.makeText(this@ResourcesTipsActivity, "Error al cargar tips: HTTP $errorCode", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("ResourcesTipsActivity", "Excepción de red al conectar con Django", e)
                Toast.makeText(this@ResourcesTipsActivity, "Error de conexión con la API", Toast.LENGTH_SHORT).show()
            }
        }
    }
}