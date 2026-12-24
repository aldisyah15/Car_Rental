package com.example.vroom.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vroom.ui.theme.FontJakartaPlus
import kotlinx.coroutines.launch

@Composable
fun VRoomTextField(text: String, placeHolder: String, value: String, onChangeValue: (String) -> Unit, isError: Boolean, errorText : String) {

    Column() {
        Text(
            text = text,
            fontFamily = FontJakartaPlus,
            color = Color(0xFFA1A1A1),
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = value,
            onValueChange = onChangeValue,
            textStyle = TextStyle(
                fontFamily = FontJakartaPlus,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal
            ),
            maxLines = 1,
            placeholder = {
                Text(
                    text = placeHolder,
                    color = Color(0xFFA1A1A1),
                    fontFamily = FontJakartaPlus,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp
                )
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFA1A1A1),
                unfocusedBorderColor =  Color(0xFFA1A1A1)
            ),
            isError = isError,
        )
        if (isError) {
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

@Composable
fun VRoomTextFieldPassword() {
    Column() {

    }
}