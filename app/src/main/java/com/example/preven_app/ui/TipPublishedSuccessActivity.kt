package com.example.preven_app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.databinding.LayoutTipPublishedSuccessBinding
import com.example.preven_app.navigation.UiNavigation

class TipPublishedSuccessActivity : AppCompatActivity() {

    private lateinit var binding: LayoutTipPublishedSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = LayoutTipPublishedSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVolverInicio.setOnClickListener {
            UiNavigation.openHome(this)
            finish()
        }
    }
}