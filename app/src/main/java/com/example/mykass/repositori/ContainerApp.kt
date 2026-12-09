package com.example.mykass.repositori

import android.content.Context
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.penyimpanan.TokenStorage
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

interface ContainerApp {
    val tokenStorage: TokenStorage
    val serviceApi: ServiceApiMyKass
}

class DefaultContainerApp(context: Context) : ContainerApp {

    private val baseUrl = "http://10.0.2.2:3000/api/"

    override val tokenStorage = TokenStorage(context)

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val klien: OkHttpClient by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val tempelToken = okhttp3.Interceptor { chain ->
            val token = runBlocking { tokenStorage.ambilAccessToken() }
            val permintaan = chain.request().newBuilder().apply {
                if (token != null) header("Authorization", "Bearer $token")
            }.build()
            chain.proceed(permintaan)
        }
        OkHttpClient.Builder()
            .addInterceptor(tempelToken)
            .addInterceptor(logging)
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(klien)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    override val serviceApi: ServiceApiMyKass by lazy {
        retrofit.create(ServiceApiMyKass::class.java)
    }
}