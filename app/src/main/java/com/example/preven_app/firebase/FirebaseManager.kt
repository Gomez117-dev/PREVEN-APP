package com.example.preven_app.firebase

import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.messaging.FirebaseMessaging

object FirebaseManager {

    private const val TAG = "FirebaseManager"
    private var isFirebaseAvailable: Boolean = false

    fun init(context: Context) {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context)
            }
            isFirebaseAvailable = true
            Log.d(TAG, "FirebaseApp initialized successfully.")
            
            // Retrieve FCM token for notifications
            fetchFcmToken()
        } catch (e: Exception) {
            isFirebaseAvailable = false
            Log.w(TAG, "Firebase initialized in fallback mode: ${e.message}")
        }
    }

    fun isAvailable(): Boolean = isFirebaseAvailable

    fun getFirebaseAuth(): FirebaseAuth? {
        return if (isFirebaseAvailable) {
            try {
                FirebaseAuth.getInstance()
            } catch (e: Exception) {
                null
            }
        } else null
    }

    private fun fetchFcmToken() {
        if (!isFirebaseAvailable) return
        try {
            FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val token = task.result
                    Log.d(TAG, "FCM Token: $token")
                }
            }
        } catch (e: Exception) {
            Log.w(TAG, "Failed to fetch FCM token: ${e.message}")
        }
    }
}