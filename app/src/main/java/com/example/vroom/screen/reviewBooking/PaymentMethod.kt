package com.example.vroom.screen.reviewBooking

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vroom.R
import com.example.vroom.component.BtnPrimary
import com.example.vroom.component.BtnSecondary


@Composable
fun PaymentMethod(
    selectedPayment: String,
    onPaymentSelected: (String) -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()) {
            Text(
                text = "Payment Method",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            PaymentItem(
                title = "Credit/Debit Card",
                isSelected = selectedPayment == "Credit/Debit Card",
                iconPay = R.drawable.mastercard,
                onSelect = {onPaymentSelected("Credit/Debit Card")}
            )

            PaymentItem(
                title = "Gopay",
                isSelected = selectedPayment == "Gopay",
                iconPay = R.drawable.payyy,
                onSelect = {onPaymentSelected("Gopay")}
            )

         Row(
             modifier = Modifier
                 .fillMaxWidth(),
             horizontalArrangement = Arrangement.Center
         ) {
             BtnSecondary(
                 text = "Add New Payment Method",
                 icon = R.drawable.pluss,
                 description = "",
                 modifier = Modifier
                     .height(40.dp),
                 onClick = {7}
             )
         }
        }
    }
}

@Composable
fun PaymentItem(
    title: String,
    isSelected: Boolean,
    iconPay: Int,
    onSelect: () -> Unit
) {

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.2f else 1.0f,
        animationSpec = spring(
            dampingRatio = 0.4f,
            stiffness = 400f
        )
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                onSelect()
            },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painterResource(iconPay),
                contentDescription = null,
                modifier = Modifier
                    .size(70.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        RadioButton(
            selected = isSelected,
            onClick = null,
            colors = RadioButtonColors(
                unselectedColor = Color.Blue,
                selectedColor = Color.Blue,
                disabledSelectedColor = Color.Yellow,
                disabledUnselectedColor = Color.Red
            ),
        )
    }
}
