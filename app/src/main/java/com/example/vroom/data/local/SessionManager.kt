package com.example.vroom.data.local

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class SessionManager(context: Context) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val pref = EncryptedSharedPreferences.create(
        context,
        "session_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveToken(token: String) {
        pref.edit().putString("auth_token", token).apply()
    }

    fun getToken(): String? {
        return pref.getString("auth_token", null)
    }

    fun isLoggin(): Boolean {
        return !getToken().isNullOrEmpty()
    }

    fun logout() {
        pref.edit().clear().apply()
    }
}