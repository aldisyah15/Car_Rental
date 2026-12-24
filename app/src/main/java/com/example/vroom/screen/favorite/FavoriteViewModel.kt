package com.example.vroom.screen.favorite

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vroom.data.api.RetrofitInstance
import com.example.vroom.data.dto.Favorite
import com.example.vroom.data.dto.ResponseFavorite
import com.example.vroom.data.local.SessionManager
import kotlinx.coroutines.launch

sealed interface FavoriteUiState {
    object Idle : FavoriteUiState
    object Loading : FavoriteUiState
    data class Success(val message: String, val data: List<ResponseFavorite> = emptyList()) : FavoriteUiState
    data class Error(val error: String) : FavoriteUiState
}

class FavoriteViewModel(application: Application): AndroidViewModel(application) {
    val sessionManager = SessionManager(application.applicationContext)
    var uiState: FavoriteUiState by mutableStateOf(FavoriteUiState.Idle)

    init {
        GetFavoriteCar()
    }

    fun GetFavoriteCar() {
        viewModelScope.launch {
            uiState = FavoriteUiState.Loading

            try {
                val token = sessionManager.getToken()
                if (token != null) {
                    val respond = RetrofitInstance.API.GetFavorite(token = token)
                    uiState = FavoriteUiState.Success(message = respond.message ?: "", data = respond.data ?: emptyList())
                }
            } catch (e: Exception) {
                uiState = FavoriteUiState.Error(error = "Error di server: ${e.localizedMessage}")
            }
        }
    }

    fun ToggleFavorite(username: String, carId: Int) {
        viewModelScope.launch {
            uiState = FavoriteUiState.Loading

            try {
                val token = sessionManager.getToken()

                if (token != null) {
                    val respond = RetrofitInstance.API.PostFavorite(
                        token = token,
                        fav = Favorite(username, carId)
                    )
                    GetFavoriteCar()
                    uiState = FavoriteUiState.Success(message = respond.message)
                }
            }catch (e: Exception) {
                uiState = FavoriteUiState.Error(error = "Error di server: ${e.localizedMessage}")
            }
        }
    }



}