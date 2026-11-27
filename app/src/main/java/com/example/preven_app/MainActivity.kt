package com.example.preven_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.preven_app.navigation.UiNavigation

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Redirect directly to WelcomeActivity (Preven-App launch flow)
        UiNavigation.openWelcome(this)
        finish()
    }
}