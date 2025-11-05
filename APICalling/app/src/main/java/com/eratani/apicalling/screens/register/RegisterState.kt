package com.eratani.apicalling.screens.register

import com.eratani.apicalling.utils.Gender

data class RegisterState(
    val username: String = "",
    val email: String = "",
    val gender: String = Gender.MALE,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val isFailed: Boolean = false,
    val errorMessage: String = ""
)
