package com.example.app_n2

import com.example.app_n2.data.local.dao.ReservationDao
import com.example.app_n2.data.repository.ReservationRepository
import com.example.app_n2.data.remote.MesacertaApiService
import com.example.app_n2.util.ConnectivityManager
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class ReservationRepositoryTest {

    private lateinit var reservationDao: ReservationDao
    private lateinit var apiService: MesacertaApiService
    private lateinit var connectivityManager: ConnectivityManager
    private lateinit var repository: ReservationRepository

    @Before
    fun setup() {
        reservationDao = mock()
        apiService = mock()
        connectivityManager = mock()
        repository = ReservationRepository(reservationDao, apiService, connectivityManager)
    }

    @Test
    fun `test create reservation offline`() = runTest {
        whenever(connectivityManager.isConnected()).thenReturn(false)
        
        repository.createReservation(
            restaurantId = "1",
            restaurantName = "Test Restaurant",
            date = "2025-12-01",
            time = "20:00",
            numberOfPeople = 4
        )
        
        // Deve salvar localmente
        verify(reservationDao).insertReservation(org.mockito.kotlin.any())
    }

    @Test
    fun `test get all reservations`() = runTest {
        whenever(reservationDao.getAllReservations()).thenReturn(flowOf(emptyList()))
        
        repository.getAllReservations().collect {
            assert(it.isEmpty())
        }
    }
}

