package com.example.preven_app.network

import android.content.Context
import android.content.SharedPreferences

object SessionManager {

    private const val PREF_NAME = "preven_app_session"
    private const val KEY_TOKEN = "auth_token"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_USER_NAME = "user_name"
    private const val KEY_USER_EMAIL = "user_email"
    private const val KEY_USER_ROLE = "user_role"
    private const val KEY_IS_ANONYMOUS = "is_anonymous"

    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveSession(token: String, userId: String, name: String, email: String, role: String = "user") {
        prefs.edit()
            .putString(KEY_TOKEN, token)
            .putString(KEY_USER_ID, userId)
            .putString(KEY_USER_NAME, name)
            .putString(KEY_USER_EMAIL, email)
            .putString(KEY_USER_ROLE, role)
            .putBoolean(KEY_IS_ANONYMOUS, false)
            .apply()
    }

    fun setAnonymous(isAnonymous: Boolean) {
        prefs.edit().putBoolean(KEY_IS_ANONYMOUS, isAnonymous).apply()
    }

    fun isAnonymous(): Boolean = prefs.getBoolean(KEY_IS_ANONYMOUS, false)

    fun getToken(): String? = prefs.getString(KEY_TOKEN, null)

    fun getUserId(): String? = prefs.getString(KEY_USER_ID, null)

    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "Usuario Preven-App") ?: "Usuario Preven-App"

    fun getUserEmail(): String? = prefs.getString(KEY_USER_EMAIL, null)

    fun getUserRole(): String = prefs.getString(KEY_USER_ROLE, "user") ?: "user"

    fun isLoggedIn(): Boolean = !getToken().isNullOrEmpty() || isAnonymous()

    fun logout() {
        prefs.edit().clear().apply()
    }
}