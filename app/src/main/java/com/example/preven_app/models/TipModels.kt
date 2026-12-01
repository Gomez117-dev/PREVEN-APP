package com.example.preven_app.models

import com.google.gson.annotations.SerializedName

typealias TipsResponse = TipPaginatedResponse
typealias TipItem = TipItemDto

/**
 * Respuesta paginada devuelta por el servidor Django en GET /api/tips/
 */
data class TipPaginatedResponse(
    @SerializedName("count")
    val count: Int? = 0,

    @SerializedName("results")
    val results: List<TipItemDto>? = emptyList()
)

/**
 * Modelo seguro para mapear los objetos individuales dentro de 'results' del endpoint GET /api/tips/
 */
data class TipItemDto(
    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("titulo")
    val titulo: String? = "",

    @SerializedName("contenido")
    val contenido: String? = "",

    @SerializedName("categoria")
    val categoria: String? = "",

    @SerializedName("fuente")
    val fuente: String? = "",

    @SerializedName("fecha")
    val fecha: String? = null,

    @SerializedName("estado")
    val estado: String? = "",

    @SerializedName("archivo_url")
    val archivoUrl: String? = null,

    @SerializedName("autor")
    val autor: String? = ""
)
