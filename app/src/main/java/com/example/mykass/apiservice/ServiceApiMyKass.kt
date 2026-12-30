package com.example.mykass.apiservice

import com.example.mykass.modeldata.AuthResponse
import com.example.mykass.modeldata.Iuran
import com.example.mykass.modeldata.KategoriPengeluaran
import com.example.mykass.modeldata.LoginRequest
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.modeldata.Pengeluaran
import com.example.mykass.modeldata.RefreshRequest
import com.example.mykass.modeldata.RegisterRequest
import com.example.mykass.modeldata.Ringkasan
import com.example.mykass.modeldata.TambahAnggotaRequest
import com.example.mykass.modeldata.TunaiRequest
import com.example.mykass.modeldata.UbahAnggotaRequest
import com.example.mykass.modeldata.User
import com.example.mykass.modeldata.VerifikasiRequest
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Streaming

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

    @POST("users")
    suspend fun tambahAnggota(@Body request: TambahAnggotaRequest): User
    @GET("users")
    suspend fun getAnggota(@Query("search") search: String? = null): List<User>

    @GET("users/{id}")
    suspend fun getAnggotaById(@Path("id") id: Int): User

    @PUT("users/{id}")
    suspend fun ubahAnggota(@Path("id") id: Int, @Body request: UbahAnggotaRequest): User

    @DELETE("users/{id}")
    suspend fun hapusAnggota(@Path("id") id: Int): Response<Unit>

    // Iuran
    @GET("iuran")
    suspend fun getIuran(@Query("search") search: String? = null): List<Iuran>

    @GET("iuran/{id}")
    suspend fun getIuranById(@Path("id") id: Int): Iuran

    @POST("iuran")
    suspend fun tambahIuran(@Body iuran: Iuran): Iuran

    @PUT("iuran/{id}")
    suspend fun ubahIuran(@Path("id") id: Int, @Body iuran: Iuran): Iuran

    @DELETE("iuran/{id}")
    suspend fun hapusIuran(@Path("id") id: Int): Response<Unit>

    // Pembayaran
    @GET("pembayaran")
    suspend fun getPembayaran(
        @Query("search") search: String? = null,
        @Query("status") status: String? = null,
        @Query("id_iuran") idIuran: Int? = null,
        @Query("id_users") idUsers: Int? = null
    ): List<Pembayaran>

    @GET("pembayaran/{id}")
    suspend fun getPembayaranById(@Path("id") id: Int): Pembayaran

    @POST("pembayaran")
    suspend fun catatTunai(@Body request: TunaiRequest): Pembayaran


    @Multipart
    @POST("pembayaran/{id}/bukti")
    suspend fun unggahBukti(
        @Path("id") id: Int,
        @Part bukti: MultipartBody.Part
    ): Pembayaran

    @PUT("pembayaran/{id}/verifikasi")
    suspend fun verifikasi(
        @Path("id") id: Int,
        @Body request: VerifikasiRequest
    ): Pembayaran

    @DELETE("pembayaran/{id}")
    suspend fun hapusPembayaran(@Path("id") id: Int): Response<Unit>

    // Kategori pengeluaran
    @GET("kategori")
    suspend fun getKategori(@Query("search") search: String? = null): List<KategoriPengeluaran>

    @POST("kategori")
    suspend fun tambahKategori(@Body kategori: KategoriPengeluaran): KategoriPengeluaran

    @PUT("kategori/{id}")
    suspend fun ubahKategori(
        @Path("id") id: Int,
        @Body kategori: KategoriPengeluaran
    ): KategoriPengeluaran

    @DELETE("kategori/{id}")
    suspend fun hapusKategori(@Path("id") id: Int): Response<Unit>

    // Pengeluaran
    @GET("pengeluaran")
    suspend fun getPengeluaran(@Query("search") search: String? = null): List<Pengeluaran>

    @GET("pengeluaran/{id}")
    suspend fun getPengeluaranById(@Path("id") id: Int): Pengeluaran

    @POST("pengeluaran")
    suspend fun tambahPengeluaran(@Body pengeluaran: Pengeluaran): Pengeluaran

    @PUT("pengeluaran/{id}")
    suspend fun ubahPengeluaran(
        @Path("id") id: Int,
        @Body pengeluaran: Pengeluaran
    ): Pengeluaran

    @DELETE("pengeluaran/{id}")
    suspend fun hapusPengeluaran(@Path("id") id: Int): Response<Unit>

    // Beranda
    @GET("ringkasan")
    suspend fun getRingkasan(): Ringkasan

    @Streaming
    @GET("pembayaran/{id}/bukti")
    suspend fun getBukti(@Path("id") id: Int): ResponseBody
}