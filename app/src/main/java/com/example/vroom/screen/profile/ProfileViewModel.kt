package com.example.vroom.screen.profile

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vroom.data.api.RetrofitInstance
import com.example.vroom.data.dto.User
import com.example.vroom.data.local.SessionManager
import kotlinx.coroutines.launch

sealed interface ProfileUiState{
    object Loading: ProfileUiState
    object Idle: ProfileUiState
    data class Success(val message: String, val data: User): ProfileUiState
    data class Error(val error: String): ProfileUiState
}

class ProfileViewModel(application: Application): AndroidViewModel(application) {
    val sessionManager = SessionManager(context = application.applicationContext)
    var uiState: ProfileUiState by mutableStateOf(ProfileUiState.Idle)

    fun GetUserProfile() {
        val token = sessionManager.getToken()
        viewModelScope.launch {
            try {
                if (!token.isNullOrEmpty()) {
                    val respond = RetrofitInstance.API.GetUser(token)
                    uiState = ProfileUiState.Success(message = respond.message, data = respond.data)
                }
            } catch(e: Exception) {
                uiState = ProfileUiState.Error(error = e.localizedMessage)
            }
        }
    }
}