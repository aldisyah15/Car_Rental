package com.example.vroom.screen.reviewBooking.viewModelBooking

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vroom.data.api.RetrofitInstance
import com.example.vroom.data.dto.Booking
import com.example.vroom.data.dto.RequestBooking
import com.example.vroom.data.dto.RequestPaymentType
import com.example.vroom.data.dto.RespondBookinglist
import com.example.vroom.data.dto.RespondPayment
import com.example.vroom.data.local.SessionManager
import kotlinx.coroutines.launch
import retrofit2.HttpException

sealed interface BookingUiState {


    object Idle : BookingUiState
    object Loading : BookingUiState
    data class Success(val message: String? = "", val data: Booking? = null, val bookings: List<Booking> = emptyList()): BookingUiState
    data class SuccessPayment(val message: String, val data: RespondPayment): BookingUiState
    data class Error(val error: String): BookingUiState
}

class BookingViewModel(application: Application): AndroidViewModel(application) {
    val sessionManager = SessionManager(context = application.applicationContext)
    var uiState: BookingUiState by mutableStateOf(BookingUiState.Idle)
    var pickupDate by mutableStateOf("")
    var dropDate by mutableStateOf("")
    var selectedPayment by mutableStateOf("Gopay")

    fun resetBookingState() {
        uiState = BookingUiState.Idle
        pickupDate = ""
        dropDate = ""
    }

    fun AddToProssesCheckout(id_car: Int) {
        val rawToken = sessionManager.getToken()
        println("LOG_DEBUG_KOTLIN -> Token saat ini: $rawToken")
        println("LOG_DEBUG_KOTLIN -> pickupDate: $pickupDate, dropDate: $dropDate, idCar: $id_car")

        // 1. Validasi input tanggal sebelum request ke server
        if (pickupDate.isBlank() || pickupDate == "tanggal pemesanan sewa mobil" ||
            dropDate.isBlank() || dropDate == "Belum memilih tanggal") {
            uiState = BookingUiState.Error("Silakan pilih tanggal pickup dan drop date terlebih dahulu")
            return
        }

        viewModelScope.launch {
            uiState = BookingUiState.Loading

            try {
                if (!rawToken.isNullOrEmpty()) {
                    val formattedToken = if (rawToken.startsWith("Bearer ")) rawToken else "Bearer $rawToken"

                    val respond = RetrofitInstance.API.PostProsesCheckout(
                        token = formattedToken,
                        respond = RequestBooking(
                            pickupDate = pickupDate,
                            dropDate = dropDate,
                            id_Car = id_car
                        )
                    )
                    println("LOG_SUCCESS -> Message: ${respond.data}")
                    uiState = BookingUiState.Success(message = respond.message, data = respond.data)
                } else {
                    uiState = BookingUiState.Error("Token tidak ditemukan, silakan login kembali")
                }
            } catch (e: HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                Log.e("BookingDebug", "Masuk ke catch HttpException! Code: ${e.code()}, Body: $errorBody", e)
                uiState = BookingUiState.Error("HTTP ${e.code()}: ${errorBody ?: e.message()}")
            } catch (e: Exception) {
                Log.e("BookingDebug", "Masuk ke catch exception!", e)
                uiState = BookingUiState.Error("Terjadi error: ${e.localizedMessage}")
            }
        }
    }

    fun GetAllbooking() {
        try {
            viewModelScope.launch {
                val token = sessionManager.getToken()
                if (token != null) {
                    val respond = RetrofitInstance.API.GetBookingAll(
                        token = token
                    )
                    uiState = BookingUiState.Success(message = respond.message, bookings = respond.data)
                }
            }
        } catch (e: Exception) {
            uiState = BookingUiState.Error(error = "Error ${e.localizedMessage}")
        }
    }

    fun ProsessPaymentQr(idOrder: Long, id_car: Int) {

        try {
            viewModelScope.launch {
                val token = sessionManager.getToken()
                println("dari ProsessPaymentQr: $idOrder")
                println("dari ProsessPaymentQr: $idOrder")
                if (token != null) {
                    val respond = RetrofitInstance.API.ProsesPaymentQr(
                        token = token,
                        idOrder = idOrder,
                        paymentType = RequestPaymentType(
                            paymentType = selectedPayment,
                            pickupDate = pickupDate,
                            dropDate = dropDate,
                            idCar = id_car
                        )
                    )
                    uiState = BookingUiState.SuccessPayment(message = respond.message, data = respond.data)
                }
            }
        }catch(e: Exception) {
            uiState = BookingUiState.Error("Terjadi Errro di Payment: ${e.localizedMessage}")
        }
    }
}
