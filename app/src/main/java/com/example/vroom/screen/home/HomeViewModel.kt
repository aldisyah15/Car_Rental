package com.example.vroom.screen.home

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vroom.data.api.RetrofitInstance
import com.example.vroom.data.dto.Car
import com.example.vroom.data.dto.CarDetail
import com.example.vroom.data.dto.RespondUser
import com.example.vroom.data.dto.User
import com.example.vroom.data.local.SessionManager
import kotlinx.coroutines.launch
import retrofit2.HttpException

sealed interface HomeUiState {
    object Loading : HomeUiState
    data class Success(
        val cars: List<Car> = emptyList(),
        val users: User? = null,
        val message: String = "",
    ): HomeUiState
    data class Error(
        val error: String
    ): HomeUiState
}

sealed interface DetailCarUiState {
    object Loading: DetailCarUiState
    data class Success(
        val message: String,
        val data: CarDetail
    ): DetailCarUiState
    data class Error(
        val error: String
    ): DetailCarUiState
}

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    val sessionManager = SessionManager(application.applicationContext)
    var uiState: HomeUiState by mutableStateOf(HomeUiState.Loading)
    var uiStateDetailCar: DetailCarUiState by mutableStateOf(DetailCarUiState.Loading)

    init {
        refreshdata()
    }
    fun refreshdata() {
        viewModelScope.launch {
            uiState = HomeUiState.Loading
            try {
                val token = sessionManager.getToken()
                if (token != null) {
                    val respondCar = RetrofitInstance.API.getCar(
                        token = "Bearer ${token}",
                        page_size = 10,
                        page = 1
                    )
                    val respondUser = RetrofitInstance.API.GetUser(
                        token = "Bearer ${token}"
                    )

                    uiState = HomeUiState.Success(
                        cars = respondCar.data,
                        users = respondUser.data,
                        message = "sukses"
                    )
                }
            } catch (e: HttpException) {
                if (e.code() == 401) {
                    sessionManager.logout()
                } else {
                    uiState = HomeUiState.Error(
                        error = "error di server : ${e.localizedMessage}"
                    )
                }
            }
        }
    }

    fun GetCarByID(idcar: Int) {
        viewModelScope.launch {
            try {
                val token = sessionManager.getToken()
                if (token != null) {
                    val respond = RetrofitInstance.API.getCarById(token = token, idcar)
                    println("print Log dari viewmodel GetCarByID: ${respond}")
                    println("Log Name dan Seat: ${respond.data.name} dan ${respond.data.seat}")
                    println("Log Id dan Brand: ${respond.data.id} dan ${respond.data.brand}")
                    uiStateDetailCar = DetailCarUiState.Success(message = respond.message, data = respond.data)
                }
            }catch (e: HttpException) {
             if (e.code() == 400) {
                 uiStateDetailCar = DetailCarUiState.Error(
                     error = "${e.message()}"
                 )
             }
            }
        }
    }
}