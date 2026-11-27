package com.example.preven_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.databinding.ActivityAuthOptionsBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.SessionManager

class AuthOptionsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthOptionsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthOptionsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnIniciarSesion.setOnClickListener {
            UiNavigation.openLogin(this)
        }

        binding.btnIrRegistro.setOnClickListener {
            UiNavigation.openRegister(this)
        }

        binding.btnModoAnonimo.setOnClickListener {
            SessionManager.setAnonymous(true)
            UiNavigation.openAnonymousMode(this)
        }

        binding.btnGoogleLogin.setOnClickListener {
            // TODO: conectar backend OAuth / Firebase Google Auth
            Toast.makeText(this, "Iniciando con Google...", Toast.LENGTH_SHORT).show()
        }

        binding.btnFacebookLogin.setOnClickListener {
            // TODO: conectar backend OAuth Facebook
            Toast.makeText(this, "Iniciando con Facebook...", Toast.LENGTH_SHORT).show()
        }

        binding.btnAppleLogin.setOnClickListener {
            // TODO: conectar backend OAuth Apple
            Toast.makeText(this, "Iniciando con Apple...", Toast.LENGTH_SHORT).show()
        }
    }
}