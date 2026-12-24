package com.example.vroom.screen.reviewBooking

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.vroom.R
import com.example.vroom.component.BtnPrimary
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingUiState
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import com.example.vroom.screen.home.DetailCarUiState
import com.example.vroom.screen.home.Fiture
import com.example.vroom.screen.home.HomeViewModel
import com.example.vroom.ui.theme.FontJakartaPlus


@Composable
fun BookingDetail(
    viewModel: BookingViewModel,
    viewModelHome: HomeViewModel = viewModel(),
    idCar: Int,
    onProsessCheckout: () -> Unit
) {
    val stateBooking = viewModel.uiState
    val stateCar = viewModelHome.uiStateDetailCar
    var priceRental by remember { mutableStateOf("") }


        println("LOG_STATE_BOOKING: Status stateBooking saat ini adalah -> $stateBooking")

    LaunchedEffect(idCar) {
        viewModelHome.GetCarByID(idCar)
    }
    Surface(
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold() { inner ->
            Column(
                modifier = Modifier
                    .padding(inner)
                    .padding(horizontal = 5.dp)
            ) {
                HeaderBooking()
                Spacer(Modifier.height(20.dp))
                when (stateCar) {
                    is DetailCarUiState.Loading -> {
                        CircularProgressIndicator()
                    }

                    is DetailCarUiState.Success -> {
                        val data = stateCar.data
                        println("LogBooking Detail by ID Seat: ${data.seat}, Name: ${data.name}")
                        priceRental = data.rental_price.toString()
                        CarDetailBooking(
                            name = data.name ?: "",
                            engine = data.horse_power,
                            gear = data.gear,
                            seat = data.seat,
                            image = data.images[0],
                            price = data.rental_price.toString().removeSuffix(".0")
                        )
                    }

                    else -> {}
                }
                Spacer(Modifier.height(10.dp))
                DateAndDropBooking(
                    {
                        println("Sudah di Klik!")
                    },
                    dropDate = viewModel.dropDate,
                    pickupDate = viewModel.pickupDate
                )

                Spacer(Modifier.height(10.dp))

                when (stateBooking) {
                    is BookingUiState.Idle -> {
                        Text(
                            text = "Ada IDLE oyyy",
                            fontSize = 28.sp,
                            color = Color.Red
                        )
                    }

                    is BookingUiState.Loading -> {
                        Text(
                            text = "Ada Loading oyyy",
                            fontSize = 28.sp,
                            color = Color.Red
                        )
                        CircularProgressIndicator()
                    }

                    is BookingUiState.Success -> {
                        val data = stateBooking.data
                        println("Kinggg = ${data?.IdOrder} dan ${data?.Days}")
                      BookingSummary(
                          price = priceRental,
                          days = data?.Days,
                          discount = data?.Discount,
                          tax = data?.Tax,
                          totalRentalPrice = data?.TotalRentalPrice,
                          grandTotal = data?.GrandTotal
                      )
                    }

                    is BookingUiState.SuccessPayment -> {
                        val data = stateBooking.data
                        println("Log Data Payment = ${data.paymentType} dan ${data.orderId}")
                    }

                    is BookingUiState.Error -> {
                        Text(
                            text = "Ada Error oyyy",
                            fontSize = 28.sp,
                            color = Color.Red
                        )
                    }

                    else -> {}
                }

                Spacer(Modifier.height(10.dp))

                PaymentMethod(
                    selectedPayment = viewModel.selectedPayment,
                    onPaymentSelected = {newPayment ->
                        viewModel.selectedPayment = newPayment
                    }
                )
                Spacer(Modifier.height(10.dp))
                BtnPrimary(
                    text = "Prosess To Checkout",
                    onClick = {
                        val bookingData = (stateBooking as? BookingUiState.Success)?.data
                        bookingData?.let { data ->
                            viewModel.ProsessPaymentQr(
                                idOrder = data.IdOrder,
                                id_car = data.IdCar
                            )
                        }
                        onProsessCheckout()
                    },
                    color = Color.Blue,
                    modifier = Modifier,
                )
            }
        }
    }
}


@Composable
fun CarDetailBooking(
    name: String,
    engine: String,
    gear: String,
    seat: String,
    image: String,
    price: String
) {
    Row() {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(color = Color(0xFFF7F7F7), shape = RoundedCornerShape(20))
        ) {
            AsyncImage(
                model = image,
                contentDescription = null,
                clipToBounds = true
            )
        }
        Spacer(Modifier.width(15.dp))
        Column() {
            Text(
                text = name
            )
            Spacer(Modifier.width(10.dp))
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                item {
                    Fiture(
                        image = R.drawable.engine,
                        text = engine
                    )
                }
                item {
                    Fiture(
                        image = R.drawable.gear,
                        text = gear
                    )
                }
                item {
                    Fiture(
                        image = R.drawable.seat,
                        text = seat
                    )
                }
            }
            Text(
                buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    ) {
                        append(
                            text = price
                        )
                    }

                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp
                        )
                    ) {
                        append(
                            text = "/day"
                        )
                    }
                }
            )
        }
    }
}

@Composable
fun FitureBooking(image: Int, text: String) {
    Row(
        modifier = Modifier
            .background(color = Color(0xFFF7F7F7), shape = RoundedCornerShape(50))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier = Modifier,
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.width(3.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            fontFamily = FontJakartaPlus,
            color = Color.Black
        )
    }
}

@Composable
fun DateAndDropBooking(onEditClick: () -> Unit, dropDate: String, pickupDate: String) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.2f else 1.0f,
        animationSpec = spring(
            dampingRatio = 0.4f,
            stiffness = 400f
        )
    )
    Row(modifier = Modifier
        .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Column() {
            Text(
                text = "Date & Members",
                fontFamily = FontJakartaPlus,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = "Date",
                fontFamily = FontJakartaPlus,
                fontSize = 14.sp,
                color = Color(0xFF7B7B7B)
            )
            Text(
                text = "${dropDate} - ${pickupDate}",
                fontFamily = FontJakartaPlus,
                fontSize = 16.sp
            )
        }
        Image(
            painterResource(R.drawable.edit),
            contentDescription = null,
            modifier = Modifier
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale
                )
                .clickable(
                    interactionSource = interactionSource,
                    indication = null
                ) {
                   onEditClick()
                }
        )
    }
}

@Composable
fun BookingSummary(price: String, days: Int?, discount: Int?, tax: Int?, totalRentalPrice: Double?, grandTotal: Double?) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "Booking Summary",
            fontFamily = FontJakartaPlus,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        RowSpaceBetween(
            title = "$$price X $days Day",
            value = "$totalRentalPrice",
            color = Color.Gray,
            fontSize = 16.sp,
        )

        RowSpaceBetween(
            title = "Discount",
            value = "$discount",
            color = Color.Gray,
            fontSize = 16.sp,
        )

        RowSpaceBetween(
            title = "Tax",
            value = "$tax",
            color = Color.Gray,
            fontSize = 16.sp,
        )

        HorizontalDivider(
            color = Color.Gray
        )
        Spacer(Modifier.height(10.dp))
        RowSpaceBetween(
            title = "Grand Total",
            value = "$grandTotal",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun RowSpaceBetween(title: String, value: String, color: Color = Color.Unspecified, fontSize: TextUnit, fontWeight: FontWeight = FontWeight.Normal) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            color = color,
            fontSize = fontSize,
            fontWeight = fontWeight,
            fontFamily = FontJakartaPlus
        )
        Text(
            text = value,
            color = color,
            fontSize = fontSize,
            fontFamily = FontJakartaPlus
        )
    }
}

@Composable
fun HeaderBooking() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow),
            contentDescription = null,
            modifier = Modifier
                .size(20.dp)
                .align(Alignment.TopStart)
        )

        Text(
            text = "Review Booking",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(alignment = Alignment.Center)
        )
    }
}