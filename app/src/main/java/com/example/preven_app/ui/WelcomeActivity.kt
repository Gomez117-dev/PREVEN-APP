package com.example.preven_app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.databinding.ActivityWelcomeBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.SessionManager

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEmpezar.setOnClickListener {
            UiNavigation.openAuthOptions(this)
        }

        binding.btnOpcionAnonimo.setOnClickListener {
            SessionManager.setAnonymous(true)
            UiNavigation.openAnonymousMode(this)
        }
    }
}