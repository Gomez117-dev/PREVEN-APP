package com.example.preven_app.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.ScheduleSlotAdapter
import com.example.preven_app.databinding.ActivityAppointmentsScheduleBinding
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.ScheduleSlotDto
import kotlinx.coroutines.launch
import retrofit2.Response

class AppointmentsScheduleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAppointmentsScheduleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppointmentsScheduleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val specialists = arrayOf("Dra. Ana López (Ginecología)", "Dr. Juan Rivera (Psicología)", "Dra. María Gómez (Pediatría)")
        val specAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, specialists)
        binding.actvEspecialista.setAdapter(specAdapter)

        binding.btnNotificaciones.setOnClickListener {
            Toast.makeText(this, "Notificaciones de citas activas", Toast.LENGTH_SHORT).show()
        }

        binding.btnSearch.setOnClickListener {
            Toast.makeText(this, "Filtrando citas...", Toast.LENGTH_SHORT).show()
        }

        binding.btnSaved.setOnClickListener {
            Toast.makeText(this, "Ver citas guardadas", Toast.LENGTH_SHORT).show()
        }

        binding.btnFilter.setOnClickListener {
            Toast.makeText(this, "Filtros de especialidad aplicados", Toast.LENGTH_SHORT).show()
        }

        val defaultSlots = listOf(
            ScheduleSlotDto("1", "7:00 am", "LUNES", true),
            ScheduleSlotDto("2", "8:00 am", "LUNES", true),
            ScheduleSlotDto("3", "9:00 am", "LUNES", false),
            ScheduleSlotDto("4", "1:00 pm", "LUNES", true),
            ScheduleSlotDto("5", "3:00 pm", "LUNES", true)
        )

        val adapter = ScheduleSlotAdapter(defaultSlots) { slot ->
            Toast.makeText(this, "Cita agendada para las ${slot.hora}", Toast.LENGTH_SHORT).show()
        }

        binding.rvHorarios.adapter = adapter

        // Fetch live schedule slots from backend
        lifecycleScope.launch {
            try {
                val res: Response<ApiResponse<List<ScheduleSlotDto>>> = ApiClient.apiService.getScheduleSlots("LUNES")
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