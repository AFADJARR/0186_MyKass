package com.mykass.app.penyimpanan

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.mykass.app.modeldata.User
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
}