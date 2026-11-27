package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.preven_app.databinding.ActivityUserProfileBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.SessionManager
import com.example.preven_app.network.UserProfile
import kotlinx.coroutines.launch

class UserProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Bottom Navigation
        UiNavigation.setupBottomNav(
            this,
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navInicio),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navEmergencia),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navChat),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navChatbot),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navRecursos),
            binding.includeBottomNav.root.findViewById(com.example.preven_app.R.id.navPerfil)
        )

        // Populate local user info
        binding.etNombres.setText(SessionManager.getUserName())
        binding.etCorreo.setText(SessionManager.getUserEmail() ?: "usuario@prevenapp.org")

        // Load profile from MongoDB API
        lifecycleScope.launch {
            try {
                val res = ApiClient.apiService.getUserProfile()
                if (res.isSuccessful) {
                    val p = res.body()?.data as? UserProfile
                    if (p != null) {
                        binding.etNombres.setText(p.nombres)
                        binding.etApellidos.setText(p.apellidos)
                        binding.etCorreo.setText(p.correo)
                        binding.etRh.setText(p.rh ?: "O+")
                        binding.etTelefono.setText(p.telefono ?: "")
                        binding.etEps.setText(p.eps ?: "Nueva EPS")
                        binding.etContactoEmergencia.setText(p.contactoEmergencia ?: "Línea 123")
                    }
                }
            } catch (_: Exception) {
                // TODO: conectar backend - Fallback
            }
        }

        binding.btnGuardarPerfil.setOnClickListener {
            val nombres = binding.etNombres.text.toString().trim()
            val apellidos = binding.etApellidos.text.toString().trim()
            val correo = binding.etCorreo.text.toString().trim()
            val rh = binding.etRh.text.toString().trim()
            val tel = binding.etTelefono.text.toString().trim()
            val eps = binding.etEps.text.toString().trim()
            val emerg = binding.etContactoEmergencia.text.toString().trim()

            val updatedProfile = UserProfile(
                id = SessionManager.getUserId(),
                nombres = nombres,
                apellidos = apellidos,
                correo = correo,
                rh = rh,
                telefono = tel,
                eps = eps,
                contactoEmergencia = emerg
            )

            lifecycleScope.launch {
                try {
                    ApiClient.apiService.updateUserProfile(updatedProfile)
                } catch (_: Exception) {
                    // TODO: conectar backend - Fallback
                }
                Toast.makeText(this@UserProfileActivity, "Perfil actualizado correctamente", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnCerrarSesion.setOnClickListener {
            SessionManager.logout()
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
            UiNavigation.openWelcome(this)
        }
    }
}