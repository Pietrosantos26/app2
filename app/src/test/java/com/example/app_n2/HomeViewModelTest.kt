package com.example.app_n2

import com.example.app_n2.data.repository.RestaurantRepository
import com.example.app_n2.domain.model.Restaurant
import com.example.app_n2.ui.home.HomeViewModel
import com.example.app_n2.util.ConnectivityManager
import com.example.app_n2.util.ConnectivityState
import com.example.app_n2.util.NetworkType
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class HomeViewModelTest {

    private lateinit var restaurantRepository: RestaurantRepository
    private lateinit var connectivityManager: ConnectivityManager
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        restaurantRepository = mock()
        connectivityManager = mock()
        viewModel = HomeViewModel(restaurantRepository, connectivityManager)
    }

    @Test
    fun `test initial state`() = runTest {
        whenever(restaurantRepository.getAllRestaurants()).thenReturn(flowOf(emptyList()))
        whenever(connectivityManager.observeConnectivity()).thenReturn(
            flowOf(ConnectivityState(true, NetworkType.WIFI))
        )
        
        // ViewModel deve inicializar corretamente
        assert(viewModel.uiState.value.restaurants.isEmpty())
    }

    @Test
    fun `test search restaurants`() = runTest {
        val restaurants = listOf(
            Restaurant("1", "Restaurante A", "Italiana", 4.5, null, null, null, null),
            Restaurant("2", "Restaurante B", "Churrascaria", 4.8, null, null, null, null)
        )
        
        whenever(restaurantRepository.getAllRestaurants()).thenReturn(flowOf(restaurants))
        whenever(connectivityManager.observeConnectivity()).thenReturn(
            flowOf(ConnectivityState(true, NetworkType.WIFI))
        )
        
        viewModel.searchRestaurants("Italiana")
        
        // Deve filtrar apenas restaurantes italianos
        val filtered = viewModel.uiState.value.filteredRestaurants
        assert(filtered.size == 1)
        assert(filtered[0].cuisineType == "Italiana")
    }
}

