package com.example.app_n2.ui.editreservation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.app_n2.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditReservationScreen(
    reservationId: String,
    onReservationUpdated: () -> Unit,
    onBackClick: () -> Unit,
    viewModel: EditReservationViewModel = hiltViewModel()
) {
    val uiState: EditReservationUiState by viewModel.uiState.collectAsState()

    LaunchedEffect(reservationId) {
        viewModel.loadReservation(reservationId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        uiState.reservation?.let { 
                            "Editar Reserva em ${it.restaurantName}"
                        } ?: stringResource(R.string.edit_reservation)
                    )
                },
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
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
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
                // Error Message
                val error = uiState.validationError // 1. Criamos uma cópia segura aqui
                if (error != null) {                // 2. Checamos a cópia
                    Spacer(modifier = Modifier.height(height = 8.dp))
                    Text(
                        text = error,               // 3. Usamos a cópia (que o Kotlin confia)
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Confirm Button
                Button(
                    onClick = {
                        viewModel.validateAndSave(onReservationUpdated)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !uiState.isSaving
                ) {
                    if (uiState.isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text(stringResource(R.string.confirm_edit))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Cancel Button
                OutlinedButton(
                    onClick = onBackClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        }
    }
}

