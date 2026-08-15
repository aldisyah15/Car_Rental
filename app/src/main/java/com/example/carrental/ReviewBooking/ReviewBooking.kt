package com.example.carrental.ReviewBooking

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.carrental.Home.CarList
import com.example.carrental.R
import com.example.carrental.booking_confirmed.BookingConfirmed
import com.example.carrental.ui.components.AppButton
import com.example.carrental.ui.theme.FontSize
import com.example.carrental.ui.theme.PlusJakartaSansFont
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ReviewBooking(navHostController: NavHostController, id : String?) {
    val cars = CarList.find { it.id == id }
    val showDialogDate = remember { mutableStateOf(false) }
    val datePickerState = rememberDateRangePickerState()
    val startdate = convertMillisToDate(datePickerState.selectedStartDateMillis ?: 0)
    val endDate = convertMillisToDate(datePickerState.selectedEndDateMillis ?: 0)
    var ispayment by remember { mutableStateOf(false) }

    val startMillis = datePickerState.selectedStartDateMillis ?: 0L
    val endMillis = datePickerState.selectedEndDateMillis ?: 0L

    val diffInMillis = endMillis - startMillis
    val diffInDays = java.util.concurrent.TimeUnit.MILLISECONDS.toDays(diffInMillis)
    val totalDays = if (diffInDays <= 0) 1 else diffInDays + 1


    Scaffold() { innerpadding ->
        Surface(
            color = if (isSystemInDarkTheme()) Color.Black else Color.White,
            contentColor = if (isSystemInDarkTheme()) Color.White else Color.Black,
            modifier = Modifier
                .padding(innerpadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 5.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(vertical = 20.dp)
                ) {
                    BackStack(navHostController = navHostController)
                    Spacer(Modifier.fillMaxWidth(0.3f))
                    Text(
                        text = "Review Booking",
                        fontFamily = PlusJakartaSansFont,
                        fontSize = FontSize.lg,
                        fontWeight = FontWeight.Bold
                    )
                }
                DetailCar(img = cars?.imageID[0]!!, name = cars.name, price = cars.rentalPrice, seat = cars.seat, gear = cars.gearType, enginge = cars.machineType)
                Spacer(Modifier.height(20.dp))
                dateRental(
                    start = startdate,
                    end = endDate,
                    onClick = { showDialogDate.value = !showDialogDate.value })
                Spacer(Modifier.height(20.dp))
                BookingSummary({ispayment = true})
            }
            if (showDialogDate.value) {
                DatePickerDialog(
                    onDismissRequest = { showDialogDate.value = false },
                    confirmButton = {
                        TextButton(
                            onClick = { showDialogDate.value = false }
                        ) {
                            Text(
                                text = "Ok",
                                fontFamily = PlusJakartaSansFont,
                                fontSize = FontSize.sm
                            )
                        }
                    }
                ) {
                    DateRangePicker(
                        state = datePickerState,
                    )
                }
            }
            if (ispayment) {
                ModalBottomSheet(
                    onDismissRequest = {  },
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                    containerColor = if (isSystemInDarkTheme()) Color.Black else Color.White,
                    dragHandle = null
                ) {
                    BookingConfirmed()
                }
            }
        }
    }
}

@Composable
fun BackStack(navHostController: NavHostController) {
    Image(
        painter = painterResource(R.drawable.arrow_left),
        contentDescription = null,
        colorFilter = ColorFilter.tint(if (isSystemInDarkTheme()) Color.White else Color.Black),
        modifier = Modifier
            .size(25.dp)
            .clickable(
                onClick = { navHostController.navigate("Home") }
            )
    )
}

@Composable
fun DetailCar(img: Int, name: String, price: String, seat: String, gear: String, enginge: String) {
    Row() {
        Image(
            painter = painterResource(img),
            contentDescription = null,
            modifier = Modifier
                .size(100.dp)
                .background(color = Color.Gray, shape = RoundedCornerShape(20.dp))
        )

        Column(
            modifier = Modifier
                .padding(start = 15.dp)
        ) {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = FontSize.md,
                fontFamily = PlusJakartaSansFont
            )
            Spacer(Modifier.height(8.dp))
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Fiture(img = R.drawable.seat, text = seat)
                }
                item {
                    Fiture(img = R.drawable.gear, text = gear)
                }
                item {
                    Fiture(img = R.drawable.engine1, text = enginge)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Bold,
                            fontFamily = PlusJakartaSansFont,
                            fontSize = FontSize.md
                        )
                    ) {
                        append(price)
                    }

                    withStyle(
                        style = SpanStyle(
                            fontFamily = PlusJakartaSansFont,
                            color = Color(0xFF7B7B7B),
                            fontSize = FontSize.xs
                        )
                    ) {
                        append("/day")
                    }
                }
            )


        }
    }
}

@Composable
fun Fiture(img: Int, text: String) {
    Row(
        modifier = Modifier
            .height(36.dp)
            .background(
                color = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(0xFFF7F7F7),
                shape = RoundedCornerShape(50)
            )
            .padding(10.dp)
    ) {
        Image(
            painter = painterResource(img),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(5.dp))

        Text(
            text = text,
            fontSize = FontSize.sm,
            fontFamily = PlusJakartaSansFont
        )
    }
}

@Composable
fun dateRental(end: String, start: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 10.dp)
    ) {
        Text(
            text = "Date & Member",
            fontSize = FontSize.lg,
            fontFamily = PlusJakartaSansFont,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(15.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column() {
                Text(
                    text = "Date",
                    fontSize = FontSize.sm,
                    color = Color(0xFF7B7B7B)
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    text = "${start} - ${end}"
                )
            }
            Image(
                painter = painterResource(R.drawable.button_date),
                contentDescription = null,
                Modifier
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onClick
                    ),
            )
        }
    }
}

@Composable
fun BookingSummary(isPayment: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Text(
            text = "Booking Summary",
            fontFamily = PlusJakartaSansFont,
            fontWeight = FontWeight.Bold,
            fontSize = FontSize.lg
        )
        SummaryItem(label = "$3800 x 4 Days", value = "$15200")
        SummaryItem(label = "Total", value = "$45200")
        SummaryItem(label = "Tax", value = "$10")
        HorizontalDivider()
        SummaryItem(
            label = "Grand Total",
            value = "$46300",
            color = Color.Black,
            fontWeght = FontWeight.Bold
        )
        PaymentMethod()
        AppButton(
            text = "Checkout",
            onClick = isPayment,
            modifier = Modifier.fillMaxWidth(),
            bgColor = Color.Blue,
            txColor = Color.White
        )
    }
}

@Composable
fun SummaryItem(
    label: String,
    value: String,
    color: Color = Color(0xFFA1A1A1),
    fontWeght: FontWeight = FontWeight.Normal
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = FontSize.md,
            fontFamily = PlusJakartaSansFont,
            color = color,
            fontWeight = fontWeght
        )
        Text(
            text = value,
            fontSize = FontSize.md,
            fontFamily = PlusJakartaSansFont
        )
    }
}

@Composable
fun PaymentMethod() {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Payment Method",
            fontWeight = FontWeight.Bold,
            fontSize = FontSize.lg,
            fontFamily = PlusJakartaSansFont
        )
        PaymentMethodItem(img = R.drawable.debit_card, text = "Credit/Debit Card")
        PaymentMethodItem(img = R.drawable.paypal, text = "Paypal")
    }
}

@Composable
fun PaymentMethodItem(img: Int, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(img),
                contentDescription = ""
            )
            Text(
                text = text,
                fontSize = FontSize.md,
                fontFamily = PlusJakartaSansFont,
                fontWeight = FontWeight.Bold
            )
        }
        RadioButton(
            selected = false,
            colors = RadioButtonDefaults.colors(Color.Blue),
            onClick = { /*TODO*/ }
        )
    }
}

fun convertMillisToDate(millis: Long?): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(millis ?: 0))
}
