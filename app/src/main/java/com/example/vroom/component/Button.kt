package com.example.vroom.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vroom.ui.theme.FontJakartaPlus

@Composable
fun BtnSecondary(text: String, icon: Int, description: String, modifier: Modifier, onClick: () -> Unit) {
    Button(onClick = onClick,
        colors = ButtonDefaults.buttonColors(
        containerColor = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(0xFFF7F7F7),
    ),
        border = BorderStroke(color = Color.Blue, width = 1.dp),
        modifier = modifier
            .height(56.dp)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = description,
            tint = Color.Unspecified,
            modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            fontFamily = FontJakartaPlus,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun BtnPrimary(text: String, onClick: () -> Unit, color: Color = Color.Blue, modifier: Modifier = Modifier, interaction: MutableInteractionSource = remember { MutableInteractionSource() }) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
        ),
        interactionSource = interaction,
        modifier = modifier
            .fillMaxWidth().height(56.dp)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontFamily = FontJakartaPlus,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )
    }
}