package com.mykass.app.apiservice

import com.mykass.app.modeldata.AuthResponse
import com.mykass.app.modeldata.CatatTunaiRequest
import com.mykass.app.modeldata.Iuran
import com.mykass.app.modeldata.KategoriPengeluaran
import com.mykass.app.modeldata.LoginRequest
import com.mykass.app.modeldata.Pembayaran
import com.mykass.app.modeldata.Pengeluaran
import com.mykass.app.modeldata.RefreshRequest
import com.mykass.app.modeldata.RegisterRequest
import com.mykass.app.modeldata.Ringkasan
import com.mykass.app.modeldata.User
import com.mykass.app.modeldata.VerifikasiRequest
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PUT
import retrofit2.http.POST
import retrofit2.http.Part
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
        @Query("status") status: String? = null
    ): List<Pembayaran>

    @GET("pembayaran/{id}")
    suspend fun getPembayaranById(@Path("id") id: Int): Pembayaran

    @POST("pembayaran")
    suspend fun catatTunai(@Body request: CatatTunaiRequest): Pembayaran

    @Multipart
    @PUT("pembayaran/{id}")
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
}