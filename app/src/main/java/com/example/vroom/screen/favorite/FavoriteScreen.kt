package com.example.vroom.screen.favorite

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.vroom.R
import com.example.vroom.screen.home.CarDetail
import com.example.vroom.ui.theme.ScreenPadding
import com.example.vroom.ui.theme.VRoomTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FavoriteScreen(
    viewModel: FavoriteViewModel = viewModel(),
    navController: NavController
) {
    LaunchedEffect(Unit) {
        viewModel.GetFavoriteCar()
    }
    val stateUi = viewModel.uiState
    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = MaterialTheme.colorScheme.surface,

    ) {
        Column(
            modifier = Modifier
                .padding(ScreenPadding)
        ) {
            HeaderFavorite(navController = navController)
            when(stateUi) {
                is FavoriteUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is FavoriteUiState.Error -> {
                    Text(
                        text = "Error : ${stateUi.error}"
                    )
                }
                is FavoriteUiState.Success ->  {
                    val data = stateUi.data
                    println("Favorite DEBUG data: ${data}")
                    if (data.isEmpty() ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 7.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "Mobil Favorit tidak ada",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 30.sp,
                                )
                            }
                    }
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                      items(
                          items = data,
                      ) { car ->
                          println("Favorite DEBUG: ${car.name}")
                          CarDetail(
                              carText = car.name,
                              price = car.rental_price.toString(),
                              engine = car.horse_power,
                              gear = car.gear,
                              seat = car.seat,
                              car_id = car.idCar,
                              onFavoriteClick = {},
                              onNavigateToDetail = navController,
                              navController = navController
                          )
                      }
                    }
                }

                else -> {}
            }
        }
    }
}

@Composable
fun HeaderFavorite(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow),
            contentDescription = null,
            modifier = Modifier.size(20.dp).align(Alignment.TopStart)
                .clickable(
                    onClick = {
                        navController.navigate("Home")
                    }
                )
        )

        Text(
            text = "My Favorite Car",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(alignment = Alignment.Center)
        )
    }
}
