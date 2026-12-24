package com.example.vroom.screen.login

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vroom.data.api.RetrofitInstance
import com.example.vroom.data.dto.GoogleLoginRequest
import com.example.vroom.data.dto.LoginRequest
import com.example.vroom.data.dto.LoginRespond
import com.example.vroom.data.local.SessionManager
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

sealed interface LoginUiState {
    object Idle : LoginUiState
    object Loading : LoginUiState
    data class Success(val token: String, val Message: String) : LoginUiState
    data class Error(val errorMessage: String) : LoginUiState
    data class ErrorInput(val errorMessage: String) : LoginUiState
}

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    var usernameInput by mutableStateOf("")
        private set

    var passwordInput by mutableStateOf("")
        private set

    var uiState: LoginUiState by mutableStateOf(LoginUiState.Idle)
        private set

    fun OnEmailChanged(username: String) {
        usernameInput = username
    }

    fun OnPasswordChanged(newPassword: String) {
        passwordInput = newPassword
    }

    private val sessionManager = SessionManager(application.applicationContext)

    fun Login() {
        if (usernameInput.isBlank() || passwordInput.isBlank()) {
            uiState = LoginUiState.Error("email dan password tidak boleh kosong")
            return
        }

        viewModelScope.launch {
            uiState = LoginUiState.Loading

            try {
                val request = LoginRequest(username = usernameInput, password = passwordInput)
                val respond = RetrofitInstance.API.login(request)

                sessionManager.saveToken(respond.token)
                uiState = LoginUiState.Success(token = respond.token, Message = respond.Message)
            } catch (e: Exception) {
                uiState = LoginUiState.Error(e.localizedMessage ?: "failed connection on server")
            }
        }
    }

    fun LoginWithGoogle(context: Context, webClientId: String) {
        viewModelScope.launch {
            uiState = LoginUiState.Loading

            try {
                val GoogleConfiguration = GetGoogleIdOption.Builder()
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId(webClientId)
                    .build()

                val req = GetCredentialRequest.Builder()
                    .addCredentialOption(GoogleConfiguration)
                    .build()

                val credentialManager = CredentialManager.create(context)
                val result = credentialManager.getCredential(context, req)

                val googleId = GoogleIdTokenCredential.createFrom(result.credential.data)
                val idToken = googleId.idToken

                val respond = RetrofitInstance.API.GoogleLogin(
                    GoogleLoginRequest(id_token = idToken)
                )

                sessionManager.saveToken(respond.token)
                println("ssss: ${respond.token}")
                uiState = LoginUiState.Success(token = respond.token, Message = respond.Message)

            } catch (e: Exception) {
                Log.e("GOOGLE_LOGIN", "Pesan Error Google:", e)
                e.printStackTrace()

                uiState = LoginUiState.Error(e.localizedMessage ?: "Error nieh")
            }
        }
    }
}