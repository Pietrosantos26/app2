package com.example.app_n2.ui.editreservation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_n2.data.repository.ReservationRepository
import com.example.app_n2.domain.model.Reservation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

data class EditReservationUiState(
    val reservation: Reservation? = null,
    val selectedDate: String = "",
    val selectedTime: String = "",
    val numberOfPeople: Int = 2,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val validationError: String? = null
)

@HiltViewModel
class EditReservationViewModel @Inject constructor(
    private val reservationRepository: ReservationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditReservationUiState())
    val uiState: StateFlow<EditReservationUiState> = _uiState.asStateFlow()

    fun loadReservation(reservationId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val reservation = reservationRepository.getReservationById(reservationId)
                _uiState.value = _uiState.value.copy(
                    reservation = reservation,
                    selectedDate = reservation?.date ?: "",
                    selectedTime = reservation?.time ?: "",
                    numberOfPeople = reservation?.numberOfPeople ?: 2,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun updateDate(date: String) {
        _uiState.value = _uiState.value.copy(selectedDate = date, validationError = null)
    }

    fun updateTime(time: String) {
        _uiState.value = _uiState.value.copy(selectedTime = time, validationError = null)
    }

    fun updateNumberOfPeople(people: Int) {
        _uiState.value = _uiState.value.copy(numberOfPeople = people, validationError = null)
    }

    fun validateAndSave(onSuccess: () -> Unit) {
        if (!validateReservation()) {
            return
        }

        val state = _uiState.value
        val reservation = state.reservation ?: return

        viewModelScope.launch {
            _uiState.value = state.copy(isSaving = true, error = null)
            
            try {
                reservationRepository.updateReservation(
                    id = reservation.id,
                    date = state.selectedDate,
                    time = state.selectedTime,
                    numberOfPeople = state.numberOfPeople
                )
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = state.copy(
                    isSaving = false,
                    error = e.message
                )
            }
        }
    }

    private fun validateReservation(): Boolean {
        val state = _uiState.value
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        
        try {
            val selectedDate = dateFormat.parse(state.selectedDate)
            val selectedTime = timeFormat.parse(state.selectedTime)
            
            if (selectedDate != null && selectedTime != null) {
                val reservationDateTime = Calendar.getInstance().apply {
                    time = selectedDate
                    val hours = selectedTime.hours
                    val minutes = selectedTime.minutes
                    set(Calendar.HOUR_OF_DAY, hours)
                    set(Calendar.MINUTE, minutes)
                }
                
                if (reservationDateTime.before(calendar)) {
                    _uiState.value = state.copy(
                        validationError = "A reserva deve ser para data e hora futura."
                    )
                    return false
                }
            }
        } catch (e: Exception) {
            _uiState.value = state.copy(validationError = "Data ou hora inválida.")
            return false
        }
        
        return true
    }
}

