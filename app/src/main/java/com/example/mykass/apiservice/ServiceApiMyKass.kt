package com.mykass.app.apiservice

import com.mykass.app.modeldata.AuthResponse
import com.mykass.app.modeldata.LoginRequest
import com.mykass.app.modeldata.RefreshRequest
import com.mykass.app.modeldata.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiMyKass {

    // Autentikasi
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/refresh")
    suspend fun refresh(@Body request: RefreshRequest): AuthResponse

    @POST("auth/logout")
    suspend fun logout(@Body request: RefreshRequest): Response<Unit> }