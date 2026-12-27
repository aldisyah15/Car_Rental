package com.example.vroom.screen.bookings

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.vroom.R
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingUiState
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import com.example.vroom.ui.theme.ScreenPadding
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun BookingScreen(
    viewModelBooking: BookingViewModel
) {
    var selectedindex by remember { mutableIntStateOf(0) }
    val uiState = viewModelBooking.uiState

    LaunchedEffect(Unit) {
        viewModelBooking.GetAllbooking()
    }

    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(ScreenPadding)
        ) {
            Text(
                text = "Bookings",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Spacer(Modifier.height(15.dp))
            BookingTabSwitcher(selected = selectedindex, selectedByIndex = { newindex ->
                selectedindex = newindex
            })
            Spacer(Modifier.height(10.dp))

            if (selectedindex == 0) {
                when (val state = uiState) {
                    is BookingUiState.Loading -> {
                        CircularProgressIndicator()
                    }
                    is BookingUiState.Idle -> {
                        Text(text = "Halo", fontSize = 30.sp, color = Color.Red)
                    }
                    is BookingUiState.Success -> {
                        val bookings = state.bookings ?: emptyList()
                        Log.d("data", "$bookings")

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(bookings) { booking ->
                                BookingList(
                                    idOrder = booking.IdOrder.toString(),
                                    statusBooking = booking.Status
                                )
                            }
                        }
                    }
                    is BookingUiState.Error -> {
                        Text(text = state.error)
                    }

                    else -> {}
                }
            } else {
                BookingListPast()
            }
        }
    }
}

@Composable
fun BookingTabSwitcher(selected: Int, selectedByIndex: (Int) -> Unit) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(CircleShape)
            .background(color = Color(0xFFF7F7F7))
    ) {
        val tabWidth = maxWidth / 2

        val offsetAnimate by animateDpAsState(
            targetValue = tabWidth * selected,
        )
        Box(
            modifier = Modifier
                .offset(x = offsetAnimate)
                .width(tabWidth)
                .height(48.dp)
                .padding(7.dp)
                .clip(CircleShape)
                .background(if (isSystemInDarkTheme()) Color.Black else Color.White)
        )

        Row(
            modifier = Modifier
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "UpComing",
                color = if (isSystemInDarkTheme() && selected == 0) Color.White else Color.Black,
                fontWeight = if (selected == 0) FontWeight.Bold else FontWeight.Normal,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .width(tabWidth)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        selectedByIndex(0)
                    }
            )
            Text(
                text = "Past",
                color = if (isSystemInDarkTheme() && selected == 1) Color.White else Color.Black,
                fontWeight = if (selected == 1) FontWeight.Bold else FontWeight.Normal,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .width(tabWidth)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        selectedByIndex(1)
                    }
            )
        }
    }
}

//DFDFDF
@Composable
fun BookingList(
    idOrder: String?,
    statusBooking: String?
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.5.dp,
                color = if (isSystemInDarkTheme()) Color(0xFF3A3B3F) else Color(0xFFDFDFDF),
                shape = RoundedCornerShape(20)
            )
    ) {
        Column(
            modifier = Modifier
                .padding(ScreenPadding)
        ) {
            Text(
                text = "Booking ID: ${idOrder}",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Booking Date: Dec 16, 2025",
                fontSize = 12.sp,
                color = Color(0xFFA1A1A1)
            )
            Spacer(Modifier.height(10.dp))
            Row() {
                Box(
                    modifier = Modifier
                        .width(84.dp)
                        .height(84.dp)
                        .background(color = Color(0xFF242528), shape = RoundedCornerShape(20))
                ) {
                    Image(
                        painter = painterResource(R.drawable.pppp),
                        contentDescription = null,
                        modifier = Modifier
                            .align(alignment = Alignment.Center)
                    )
                }
                Spacer(Modifier.width(5.dp))
                Column() {
                    Text(
                        text = "Ferrari Convertible",
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.booking),
                            contentDescription = null
                        )
                        Spacer(Modifier.width(3.dp))
                        Text(
                            text = "Dec 22, 2025- Dec 24, 2025",
                            color = Color(0xFFA1A1A1),
                            fontSize = 13.sp
                        )
                    }
                    Text(
                        buildAnnotatedString {
                            withStyle(
                                style = SpanStyle(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            ) {
                                append("$4000")
                            }

                            withStyle(
                                style = SpanStyle(
                                    fontSize = 12.sp
                                )
                            ) {
                                append("/day")
                            }
                        }
                    )


                }

            }
            Spacer(Modifier.height(5.dp))
          Row(
              modifier = Modifier
                  .fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
          ) {
              ButtonNofill { }
              ButtonFill(
                  onclick ={},
                  text = statusBooking
              )
          }
        }
    }
}

@Composable
fun BookingListPast() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.5.dp,
                color = if (isSystemInDarkTheme()) Color(0xFF3A3B3F) else Color(0xFFDFDFDF),
                shape = RoundedCornerShape(20)
            )
    ) {
        Column(
            modifier = Modifier
                .padding(ScreenPadding)
        ) {
            Text(
                text = "Booking ID: #918273EY68",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Booking Date: Dec 16, 2025",
                fontSize = 12.sp,
                color = Color(0xFFA1A1A1)
            )
            Spacer(Modifier.height(10.dp))
            Row() {
                Box(
                    modifier = Modifier
                        .width(84.dp)
                        .height(84.dp)
                        .background(color = Color(0xFF242528), shape = RoundedCornerShape(20))
                ) {
                    Image(
                        painter = painterResource(R.drawable.pppp),
                        contentDescription = null,
                        modifier = Modifier
                            .align(alignment = Alignment.Center)
                    )
                }
                Spacer(Modifier.width(5.dp))
                Column() {
                    Text(
                        text = "Ferrari Convertible",
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.booking),
                            contentDescription = null
                        )
                        Spacer(Modifier.width(3.dp))
                        Text(
                            text = "Dec 22, 2025- Dec 24, 2025",
                            color = Color(0xFFA1A1A1),
                            fontSize = 13.sp
                        )
                    }
                    Text(
                        buildAnnotatedString {
                            withStyle(
                                style = SpanStyle(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            ) {
                                append("$4000")
                            }

                            withStyle(
                                style = SpanStyle(
                                    fontSize = 12.sp
                                )
                            ) {
                                append("/day")
                            }
                        }
                    )


                }

            }
            Spacer(Modifier.height(5.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Blue
                        )
                    ) {
                        Text(
                            "Write A Review",
                            color = Color.White
                        )
                    }

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue
                    )
                ) {
                    Text(
                        "View Bookings",
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun ButtonNofill(onClick: () -> Unit) {
    OutlinedButton(
        onClick = { onClick() },
        border = BorderStroke(width = 1.5.dp, color = Color.Red)
    ) {
        Text(
            text = "Cancel",
            color = Color.Red
        )
    }
}

@Composable
fun ButtonFill(
    onclick: () -> Unit,
    text: String?
) {
    Button(
        onClick = {onclick()},
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue
        )
    ) {
        Text(
            "Status: ${text}",
            color = Color.White
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun formatTanggal(input: String): String {
    val inputFormater = DateTimeFormatter.ofPattern("yyy-mm-dd")
    val date = LocalDate.parse(input, inputFormater)

    val localId = Locale("id", "ID")
    val outputFormatter = DateTimeFormatter.ofPattern("MMM-dd, yyy", localId)

    return date.format(outputFormatter).lowercase(localId)
}