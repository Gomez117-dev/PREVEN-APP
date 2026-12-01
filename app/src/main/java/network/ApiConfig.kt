package com.example.preven_app.network

object ApiConfig {

    // TODO [MANUAL]: Ajusta según tu entorno:
    // - Hotspot PC: "http://192.168.137.1:8000/"
    // - Emulador Android Studio: "http://10.0.2.2:8000/"
    // - Producción HTTPS: "https://tu-dominio.com/"
    const val BASE_URL = "http://192.168.137.1:8000/"

    const val CONNECT_TIMEOUT_SECONDS = 15L
    const val READ_TIMEOUT_SECONDS = 15L

    // TODO [MANUAL]: Ajusta si tu backend usa otro encabezado o prefijo de autenticación
    const val AUTH_HEADER = "Authorization"
    const val AUTH_PREFIX = "Bearer "
}