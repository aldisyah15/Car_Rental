package com.example.vroom.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.vroom.R
import com.example.vroom.component.BtnPrimary
import com.example.vroom.component.BtnSecondary
import com.example.vroom.component.VRoomTextField
import com.example.vroom.ui.theme.FontJakartaPlus
import com.example.vroom.ui.theme.ScreenPadding


@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel(),
    onLoginSuccess: () -> Unit
) {
    LaunchedEffect(viewModel.uiState) {
        if (viewModel.uiState is LoginUiState.Success) {
            println("DEBUG: Login Berhasil, berpindah ke Home...")
            onLoginSuccess()
        }
    }
    val isLoginError = (viewModel.uiState as? LoginUiState.ErrorInput)?.errorMessage
    val context = LocalContext.current
    val webClient = "144180700509-46df4lh1dbi0debvb6lpg6hgcjv386vb.apps.googleusercontent.com"

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { inner ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner),
        ) {
            val scrollState = rememberScrollState()
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(ScreenPadding)
                    .imePadding()
                    .verticalScroll(scrollState)
            ) {
                Logo()
                Spacer(Modifier.height(24.dp))
                Text(
                    text = "Let’s Get You Login!",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Enter your information below",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF7B7B7B),
                    fontWeight = FontWeight.Light
                )
                Spacer(Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BtnSecondary(
                        text = "Google",
                        icon = R.drawable.social_icon_google,
                        description = "Logo Google",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            viewModel.LoginWithGoogle(
                                context = context,
                                webClientId = webClient,
                            )
                        }
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    BtnSecondary(
                        text = "Apple",
                        icon = R.drawable.icon_logo_apple,
                        description = "Logo Apple",
                        modifier = Modifier.weight(1f),
                        onClick = {}
                    )
                }
                Spacer(Modifier.height(24.dp))
                Divider(text = "Or Login With")
                Spacer(Modifier.height(24.dp))

                VRoomTextField(
                    text = "Username",
                    placeHolder = "Enter your email",
                    value = viewModel.usernameInput,
                    onChangeValue = { viewModel.OnEmailChanged(it) },
                    isError = isLoginError != null,
                    errorText = isLoginError.toString()
                )
                Spacer(Modifier.height(10.dp))
                VRoomTextField(
                    text = "Password",
                    placeHolder = "Enter your password",
                    value = viewModel.passwordInput,
                    onChangeValue = { viewModel.OnPasswordChanged(it) },
                    isError = isLoginError != null,
                    errorText = isLoginError.toString()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    RememberMe(
                        checked = false,
                        onCheckedChange = {}
                    )
                    Text(
                        text = "Forgot Password?",
                        color = Color(0xFF1C42FF),
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontJakartaPlus,
                        fontSize = 14.sp
                    )
                }
                Spacer(Modifier.height(10.dp))
                when (val state = viewModel.uiState) {
                    is LoginUiState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    else -> {
                        BtnPrimary(
                            text = "Login",
                            onClick = { viewModel.Login() },
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                FooterLogin(onRegisterClick = {})
            }
        }
    }
}

@Composable
fun FooterLogin(onRegisterClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Don’t have an account?",
            fontWeight = FontWeight.Normal,
            fontFamily = FontJakartaPlus,
            fontSize = 14.sp,
            color = Color(0xFF7B7B7B)
        )
        Spacer(Modifier.width(2.dp))
        Text(
            text = "Register Now",
            color = Color(0xFF1C42FF),
            fontWeight = FontWeight.Bold,
            fontFamily = FontJakartaPlus,
            fontSize = 14.sp,
            modifier = Modifier.clickable { onRegisterClick() }
        )
    }
}

@Composable
fun RememberMe(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkmarkColor = Color.White,
                checkedColor = Color.Blue,
                uncheckedColor = Color.Gray
            )
        )

        Text(
            text = "Remember me",
            fontSize = 16.sp,
            fontFamily = FontJakartaPlus,
            fontWeight = FontWeight.Normal,
        )
    }
}

@Composable
fun Divider(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f)
        )
        Text(
            text,
            color = if (isSystemInDarkTheme()) Color.White else Color(0xFF060812),
            modifier = Modifier.padding(horizontal = 10.dp),
            style = MaterialTheme.typography.bodySmall
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun Logo() {
    Image(
        painter = painterResource(R.drawable.logo),
        contentDescription = "Logo",
        modifier = Modifier.size(64.dp)
    )
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun LoginPreview() {
    LoginScreen(onLoginSuccess = {})
}