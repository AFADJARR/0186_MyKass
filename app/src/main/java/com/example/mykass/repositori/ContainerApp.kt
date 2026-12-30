package com.example.mykass.repositori

import android.content.Context
import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.RefreshRequest
import com.example.mykass.penyimpanan.TokenStorage
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.HttpException
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

interface ContainerApp {
    val tokenStorage: TokenStorage
    val repositoryAuth: RepositoryAuth
    val repositoryAnggota: RepositoryAnggota
    val repositoryIuran: RepositoryIuran
    val repositoryPembayaran: RepositoryPembayaran
    val repositoryKategori: RepositoryKategori
    val repositoryPengeluaran: RepositoryPengeluaran
    val repositoryRingkasan: RepositoryRingkasan
}

class DefaultContainerApp(context: Context) : ContainerApp {

    private val baseUrl = "http://10.0.2.2:3000/api/"

    override val tokenStorage = TokenStorage(context)

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private fun buatRetrofit(klien: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(klien)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val serviceTanpaToken: ServiceApiMyKass by lazy {
        buatRetrofit(
            OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .addInterceptor(logging)
                .build()
        ).create(ServiceApiMyKass::class.java)
    }
    private val tempelToken = Interceptor { chain ->
        val token = runBlocking { tokenStorage.ambilAccessToken() }
        val permintaan = chain.request().newBuilder().apply {
            if (token != null) header("Authorization", "Bearer $token")
        }.build()
        chain.proceed(permintaan)
    }

    private val pembaruToken = Authenticator { _, respons ->
        val jalur = respons.request.url.encodedPath
        if (jalur.contains("/auth/") || respons.priorResponse != null) {
            return@Authenticator null
        }
        synchronized(this) {
            runBlocking {
                val tokenSaatIni = tokenStorage.ambilAccessToken()
                val tokenDipakai = respons.request.header("Authorization")?.removePrefix("Bearer ")

                // token sudah diperbarui oleh permintaan lain
                if (tokenSaatIni != null && tokenSaatIni != tokenDipakai) {
                    return@runBlocking respons.request.newBuilder()
                        .header("Authorization", "Bearer $tokenSaatIni")
                        .build()
                }

                val refresh = tokenStorage.ambilRefreshToken() ?: return@runBlocking null
                try {
                    val baru = serviceTanpaToken.refresh(RefreshRequest(refresh))
                    tokenStorage.simpanToken(baru.accessToken, baru.refreshToken)
                    respons.request.newBuilder()
                        .header("Authorization", "Bearer ${baru.accessToken}")
                        .build()
                } catch (e: HttpException) {
                    // refresh token ditolak server: sesi berakhir
                    tokenStorage.hapusSesi()
                    null
                } catch (e: Exception) {
                    null
                }
            }
        }
    }

    private val klien: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .addInterceptor(tempelToken)
            .addInterceptor(logging)
            .authenticator(pembaruToken)
            .build()
    }

    private val service: ServiceApiMyKass by lazy {
        buatRetrofit(klien).create(ServiceApiMyKass::class.java)
    }

    override val repositoryAuth: RepositoryAuth by lazy { JaringanRepositoryAuth(service, tokenStorage) }
    override val repositoryAnggota: RepositoryAnggota by lazy { JaringanRepositoryAnggota(service) }
    override val repositoryIuran: RepositoryIuran by lazy { JaringanRepositoryIuran(service) }
    override val repositoryPembayaran: RepositoryPembayaran by lazy { JaringanRepositoryPembayaran(service) }
    override val repositoryKategori: RepositoryKategori by lazy { JaringanRepositoryKategori(service) }
    override val repositoryPengeluaran: RepositoryPengeluaran by lazy { JaringanRepositoryPengeluaran(service) }
    override val repositoryRingkasan: RepositoryRingkasan by lazy { JaringanRepositoryRingkasan(service) }
}