package com.example.app_n2.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_n2.data.repository.RestaurantRepository
import com.example.app_n2.domain.model.Restaurant
import com.example.app_n2.util.ConnectivityManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val restaurants: List<Restaurant> = emptyList(),
    val filteredRestaurants: List<Restaurant> = emptyList(),
    val searchQuery: String = "",
    val selectedCuisine: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isConnected: Boolean = true,
    val networkType: String = ""
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    private val connectivityManager: ConnectivityManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadRestaurants()
        observeConnectivity()
    }

    private fun loadRestaurants() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                // Garante que os restaurantes iniciais estejam no banco
                restaurantRepository.ensureInitialRestaurants()
                
                // Tenta sincronizar com o servidor (se houver conexão)
                try {
                    restaurantRepository.syncRestaurants()
                } catch (e: Exception) {
                    // Se falhar a sync, continua com dados locais
                }
                
                restaurantRepository.getAllRestaurants().collect { restaurants ->
                    val filtered = filterRestaurants(restaurants, _uiState.value.searchQuery, _uiState.value.selectedCuisine)
                    _uiState.value = _uiState.value.copy(
                        restaurants = restaurants,
                        filteredRestaurants = filtered,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                // Se falhar, ainda mostra dados locais
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun searchRestaurants(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        filterRestaurants()
    }

    fun filterByCuisine(cuisine: String?) {
        _uiState.value = _uiState.value.copy(selectedCuisine = cuisine)
        filterRestaurants()
    }

    private fun filterRestaurants() {
        val restaurants = _uiState.value.restaurants
        val query = _uiState.value.searchQuery
        val cuisine = _uiState.value.selectedCuisine
        val filtered = filterRestaurants(restaurants, query, cuisine)
        _uiState.value = _uiState.value.copy(filteredRestaurants = filtered)
    }

    private fun filterRestaurants(
        restaurants: List<Restaurant>,
        query: String,
        cuisine: String?
    ): List<Restaurant> {
        return restaurants.filter { restaurant ->
            val matchesQuery = query.isEmpty() || 
                restaurant.name.contains(query, ignoreCase = true) ||
                restaurant.cuisineType.contains(query, ignoreCase = true)
            
            val matchesCuisine = cuisine == null || restaurant.cuisineType == cuisine
            
            matchesQuery && matchesCuisine
        }
    }

    private fun observeConnectivity() {
        viewModelScope.launch {
            connectivityManager.observeConnectivity().collect { state ->
                _uiState.value = _uiState.value.copy(
                    isConnected = state.isConnected,
                    networkType = state.networkType.name
                )
            }
        }
    }

    fun refresh() {
        loadRestaurants()
    }
}

