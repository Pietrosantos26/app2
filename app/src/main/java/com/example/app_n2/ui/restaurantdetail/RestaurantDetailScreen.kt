package com.example.app_n2.ui.restaurantdetail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.app_n2.R
import androidx.compose.runtime.LaunchedEffect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantDetailScreen(
    restaurantId: String,
    onReservationCreated: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: RestaurantDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(restaurantId) {
        viewModel.loadRestaurant(restaurantId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MESACERTA") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (uiState.restaurant != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                val restaurant = uiState.restaurant

                // Image
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(restaurant?.imageUrl ?: "")
                        .crossfade(true)
                        .build(),
                    contentDescription = restaurant?.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )

                // Content
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        text = restaurant?.name ?: ""
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = restaurant?.description ?: "",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = stringResource(R.string.schedule_table),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Date Picker
                    OutlinedTextField(
                        value = uiState.selectedDate,
                        onValueChange = viewModel::updateDate,
                        label = { Text(stringResource(R.string.date)) },
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = {
                                // TODO: Implementar DatePicker
                            }) {
                                Text("📅")
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Time Picker
                    OutlinedTextField(
                        value = uiState.selectedTime,
                        onValueChange = viewModel::updateTime,
                        label = { Text(stringResource(R.string.time)) },
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = {
                                // TODO: Implementar TimePicker
                            }) {
                                Text("🕐")
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Number of People
                    OutlinedTextField(
                        value = uiState.numberOfPeople.toString(),
                        onValueChange = { 
                            it.toIntOrNull()?.let { people ->
                                viewModel.updateNumberOfPeople(people)
                            }
                        },
                        label = { Text(stringResource(R.string.people)) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Error Message
                    if (uiState.reservationError != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = uiState.reservationError!!,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Confirm Button
                    Button(
                        onClick = {
                            if (viewModel.validateReservation()) {
                                if (restaurant != null) {
                                    viewModel.createReservation(
                                        restaurantId = restaurant.id,
                                        restaurantName = restaurant.name,
                                        onSuccess = onReservationCreated
                                    )
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.confirm_reservation))
                    }
                }
            }
        }
    }
}

