package com.example.vroom.screen.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.vroom.R
import com.example.vroom.component.BtnPrimary
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingUiState
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import com.example.vroom.ui.theme.ScreenPadding
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SelectDate(
    viewModelBooking: BookingViewModel, // Hapus '= viewModel()'
    car_id: Int,
    navController: NavController
) {

    var selectedDatePickup by remember { mutableStateOf("tanggal pemesanan sewa mobil") }
    var selectedDateDropOut by remember { mutableStateOf("Belum memilih tanggal") }
    val state = viewModelBooking.uiState

    LaunchedEffect(state) {
        if (state is BookingUiState.Success) {
            navController.navigate("detail/${car_id}")
        }
    }


    Scaffold() { inner ->
        Surface(
            modifier = Modifier
                .padding(inner)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(ScreenPadding)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Select Date & Member",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Cancel",
                        color = Color.Blue
                    )
                }
                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth(),
                    color = Color.Gray
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Select Date",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Pickupdate(selectedDateText = selectedDatePickup, OnselectedDateText = {date ->
                    selectedDatePickup = date
                } )
                Spacer(Modifier.height(10.dp))
                Dropdate(selectedDateDropOut, OnselectedDateText = {data ->
                    selectedDateDropOut = data
                })
                Spacer(Modifier.height(10.dp))
              when (state) {
                  is BookingUiState.Loading -> {
                      CircularProgressIndicator()
                  }
                  else -> {
                      BtnPrimary(
                          text = "Proceed To Checkout",
                          onClick = {
                              println("LOG_KLIK: Tombol Proceed To Checkout disentuh!")
                              println("LOG_KLIK: Tanggal Pickup = $selectedDatePickup, Drop = $selectedDateDropOut")
                              viewModelBooking.pickupDate = selectedDatePickup
                              viewModelBooking.dropDate = selectedDateDropOut
                              viewModelBooking.AddToProssesCheckout(
                                  id_car = car_id,
                              )
                          },
                          modifier = Modifier,
                      )
                  }
              }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Pickupdate(selectedDateText: String, OnselectedDateText: (String) -> Unit) {
    val datePickerSate = rememberDatePickerState()
    var showPickerDate by remember { mutableStateOf(false) }

    Text(
        text = "Pickup Date",
        color = Color.Gray
    )
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = {showPickerDate = true}
            ),
        shape = RoundedCornerShape(50),
        label = {Text(text = selectedDateText)},
        enabled = false,
        readOnly = true,
        trailingIcon = { Icon(
            painter = painterResource(R.drawable.calendar),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        ) }
    )

    if (showPickerDate) {
        DatePickerDialog(
            onDismissRequest = {},
            confirmButton = {
                TextButton(
                    onClick = {
                        val miils = datePickerSate.selectedDateMillis
                        if (miils != null) {
                            val formatDate = Instant.ofEpochMilli(miils)
                                .atZone(ZoneId.systemDefault())
                                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))

                            OnselectedDateText(formatDate)
                        }
                        showPickerDate = false
                    }
                ) {
                    Text(
                        text = "Ok"
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {}
                ) {
                    Text(
                        text = "Batal"
                    )
                }
            }
        ) {
            DatePicker(
                state = datePickerSate
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Dropdate(selectedDateText: String, OnselectedDateText: (String) -> Unit) {
    val datePickerState = rememberDatePickerState()
    var showPickerDate by remember { mutableStateOf(false) }

    Text(
        text = "Drop Date",
        color = Color.Gray
    )
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = {
                    showPickerDate = true
                }
            ),
        enabled = false,
        readOnly = true,
        label = {Text(text = selectedDateText)},
        trailingIcon = { Icon(
            painterResource(R.drawable.calendar),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )},
        shape = RoundedCornerShape(50)
    )

    if (showPickerDate) {
        DatePickerDialog(
            onDismissRequest = {},
            confirmButton = {
                TextButton(
                    onClick = {
                        val millis = datePickerState.selectedDateMillis

                        if (millis != null) {
                            val formattedDate = Instant.ofEpochMilli(millis)
                                .atZone(ZoneId.systemDefault())
                                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))

                            OnselectedDateText(formattedDate)
                        }
                        showPickerDate = false
                    }
                ) {
                    Text(
                        text = "Ok"
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showPickerDate = false
                    }
                ) {
                    Text(
                        text = "Batal"
                    )
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                modifier = Modifier.verticalScroll(rememberScrollState())
            )
        }
    }
}