package com.example.vroom.dashboard

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.vroom.screen.bookings.BookingScreen
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import com.example.vroom.screen.favorite.FavoriteScreen
import com.example.vroom.screen.home.BottomBar
import com.example.vroom.screen.home.HomeScreen
import com.example.vroom.screen.profile.ProfileScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardScreen(
    onToBookingDetail: NavHostController,
    bookingViewModel: BookingViewModel,
    isDark: Boolean,
    onToggleChange: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route ?: "Home"

    Scaffold(
        bottomBar = {
            BottomBar(
                currentRoute = currentRoute,
                onNavigate = { targetRoute ->
                    navController.navigate(targetRoute) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "Home",
            modifier = Modifier.padding(innerPadding)
        ) {

            composable("Home") {
                HomeScreen(
                    navHostController = onToBookingDetail,
                    navController = navController,
                    bookingViewModel = bookingViewModel // Diteruskan ke HomeScreen
                )
            }
            composable("Favorite") {
                FavoriteScreen(navController = navController)
            }
            composable("Bookings") {
                BookingScreen(
                    viewModelBooking = bookingViewModel
                )
            }
            composable("Profile") {
                ProfileScreen(
                    isDark = isDark,
                    onToggleChange = onToggleChange
                )
            }
        }
    }
}