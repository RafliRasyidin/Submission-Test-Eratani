package com.eratani.apicalling.screens.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eratani.apicalling.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UsersViewModel : ViewModel() {

    private val _state = MutableStateFlow(UsersState())
    val state = _state.asStateFlow()

    init {
        getUsers()
    }

    fun getUsers() {
        viewModelScope.launch {
            runCatching {
                _state.update { it.copy(isLoading = true) }
                RetrofitClient.apiService.getUsers()
            }.onSuccess { users ->
                _state.update {
                    it.copy(
                        users = users,
                        isLoading = false
                    )
                }
            }.onFailure { e ->
                e.printStackTrace()
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}