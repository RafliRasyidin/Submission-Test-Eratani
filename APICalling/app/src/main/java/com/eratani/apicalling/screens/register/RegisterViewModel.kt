package com.eratani.apicalling.screens.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eratani.apicalling.data.remote.RetrofitClient
import com.eratani.apicalling.data.remote.UserRequest
import com.eratani.apicalling.utils.Gender
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException

class RegisterViewModel: ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()

    fun register() {
        viewModelScope.launch {
            runCatching {
                _state.update { it.copy(isLoading = true) }
                val request = UserRequest(
                    name = state.value.username,
                    email = state.value.email,
                    status = "active",
                    gender = state.value.gender
                )
                RetrofitClient.apiService.postUsers(request)
            }.onSuccess { response ->
                _state.update { it.copy(isLoading = false, isSuccess = true) }
            }.onFailure { e ->
                _state.update { it.copy(isLoading = false, isFailed = true) }
                when (e) {
                    is HttpException -> {
                        val code = e.code()
                        if (code == 422) {
                            _state.update { it.copy(errorMessage = "Email is already taken") }
                        } else {
                            _state.update { it.copy(errorMessage = "Unknown error occurred") }
                        }
                    }
                    else -> _state.update { it.copy(errorMessage = "Unknown error occurred") }
                }
            }
        }
    }

    fun setUsername(username: String) {
        _state.update { it.copy(username = username) }
    }

    fun setEmail(email: String) {
        _state.update { it.copy(email = email) }
    }

    fun setGender(selectedIndex: Int) {
        _state.update {
            it.copy(
                gender = when (selectedIndex) {
                    0 -> Gender.MALE
                    else -> Gender.FEMALE
                }
            )
        }
    }

}