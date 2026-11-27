package com.example.preven_app.network

import android.content.Context
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    private var baseUrl: String = "https://prevenapp-backend.onrender.com/"

    private var retrofit: Retrofit? = null
    private var _apiService: ApiService? = null

    val apiService: ApiService
        get() = _apiService
            ?: throw IllegalStateException("ApiClient no ha sido inicializado. Llama a ApiClient.init(context) primero.")

    fun init(context: Context, customBaseUrl: String? = null) {
        SessionManager.init(context.applicationContext)

        if (!customBaseUrl.isNullOrBlank()) {
            val trimmed = customBaseUrl.trim()
            baseUrl = if (trimmed.endsWith("/")) trimmed else "$trimmed/"
        }

        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val authInterceptor = Interceptor { chain ->
            val original = chain.request()
            val requestBuilder = original.newBuilder()

            val token = SessionManager.getToken()
            if (!token.isNullOrBlank()) {
                requestBuilder.header("Authorization", "Bearer $token")
            }

            chain.proceed(requestBuilder.build())
        }

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

        val client = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit = client
        _apiService = client.create(ApiService::class.java)
    }

    fun updateBaseUrl(context: Context, newUrl: String) {
        init(context, newUrl)
    }
}