package com.example.mykass.penyimpanan

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.mykass.modeldata.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStoreSesi by preferencesDataStore(name = "sesi_mykass")

class TokenStorage(private val context: Context) {

    private object Kunci {
        val ACCESS = stringPreferencesKey("access_token")
        val REFRESH = stringPreferencesKey("refresh_token")
        val ID = intPreferencesKey("id_users")
        val NAMA = stringPreferencesKey("nama")
        val EMAIL = stringPreferencesKey("email")
        val PERAN = stringPreferencesKey("peran")
    }

    private fun Preferences.keUser(): User? {
        val id = this[Kunci.ID] ?: return null
        return User(
            idUsers = id,
            nama = this[Kunci.NAMA] ?: "",
            email = this[Kunci.EMAIL] ?: "",
            peran = this[Kunci.PERAN] ?: "Anggota"
        )
    }

    val pengguna: Flow<User?> = context.dataStoreSesi.data.map { it.keUser() }

    suspend fun ambilAccessToken(): String? = context.dataStoreSesi.data.first()[Kunci.ACCESS]

    suspend fun ambilRefreshToken(): String? = context.dataStoreSesi.data.first()[Kunci.REFRESH]

    suspend fun ambilPengguna(): User? = context.dataStoreSesi.data.first().keUser()

    suspend fun simpanSesi(accessToken: String, refreshToken: String, user: User) {
        context.dataStoreSesi.edit {
            it[Kunci.ACCESS] = accessToken
            it[Kunci.REFRESH] = refreshToken
            it[Kunci.ID] = user.idUsers
            it[Kunci.NAMA] = user.nama
            it[Kunci.EMAIL] = user.email
            it[Kunci.PERAN] = user.peran
        }
    }

    suspend fun simpanToken(accessToken: String, refreshToken: String) {
        context.dataStoreSesi.edit {
            it[Kunci.ACCESS] = accessToken
            it[Kunci.REFRESH] = refreshToken
        }
    }

    suspend fun hapusSesi() {
        context.dataStoreSesi.edit { it.clear() }
    }
}