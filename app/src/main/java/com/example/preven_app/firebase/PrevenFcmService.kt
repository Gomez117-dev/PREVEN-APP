package com.example.preven_app.firebase

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class PrevenFcmService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("PrevenFcmService", "New FCM Token received: $token")
        // TODO: Send token to MongoDB backend via Retrofit API
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        Log.d("PrevenFcmService", "FCM Message received: ${message.notification?.body}")
        // TODO: Display push notification for emergency alerts or chat messages
    }
}