package com.example.preven_app

import android.app.Application
import com.example.preven_app.firebase.FirebaseManager
import com.example.preven_app.network.ApiClient
import com.example.preven_app.network.SessionManager

class PrevenApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize SessionManager
        SessionManager.init(this)
        
        // Initialize Retrofit API Client
        ApiClient.init(this)

        // Initialize Firebase safely
        FirebaseManager.init(this)
    }
}