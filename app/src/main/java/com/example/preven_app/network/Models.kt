package com.example.preven_app.network

import com.google.gson.annotations.SerializedName

// Generic API Response Wrapper
data class ApiResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String?,
    @SerializedName("data") val data: T?
)

// Auth Models
data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("documentId") val documentId: String? = null
)

data class RegisterRequest(
    @SerializedName("nombres") val nombres: String,
    @SerializedName("apellidos") val apellidos: String,
    @SerializedName("correo") val correo: String,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("rh") val rh: String,
    @SerializedName("password") val password: String
)

data class AuthResponse(
    @SerializedName("token") val token: String,
    @SerializedName("userId") val userId: String,
    @SerializedName("nombres") val nombres: String,
    @SerializedName("correo") val correo: String,
    @SerializedName("role") val role: String? = "user"
)

// User Profile Model
data class UserProfile(
    @SerializedName("_id") val id: String? = null,
    @SerializedName("nombres") val nombres: String,
    @SerializedName("apellidos") val apellidos: String,
    @SerializedName("correo") val correo: String,
    @SerializedName("rh") val rh: String?,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("eps") val eps: String?,
    @SerializedName("contactoEmergencia") val contactoEmergencia: String?
)

// Emergency Alert Model
data class EmergencyAlertRequest(
    @SerializedName("userId") val userId: String?,
    @SerializedName("mensaje") val mensaje: String,
    @SerializedName("latitude") val latitude: Double? = 0.0,
    @SerializedName("longitude") val longitude: Double? = 0.0,
    @SerializedName("fcmToken") val fcmToken: String? = null
)

// Professional & EPS Models
data class ProfessionalDto(
    @SerializedName("_id") val id: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("especialidad") val especialidad: String,
    @SerializedName("ubicacion") val ubicacion: String,
    @SerializedName("estado") val estado: String? = "Pendiente",
    @SerializedName("fotoUrl") val fotoUrl: String? = null
)

data class EpsDto(
    @SerializedName("_id") val id: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("tipo") val tipo: String,
    @SerializedName("telefono") val telefono: String
)

data class ServiceDto(
    @SerializedName("_id") val id: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("categoria") val categoria: String,
    @SerializedName("descripcion") val descripcion: String
)

// Resource & Tip Model
data class TipDto(
    @SerializedName("_id") val id: String? = null,
    @SerializedName("titulo") val titulo: String,
    @SerializedName("descripcion") val descripcion: String,
    @SerializedName("categoria") val categoria: String,
    @SerializedName("fuenteEnlace") val fuenteEnlace: String?,
    @SerializedName("autor") val autor: String? = null
)

// Appointment Schedule Slot Model
data class ScheduleSlotDto(
    @SerializedName("_id") val id: String,
    @SerializedName("hora") val hora: String,
    @SerializedName("dia") val dia: String,
    @SerializedName("disponible") val disponible: Boolean,
    @SerializedName("especialista") val especialista: String? = null
)

// Chat & Message Models
data class ChatContactDto(
    @SerializedName("_id") val id: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("rol") val rol: String,
    @SerializedName("disponibilidad") val disponibilidad: String
)

data class ChatMessageDto(
    @SerializedName("_id") val id: String? = null,
    @SerializedName("chatId") val chatId: String? = null,
    @SerializedName("remitente") val remitente: String,
    @SerializedName("mensaje") val mensaje: String,
    @SerializedName("hora") val hora: String
)

// Meeting Model
data class MeetingDto(
    @SerializedName("_id") val id: String? = null,
    @SerializedName("titulo") val titulo: String,
    @SerializedName("tema") val tema: String,
    @SerializedName("camaraPermitida") val camaraPermitida: Boolean
)

// Adolescent Medical Record Model
data class AdolescentRecordDto(
    @SerializedName("_id") val id: String? = null,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("edad") val edad: String,
    @SerializedName("sexo") val sexo: String,
    @SerializedName("nivelEducativo") val nivelEducativo: String,
    @SerializedName("eps") val eps: String,
    @SerializedName("historialMedico") val historialMedico: String,
    @SerializedName("historialIntervenciones") val historialIntervenciones: String,
    @SerializedName("nivelRiesgo") val nivelRiesgo: String,
    @SerializedName("evoluciones") val evoluciones: String?
)