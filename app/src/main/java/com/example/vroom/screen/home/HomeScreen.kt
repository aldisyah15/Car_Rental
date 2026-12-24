package com.example.vroom.screen.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.vroom.R
import com.example.vroom.component.BtnPrimary
import com.example.vroom.data.dto.Car
import com.example.vroom.data.dto.User
import com.example.vroom.screen.reviewBooking.viewModelBooking.BookingViewModel
import com.example.vroom.screen.favorite.FavoriteUiState
import com.example.vroom.screen.favorite.FavoriteViewModel
import com.example.vroom.ui.theme.FontJakartaPlus
import com.example.vroom.ui.theme.ScreenPadding

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    viewModelFav: FavoriteViewModel = viewModel(),
    bookingViewModel: BookingViewModel = viewModel(),
    navHostController: NavController,
    navController: NavController
) {
    val state = viewModel.uiState
    val FavoriteList = (viewModelFav.uiState as? FavoriteUiState.Success)?.data ?: emptyList()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(ScreenPadding)
        ) {
            when (state) {
                is HomeUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is HomeUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.error,
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                is HomeUiState.Success -> {
                    val cars = state.cars
                    val user = state.users
                    HeaderDetail(logo = cars, user = user)

                    Spacer(modifier = Modifier.height(16.dp))

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = cars,
                            key = { car -> car.Id }
                        ) { car ->
                            CarDetail(
                                carText = car.Name,
                                price = car.RentalPrice.toString(),
                                engine = car.Horsepower,
                                gear = car.Gear,
                                seat = car.Seat,
                                isVaforite = if (FavoriteList.any { fav -> fav.idCar == car.Id }) true else false,
                                onFavoriteClick = {
                                    viewModelFav.ToggleFavorite(user?.Username ?: "", car.Id)
                                },
                                car_id = car.Id,
                                onNavigateToDetail = navHostController,
                                bookingViewModel = bookingViewModel,
                                navController = navController
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun BottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.Absolute.SpaceAround
        ) {
            ButtomNavItem(
                image = R.drawable.home,
                text = "Home",
                onClick = { onNavigate("Home") },
                isActive = currentRoute == "Home"
            )
            ButtomNavItem(
                image = R.drawable.favorite,
                text = "Favorite",
                onClick = { onNavigate("Favorite") },
                isActive = currentRoute == "Favorite"
            )
            ButtomNavItem(
                image = R.drawable.booking,
                text = "Bookings",
                onClick = { onNavigate("Bookings") },
                isActive = currentRoute == "Bookings"
            )
            ButtomNavItem(
                image = R.drawable.profile,
                text = "Profile",
                onClick = { onNavigate("Profile") },
                isActive = currentRoute == "Profile"
            )
        }
    }
}

@Composable
fun ButtomNavItem(
    image: Int,
    text: String,
    onClick: () -> Unit,
    isActive: Boolean = false
) {
    Box(
        modifier = Modifier
            .clip(shape = RoundedCornerShape(50))
            .background(color = if (isActive) Color.Blue else Color.Transparent)
            .padding(10.dp)
            .clickable(
                onClick = onClick
            )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 0.dp, vertical = 0.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painterResource(image),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = if (isActive) Color.White else Color.Gray
            )
            Spacer(Modifier.width(5.dp))
            if (isActive) {
                Text(
                    text = text,
                    fontSize = 15.sp,
                    color = Color.White,
                )
            }
        }
    }
}

@Composable
fun HeaderDetail(logo: List<Car>, user: User?) {
    Surface(
        color = if (isSystemInDarkTheme()) Color.Black else Color.White,
        contentColor = if (isSystemInDarkTheme()) Color.White else Color.Black
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .background(
                            color = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                                0xFFF7F7F7
                            ), shape = RoundedCornerShape(50)
                        )
                        .size(40.dp),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.notification),
                        contentDescription = null,
                        tint = if (isSystemInDarkTheme()) Color.White else Color.Black,
                        modifier = Modifier.align(alignment = Alignment.Center)
                    )
                }
                Spacer(Modifier.width(15.dp))
                AsyncImage(
                    model = user?.Photo,
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(shape = CircleShape)
                )
            }
            Spacer(Modifier.height(5.dp))
            Search()
            Spacer(Modifier.height(5.dp))
            Row() {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(
                        items = logo,
                        key = { logo -> logo.Id }
                    ) { logo ->
                        LogoCar(logo.Logo, text = logo.Brand)
                    }
                }
            }

        }
    }
}

@Composable
fun LogoCar(logo: String, text: String) {
    Column(
        modifier = Modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(
                    color = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(
                        0xFFF7F7F7
                    )
                )
                .padding(20.dp)
        ) {
            AsyncImage(
                model = logo,
                contentDescription = null,
                modifier = Modifier
                    .size(46.dp)
            )
        }
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            overflow = TextOverflow.Clip
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Search() {
    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }

    SearchBar(
        modifier = Modifier
            .padding(0.dp),
        windowInsets = WindowInsets(0, 0, 0, 0),
        inputField = {
            SearchBarDefaults.InputField(
                query = query,
                onQueryChange = { query = it },
                onSearch = { active = false },
                expanded = false,
                onExpandedChange = { active = it },
                enabled = true,
                placeholder = {
                    Text(
                        text = "Search",
                        color = if (isSystemInDarkTheme()) Color.White else Color.Black
                    )
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.search),
                        contentDescription = "Search Icon",
                        modifier = Modifier,
                        tint = if (isSystemInDarkTheme()) Color.White else Color.Black
                    )
                },
                trailingIcon = null,
                interactionSource = null,
                colors = SearchBarDefaults.inputFieldColors(
                    focusedTextColor = if (isSystemInDarkTheme()) Color.White else Color.Black,
                    unfocusedContainerColor = if (isSystemInDarkTheme()) Color.Black else Color.White,
                    focusedContainerColor = if (isSystemInDarkTheme()) Color.Black else Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(16.dp))
                    .padding(top = 0.dp),
            )
        },
        expanded = active,
        onExpandedChange = { active = it },
        colors = SearchBarDefaults.colors(
            containerColor = Color.Transparent
        ),
        tonalElevation = 0.dp
    ) {

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarDetail(
    carText: String,
    price: String,
    engine: String,
    gear: String,
    seat: String,
    car_id: Int,
    isVaforite: Boolean = false,
    onFavoriteClick: () -> Unit,
    onNavigateToDetail: NavController,
    navController: NavController,
    bookingViewModel: BookingViewModel = viewModel()
) {
    var isLoading by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    var showButtonSheet by remember { mutableStateOf(false) }
    var sheetState = rememberModalBottomSheetState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.1f else 1.0f,
        animationSpec = tween(durationMillis = 150),
        label = "buttonScale"
    )

    Surface(
        color = if (isSystemInDarkTheme()) Color(0xFF242528) else Color(0xFFF7F7F7),
        shape = RoundedCornerShape(16.dp),
        contentColor = if (isSystemInDarkTheme()) Color.White else Color.Black,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = carText,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier
                        .background(
                            color = if (isSystemInDarkTheme()) Color.Black else Color.White,
                            shape = RoundedCornerShape(50)
                        )
                        .padding(4.dp)
                ) {
                    Icon(
                        painter = painterResource(if (isVaforite) R.drawable.heart_red else R.drawable.heart),
                        contentDescription = null,
                        tint = if (isVaforite) Color.Unspecified else (if (isSystemInDarkTheme()) Color.White else Color.Black),
                        modifier = Modifier
                            .clickable(
                                onClick = {
                                    onFavoriteClick()
                                },
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            )
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            Price("\$${price}")
            Spacer(Modifier.height(15.dp))

            Image(
                painter = painterResource(R.drawable.car_1),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(5.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Fiture(
                    image = R.drawable.engine,
                    text = engine
                )
                Fiture(
                    image = R.drawable.gear,
                    text = gear
                )
                Fiture(
                    image = R.drawable.seat,
                    text = seat
                )
            }
            Spacer(Modifier.height(15.dp))
            BtnPrimary(
                text = "Booking Now",
                modifier = Modifier.scale(scale),
                onClick = {
                    bookingViewModel.resetBookingState()
                    showButtonSheet = true
                },
                interaction = interactionSource
            )
        }
        if (showButtonSheet) {
            ModalBottomSheet(
                onDismissRequest = { showButtonSheet = false },
                sheetState = sheetState,
                containerColor = MaterialTheme.colorScheme.background,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(bottom = 16.dp)
            ) {
                SelectDate(
                    car_id = car_id,
                    navController = onNavigateToDetail,
                    viewModelBooking = bookingViewModel
                )
            }
        }
    }
}

@Composable
fun Price(text: String) {
    Text(
        buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                )
            ) {
                append(text)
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

@Composable
fun Fiture(image: Int, text: String) {
    Row(
        modifier = Modifier
            .background(color = Color.White, shape = RoundedCornerShape(50))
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
