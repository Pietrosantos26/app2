package com.example.app_n2.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.app_n2.data.repository.ReservationRepository
import com.example.app_n2.data.repository.RestaurantRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val restaurantRepository: RestaurantRepository,
    private val reservationRepository: ReservationRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        return@withContext try {
            // Sincronizar restaurantes
            restaurantRepository.syncRestaurants()
            
            // Sincronizar reservas pendentes
            reservationRepository.syncPendingReservations()
            
            // Sincronizar reservas do servidor
            reservationRepository.syncReservationsFromServer()
            
            Result.success()
        } catch (e: Exception) {
            // Retry se houver erro
            if (runAttemptCount < 3) {
                Result.retry()
            } else {
                Result.failure()
            }
        }
    }
}

