package com.example.vroom.screen.profile

import android.widget.Space
import androidx.compose.animation.Animatable
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vroom.R
import com.example.vroom.ui.theme.ScreenPadding
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(
    isDark: Boolean,
    onToggleChange: (Boolean) -> Unit,
    viewModel: ProfileViewModel = viewModel()
) {
    val scrollState = rememberScrollState()
    var expanded by remember { mutableStateOf<String?>(null) }
    val uiState = viewModel.uiState

    LaunchedEffect(Unit) {
        viewModel.GetUserProfile()
    }
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(ScreenPadding)
            .verticalScroll(scrollState),
        color = MaterialTheme.colorScheme.background
    ) {
        Column() {
            Text(
                text = "My Profile",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
           when(uiState) {
               is ProfileUiState.Loading -> {
                   CircularProgressIndicator()
               }
               is ProfileUiState.Error -> {
                   Text(
                       text = "Terjadi Error"
                   )
               }
               is ProfileUiState.Success -> {
                   val user = uiState.data
                   InfoProfile(
                       name = user.Name,
                       gmail = user.Email
                   )
               }

               else -> {}
           }
            Spacer(Modifier.height(10.dp))
            HorizontalDivider()
            Spacer(Modifier.height(20.dp))
          Column(
              verticalArrangement = Arrangement.spacedBy(15.dp)
          ) {
              ProfileItem(
                  iconBooking = R.drawable.booking,
                  title = "My Bookings",
                  colorIconBooking = if (isSystemInDarkTheme()) Color.White else Color.Black,
                  bgColor = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                      0xFFF7F7F7
                  ),
                  isExpanded = expanded == "My Bookings",
                  onItemsClick = {
                      expanded = if (expanded == "My Bookings") null else "My Bookings"
                  }
              )
              ProfileItem(
                  iconBooking = R.drawable.card,
                  title = "My Cards",
                  colorIconBooking = if (isSystemInDarkTheme()) Color.White else Color.Black,
                  bgColor = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                      0xFFF7F7F7
                  ),
                  isExpanded = expanded == "My Cards",
                  onItemsClick = {
                      expanded = if (expanded == "My Cards") null else "My Cards"
                  }
              )
             ProfileItemDarkLightMode(
                 title = "Dark Mode",
                 iconBooking = R.drawable.card,
                 colorIconBooking = if (isSystemInDarkTheme()) Color.White else Color.Black,
                 isDark = isDark,
                 onToggleChange = onToggleChange,
             )
              ProfileItem(
                  iconBooking = R.drawable.privacy,
                  title = "Privacy Policy",
                  colorIconBooking = if (isSystemInDarkTheme()) Color.White else Color.Black,
                  bgColor = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                      0xFFF7F7F7
                  ),
                  isExpanded = expanded == "Privacy Policy",
                  onItemsClick = {
                      expanded = if (expanded == "Privacy Policy") null else "Privacy Policy"
                  }
              )
              ProfileItem(
                  iconBooking = R.drawable.terms_condition,
                  title = "Terms & Conditions",
                  colorIconBooking = if (isSystemInDarkTheme()) Color.White else Color.Black,
                  bgColor = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                      0xFFF7F7F7
                  ),
                  isExpanded = expanded == "Terms & Conditions",
                  onItemsClick = {
                      expanded = if (expanded == "Terms & Conditions") null else "Terms & Conditions"
                  }
              )
              ProfileItem(
                  iconBooking = R.drawable.logout,
                  title = "Logout",
                  colorIconBooking = Color.Red,
                  bgColor = Color(0xFFFCA5A5)
              )
          }
        }
    }
}

@Composable
fun InfoProfile(
    name: String,
    gmail: String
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
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .height(70.dp)
                .width(70.dp)
                .background(
                    color = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                        0xFFF7F7F7
                    ), shape = RoundedCornerShape(50)
                )
        )
        Column() {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = gmail,
                fontSize = 16.sp,
                color = Color(0xFF7B7B7B)
            )
        }
        Image(
            painter = painterResource(R.drawable.edit),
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

                }
        )
    }
}

@Composable
fun ProfileItem(
    iconBooking: Int,
    title: String,
    colorIconBooking: Color,
    bgColor: Color,
    isExpanded: Boolean = false,
    onItemsClick: () -> Unit = {}
) {
    var isPressed by remember { mutableStateOf(false) }
    val interaction = remember { MutableInteractionSource() }
    val isPressedScale by interaction.collectIsPressedAsState()
    val scope = rememberCoroutineScope()
    val scale = remember { Animatable(1.0f) }


    val rotation by animateFloatAsState(
        targetValue = if (isExpanded) 90f else 0f,
        animationSpec = tween(durationMillis = 100)
    )

   Row(
       modifier = Modifier
           .fillMaxWidth()
           .graphicsLayer(
               scaleX = scale.value,
               scaleY = scale.value
           )
           .clickable(
               interactionSource = remember { MutableInteractionSource() },
           ){
               onItemsClick()
               scope.launch {
                   scale.animateTo(1.15f, animationSpec = tween(80))
                   scale.animateTo(1.0f, animationSpec = spring(dampingRatio = 0.4f, stiffness = 400f))
               }
           },
       verticalAlignment = Alignment.CenterVertically,
       horizontalArrangement = Arrangement.SpaceBetween
   ) {
       Row(
           verticalAlignment = Alignment.CenterVertically
       ) {
           Box(
               modifier = Modifier
                   .width(50.dp)
                   .height(50.dp)
                   .background(
                       color = bgColor, shape = RoundedCornerShape(50)
                   ),
               contentAlignment = Alignment.Center
           ) {
               Image(
                   painter = painterResource(iconBooking),
                   contentDescription = null,
                   colorFilter = ColorFilter.tint(
                       color = colorIconBooking
                   )
               )
           }
           Spacer(Modifier.width(10.dp))
           Text(
               text = title,
               fontSize = 18.sp
           )
       }
       Image(
           painter = painterResource(R.drawable.right_arrow),
           contentDescription = null,
           modifier = Modifier.size(15.dp).rotate(rotation).clickable{onItemsClick()},
           colorFilter = ColorFilter.tint(
               color = MaterialTheme.colorScheme.onSurface
           ))
   }
}

@Composable
fun ProfileItemDarkLightMode(
    iconBooking: Int,
    title: String,
    colorIconBooking: Color,
    isDark: Boolean,
    onToggleChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(
                        color = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                            0xFFF7F7F7
                        ), shape = RoundedCornerShape(50)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(iconBooking),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(
                        color = colorIconBooking
                    )
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = title,
                fontSize = 18.sp
            )
        }
    ToggleDarkLightMode(
        isDark = isDark,
        onToggleChange = onToggleChange
    )
    }
}


@Composable
fun ToggleDarkLightMode(
    isDark: Boolean,
    onToggleChange: (Boolean) -> Unit
) {
    val AnimateOffset by animateDpAsState(
        targetValue = if (isDark) 20.dp else 4.dp,
        animationSpec = tween(
            durationMillis = 100
        )
    )

    val AnimateColor by animateColorAsState(
        targetValue = if (isDark) Color.Green else Color(0xFFEDEDED),
        )
    Box(
        modifier = Modifier
            .width(50.dp)
            .height(32.dp)
            .background(color = AnimateColor, shape = RoundedCornerShape(50))
            .clickable{
                onToggleChange(!isDark)
            },
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .offset(x = AnimateOffset)
                .background(color = Color.White, shape = RoundedCornerShape(50))
        )
    }
}