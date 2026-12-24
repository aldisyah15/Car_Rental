package com.example.vroom.screen.Payment

import android.view.Surface
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.vroom.R
import com.example.vroom.component.BtnPrimary
import com.example.vroom.screen.login.Logo
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingUiState
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import org.jetbrains.annotations.Async

@Composable
fun PaymentQris(
    viewModel: BookingViewModel = viewModel(),
    onNavigateSuccess: () -> Unit,
) {
    val resultPayment = viewModel.uiState as? BookingUiState.SuccessPayment
    val dataPay = resultPayment?.data

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.2f else 1.0f,
        animationSpec = spring(
            dampingRatio = 0.4f,
            stiffness = 400f
        )
    )
    Surface(
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold() { inner ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(inner)
                    .padding(horizontal = 10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Logo()
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = "Rental Car",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Blue
                    )
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 40.sp
                            )
                        )  {
                            append("Scan")
                        }

                        withStyle(
                            style = SpanStyle(
                                fontSize = 30.sp,
                            )
                        ) {
                            append(" to")
                        }

                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.Bold,
                                color = Color.Blue,
                                fontSize = 40.sp
                            )
                        ) {
                            append(" Pay")
                        }
                    }
                )

                Text(
                    text = "Scan kode QRIS untuk menyelesaikan pembayaran sewa",
                    fontSize = 15.sp
                )
                Spacer(Modifier.height(10.dp))
               Column(
                   modifier = Modifier
                       .fillMaxWidth(),
                   horizontalAlignment = Alignment.CenterHorizontally
               ) {
                   AsyncImage(
                       model = "${dataPay?.action?.get(0)?.url}",
                       contentDescription = "Qris",
                       modifier = Modifier.size(300.dp),
                       contentScale = ContentScale.Crop
                   )
                   Text(
                       text = "Total : Rp. ${dataPay?.grossAmount}",
                       fontSize = 20.sp,
                       fontWeight = FontWeight.Bold
                   )
               }
                Spacer(Modifier.height(20.dp))
                BtnPrimary(
                    text = "Konfirmasi Pembayaran",
                    onClick = {
                        println("konfirmasi pembayaran")
                        onNavigateSuccess()
                    },
                    modifier = Modifier
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale
                        ),
                    interaction = interactionSource
                )
            }

        }
        }
    }
