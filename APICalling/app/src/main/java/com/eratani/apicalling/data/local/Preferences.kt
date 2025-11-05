package com.eratani.apicalling.data.local

import com.eratani.apicalling.data.remote.UsersResponse

interface Preferences {
    suspend fun isLogin(): Boolean
    suspend fun login()
    suspend fun logout()
    suspend fun clear()

    companion object {
        const val IS_LOGIN = "is_login"
    }
}