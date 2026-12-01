package com.example.preven_app.network

import com.example.preven_app.models.TipPaginatedResponse
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Auth
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>

    @POST("api/auth/login-profesional")
    suspend fun loginProfesional(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<AuthResponse>>

    // User Profile
    @GET("api/users/profile")
    suspend fun getUserProfile(): Response<ApiResponse<UserProfile>>

    @PUT("api/users/profile")
    suspend fun updateUserProfile(@Body profile: UserProfile): Response<ApiResponse<UserProfile>>

    // Emergency Alert
    @POST("api/emergency/alert")
    suspend fun sendEmergencyAlert(@Body alert: EmergencyAlertRequest): Response<ApiResponse<String>>

    // Professionals & EPS
    @GET("api/professionals")
    suspend fun getProfessionals(): Response<ApiResponse<List<ProfessionalDto>>>

    @POST("api/professionals/{id}/validate")
    suspend fun validateProfessional(@Path("id") id: String): Response<ApiResponse<ProfessionalDto>>

    @GET("api/eps")
    suspend fun getEpsList(): Response<ApiResponse<List<EpsDto>>>

    // Services
    @GET("api/services")
    suspend fun getServices(@Query("category") category: String? = null): Response<ApiResponse<List<ServiceDto>>>

    // Resources & Tips (Django Endpoint)
    @GET("api/tips/")
    suspend fun getTips(): Response<TipPaginatedResponse>

    @POST("api/tips")
    suspend fun createTip(@Body tip: TipDto): Response<ApiResponse<TipDto>>

    // Appointments Schedule
    @GET("api/appointments/slots")
    suspend fun getScheduleSlots(@Query("day") day: String? = null): Response<ApiResponse<List<ScheduleSlotDto>>>

    // Chats & Messages
    @GET("api/chats")
    suspend fun getChats(): Response<ApiResponse<List<ChatContactDto>>>

    @POST("api/chats")
    suspend fun createChat(@Body chat: ChatContactDto): Response<ApiResponse<ChatContactDto>>

    @GET("api/chats/{chatId}/messages")
    suspend fun getMessages(@Path("chatId") chatId: String): Response<ApiResponse<List<ChatMessageDto>>>

    @POST("api/chats/messages")
    suspend fun sendMessage(@Body message: ChatMessageDto): Response<ApiResponse<ChatMessageDto>>

    // Meetings Management
    @POST("api/meetings")
    suspend fun createMeeting(@Body meeting: MeetingDto): Response<ApiResponse<MeetingDto>>

    // Adolescent Medical Record
    @GET("api/adolescents/{id}")
    suspend fun getAdolescentRecord(@Path("id") id: String): Response<ApiResponse<AdolescentRecordDto>>

    @PUT("api/adolescents/{id}")
    suspend fun updateAdolescentRecord(@Path("id") id: String, @Body record: AdolescentRecordDto): Response<ApiResponse<AdolescentRecordDto>>

    // Admin Users
    @GET("api/admin/users")
    suspend fun getAdminUsers(): Response<ApiResponse<List<UserProfile>>>

    @POST("api/admin/users")
    suspend fun createAdminUser(@Body user: UserProfile): Response<ApiResponse<UserProfile>>
}
