package com.example.app_n2.ui.restaurantdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_n2.data.repository.RestaurantRepository
import com.example.app_n2.data.repository.ReservationRepository
import com.example.app_n2.domain.model.Restaurant
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

data class RestaurantDetailUiState(
    val restaurant: Restaurant? = null,
    val selectedDate: String = "",
    val selectedTime: String = "",
    val numberOfPeople: Int = 2,
    val isLoading: Boolean = false,
    val error: String? = null,
    val reservationError: String? = null
)

@HiltViewModel
class RestaurantDetailViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    private val reservationRepository: ReservationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RestaurantDetailUiState())
    val uiState: StateFlow<RestaurantDetailUiState> = _uiState.asStateFlow()

    init {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_MONTH, 1)
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        calendar.set(Calendar.HOUR_OF_DAY, 20)
        calendar.set(Calendar.MINUTE, 30)
        
        _uiState.value = _uiState.value.copy(
            selectedDate = dateFormat.format(calendar.time),
            selectedTime = timeFormat.format(calendar.time)
        )
    }

    fun loadRestaurant(restaurantId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val restaurant = restaurantRepository.getRestaurantById(restaurantId)
                _uiState.value = _uiState.value.copy(
                    restaurant = restaurant,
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
        _uiState.value = _uiState.value.copy(selectedDate = date, reservationError = null)
    }

    fun updateTime(time: String) {
        _uiState.value = _uiState.value.copy(selectedTime = time, reservationError = null)
    }

    fun updateNumberOfPeople(people: Int) {
        _uiState.value = _uiState.value.copy(numberOfPeople = people, reservationError = null)
    }

    fun validateReservation(): Boolean {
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
                        reservationError = "A reserva deve ser para data e hora futura."
                    )
                    return false
                }
            }
        } catch (e: Exception) {
            _uiState.value = state.copy(reservationError = "Data ou hora inválida.")
            return false
        }
        
        return true
    }

    fun createReservation(
        restaurantId: String,
        restaurantName: String,
        onSuccess: () -> Unit
    ) {
        val state = _uiState.value
        if (!validateReservation()) {
            return
        }

        viewModelScope.launch {
            try {
                reservationRepository.createReservation(
                    restaurantId = restaurantId,
                    restaurantName = restaurantName,
                    date = state.selectedDate,
                    time = state.selectedTime,
                    numberOfPeople = state.numberOfPeople
                )
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = state.copy(
                    reservationError = e.message ?: "Erro ao criar reserva"
                )
            }
        }
    }
}

