package com.example.carrental

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.carrental.Home.HomePage
import com.example.carrental.Login.Login
import com.example.carrental.Onboarding.Onboarding
import com.example.carrental.Register.Register
import com.example.carrental.ReviewBooking.ReviewBooking
import com.example.carrental.booking_confirmed.BookingConfirmed

@Composable
fun AppNavigation() {

    val NavigationController = rememberNavController()

    NavHost(
        navController = NavigationController,
        startDestination = "OnBoarding"
    ) {
        composable("OnBoarding") {
            Onboarding(onFinish = {
                NavigationController.navigate("Login")
            })
        }
        composable("Login") {
            Login(
                home = {
                    NavigationController.navigate("Home")
                },
                registerNowPage = {
                    NavigationController.navigate("Register")
                }
            )
        }
        composable("Home") {
            HomePage(navController = NavigationController)
        }
        composable("Register") {
            Register(onLogin = {
                NavigationController.navigate("Login")
            }, navController = NavigationController)
        }
        composable("Booking/{id}",
            arguments = listOf(navArgument(name = "id") {type = NavType.StringType})
        ) { data ->
            val idCar = data.arguments?.getString("id")
            ReviewBooking(navHostController = NavigationController, id = idCar)
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { data ->
            val idCar = data.arguments?.getString("id")
            CarDetailScreen(id = idCar, navController = NavigationController, navBooking = NavigationController)
        }

        composable("BookingPayment") {
            BookingConfirmed()
        }
    }
}

