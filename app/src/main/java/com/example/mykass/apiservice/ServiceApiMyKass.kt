package com.mykass.app.apiservice

import com.mykass.app.modeldata.AuthResponse

import com.mykass.app.modeldata.LoginRequest
import com.mykass.app.modeldata.RefreshRequest
import com.mykass.app.modeldata.RegisterRequest
import com.mykass.app.modeldata.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiMyKass {

    // Autentikasi
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/refresh")
    suspend fun refresh(@Body request: RefreshRequest): AuthResponse

    @POST("auth/logout")
    suspend fun logout(@Body request: RefreshRequest): Response<Unit>

    // Anggota
    @GET("users")
    suspend fun getAnggota(@Query("search") search: String? = null): List<User>

    @GET("users/{id}")
    suspend fun getAnggotaById(@Path("id") id: Int): User

    @POST("users")
    suspend fun tambahAnggota(@Body request: RegisterRequest): User

    @PUT("users/{id}")
    suspend fun ubahAnggota(@Path("id") id: Int, @Body user: User): User

    @DELETE("users/{id}")
    suspend fun hapusAnggota(@Path("id") id: Int): Response<Unit>
}