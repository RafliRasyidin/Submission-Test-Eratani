package com.eratani.apicalling.data.local

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AppPreferences(context: Context): Preferences {
    private val sharedPreferences = context.getSharedPreferences("app_preferences", Context.MODE_PRIVATE)

    override suspend fun isLogin(): Boolean {
        return withContext(Dispatchers.IO) {
            sharedPreferences.getBoolean(Preferences.IS_LOGIN, false)
        }
    }

    override suspend fun login() {
        withContext(Dispatchers.IO) {
            sharedPreferences.edit {
                putBoolean(Preferences.IS_LOGIN, true)
            }
        }
    }

    override suspend fun logout() {
        withContext(Dispatchers.IO) {
            sharedPreferences.edit {
                putBoolean(Preferences.IS_LOGIN, false)
            }
        }
    }

    override suspend fun clear() {
        withContext(Dispatchers.IO) {
            sharedPreferences.edit { clear() }
        }
    }
}