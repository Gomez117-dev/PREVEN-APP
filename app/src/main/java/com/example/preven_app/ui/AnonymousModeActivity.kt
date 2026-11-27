package com.example.preven_app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.databinding.ActivityAnonymousModeBinding
import com.example.preven_app.navigation.UiNavigation
import com.example.preven_app.network.SessionManager

class AnonymousModeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAnonymousModeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnonymousModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnContinuarAnonimo.setOnClickListener {
            SessionManager.setAnonymous(true)
            UiNavigation.openHome(this)
        }

        binding.btnCrearCuenta.setOnClickListener {
            UiNavigation.openRegister(this)
        }
    }
}