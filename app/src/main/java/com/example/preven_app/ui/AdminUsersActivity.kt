package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.adapters.AdminUserAdapter
import com.example.preven_app.databinding.ActivityAdminUsersBinding
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.ApiResponse
import com.example.preven_app.network.UserProfile
import kotlinx.coroutines.launch
import retrofit2.Response

class AdminUsersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminUsersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminUsersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val defaultUsers = listOf(
            UserProfile("1", "María", "Gómez", "maria@gmail.com", "A+", "3001234567", "Sura EPS", "3000000000"),
            UserProfile("2", "Juan", "Pérez", "juan@gmail.com", "O+", "3119876543", "Nueva EPS", "3110000000")
        )

        val adapter = AdminUserAdapter(
            defaultUsers,
            onEditClick = { Toast.makeText(this, "Editando usuario: ${it.nombres}", Toast.LENGTH_SHORT).show() },
            onUpdateClick = { Toast.makeText(this, "Actualizando usuario: ${it.nombres}", Toast.LENGTH_SHORT).show() }
        )

        binding.rvUsuariosAdmin.adapter = adapter

        binding.btnAnadirUsuario.setOnClickListener {
            Toast.makeText(this, "Añadir nuevo usuario en el sistema", Toast.LENGTH_SHORT).show()
        }

        binding.btnGuardar.setOnClickListener {
            Toast.makeText(this, "Cambios de administración guardados", Toast.LENGTH_SHORT).show()
            finish()
        }

        // Fetch user list for admin
        lifecycleScope.launch {
            try {
                val res: Response<ApiResponse<List<UserProfile>>> = ApiClient.apiService.getAdminUsers()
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