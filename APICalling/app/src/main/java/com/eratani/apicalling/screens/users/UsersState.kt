package com.eratani.apicalling.screens.users

import androidx.compose.runtime.Stable
import com.eratani.apicalling.data.remote.UsersResponse

@Stable
data class UsersState(
    val isLoading: Boolean = false,
    val errorMessage: String = "",
    val users: List<UsersResponse> = emptyList(),
    val data: List<List<String>> = emptyList()
)
