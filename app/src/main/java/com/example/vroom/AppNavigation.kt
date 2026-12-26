package com.example.vroom

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vroom.dashboard.DashboardScreen
import com.example.vroom.data.api.RetrofitInstance
import com.example.vroom.data.local.SessionManager
import com.example.vroom.screen.Payment.PaymentQris
import com.example.vroom.screen.reviewBooking.BookingDetail
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import com.example.vroom.screen.login.LoginScreen
import retrofit2.HttpException

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation(
    isDark: Boolean,
    onToggleChange: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val sessionManager = SessionManager(context)
    val startDestination = if (SessionManager(context).isLoggin()) "dashboard" else "login"
    val bookingViewModel: BookingViewModel = viewModel()

    LaunchedEffect(Unit) {
        try {
            val token = sessionManager.getToken()
            if (!token.isNullOrEmpty()) {
                val response = RetrofitInstance.API.GetUser(token = token)
            }
        } catch (e: HttpException) {
            if (e.code() == 401 || e.code() == 404) {
                sessionManager.logout()
                navController.navigate("login") {
                    popUpTo(0) { inclusive = true }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("detail/{car_id}") { data ->
            val userIdString = data.arguments?.getString("car_id")
            val userId: Int = userIdString?.toIntOrNull() ?: 0
            BookingDetail(
                idCar = userId,
                viewModel = bookingViewModel,
                onProsessCheckout = {
                    navController.navigate("payment_qris")
                }
            )
        }
        composable("dashboard") {
            DashboardScreen(
                onToBookingDetail = navController,
                bookingViewModel = bookingViewModel,
                isDark = isDark,
                onToggleChange = onToggleChange,
            )
        }
        composable("payment_qris") {
            PaymentQris(
                viewModel = bookingViewModel,
                onNavigateSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") {inclusive = true}
                    }
                }
            )
        }
    }
}
