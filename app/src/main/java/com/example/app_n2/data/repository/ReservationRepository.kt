package com.example.app_n2.data.repository

import com.example.app_n2.data.local.dao.ReservationDao
import com.example.app_n2.data.mapper.toDomain
import com.example.app_n2.data.mapper.toEntity
import com.example.app_n2.data.remote.MesacertaApiService
import com.example.app_n2.data.remote.dto.CreateReservationRequest
import com.example.app_n2.data.remote.dto.UpdateReservationRequest
import com.example.app_n2.domain.model.Reservation
import com.example.app_n2.util.ConnectivityManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReservationRepository @Inject constructor(
    private val reservationDao: ReservationDao,
    private val apiService: MesacertaApiService,
    private val connectivityManager: ConnectivityManager
) {
    fun getAllReservations(): Flow<List<Reservation>> {
        return reservationDao.getAllReservations().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun getReservationById(id: String): Reservation? {
        val local = reservationDao.getReservationById(id)
        return local?.toDomain()
    }

    fun getReservationsByRestaurant(restaurantId: String): Flow<List<Reservation>> {
        return reservationDao.getReservationsByRestaurant(restaurantId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun getUpcomingReservations(): Flow<List<Reservation>> {
        return reservationDao.getUpcomingReservations().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun createReservation(
        restaurantId: String,
        restaurantName: String,
        date: String,
        time: String,
        numberOfPeople: Int
    ): Reservation {
        val reservation = Reservation(
            id = UUID.randomUUID().toString(),
            restaurantId = restaurantId,
            restaurantName = restaurantName,
            date = date,
            time = time,
            numberOfPeople = numberOfPeople
        )

        val entity = reservation.toEntity()
        reservationDao.insertReservation(entity)

        // Se tiver conexão, tenta sincronizar imediatamente
        if (connectivityManager.isConnected()) {
            try {
                val request = CreateReservationRequest(
                    restaurantId = restaurantId,
                    date = date,
                    time = time,
                    numberOfPeople = numberOfPeople
                )
                val response = apiService.createReservation(request)
                if (response.isSuccessful) {
                    response.body()?.let { dto ->
                        // Atualiza com o ID do servidor
                        val syncedEntity = dto.toEntity()
                        reservationDao.updateReservation(syncedEntity)
                        return dto.toDomain()
                    }
                }
            } catch (e: Exception) {
                // Mantém local e será sincronizado depois pelo WorkManager
            }
        }

        return reservation
    }

    suspend fun updateReservation(
        id: String,
        date: String,
        time: String,
        numberOfPeople: Int
    ): Reservation? {
        val existing = reservationDao.getReservationById(id) ?: return null

        val updatedEntity = existing.copy(
            date = date,
            time = time,
            numberOfPeople = numberOfPeople,
            needsSync = true,
            isSynced = false
        )

        reservationDao.updateReservation(updatedEntity)

        // Se tiver conexão, tenta sincronizar imediatamente
        if (connectivityManager.isConnected()) {
            try {
                val request = UpdateReservationRequest(
                    date = date,
                    time = time,
                    numberOfPeople = numberOfPeople
                )
                val response = apiService.updateReservation(id, request)
                if (response.isSuccessful) {
                    response.body()?.let { dto ->
                        val syncedEntity = dto.toEntity()
                        reservationDao.updateReservation(syncedEntity)
                        return dto.toDomain()
                    }
                }
            } catch (e: Exception) {
                // Mantém local e será sincronizado depois
            }
        }

        return updatedEntity.toDomain()
    }

    suspend fun deleteReservation(id: String) {
        val existing = reservationDao.getReservationById(id) ?: return

        // Se já está sincronizado, marca para deletar no servidor
        if (existing.isSynced && connectivityManager.isConnected()) {
            try {
                apiService.deleteReservation(id)
                reservationDao.deleteReservationById(id)
                return
            } catch (e: Exception) {
                // Se falhar, mantém localmente marcado para sync
            }
        }

        // Deleta localmente
        reservationDao.deleteReservationById(id)
    }

    suspend fun syncPendingReservations() {
        if (!connectivityManager.isConnected()) {
            return
        }

        val pending = reservationDao.getPendingSyncReservations()

        for (entity in pending) {
            try {
                if (entity.id.startsWith("local_")) {
                    // Nova reserva - criar no servidor
                    val request = CreateReservationRequest(
                        restaurantId = entity.restaurantId,
                        date = entity.date,
                        time = entity.time,
                        numberOfPeople = entity.numberOfPeople
                    )
                    val response = apiService.createReservation(request)
                    if (response.isSuccessful) {
                        response.body()?.let { dto ->
                            val syncedEntity = dto.toEntity()
                            reservationDao.updateReservation(syncedEntity)
                        }
                    }
                } else {
                    // Reserva existente - atualizar
                    val request = UpdateReservationRequest(
                        date = entity.date,
                        time = entity.time,
                        numberOfPeople = entity.numberOfPeople
                    )
                    val response = apiService.updateReservation(entity.id, request)
                    if (response.isSuccessful) {
                        response.body()?.let { dto ->
                            val syncedEntity = dto.toEntity()
                            reservationDao.updateReservation(syncedEntity)
                        }
                    }
                }
            } catch (e: Exception) {
                // Continua com as próximas reservas
            }
        }
    }

    suspend fun syncReservationsFromServer() {
        if (!connectivityManager.isConnected()) {
            return
        }

        try {
            val response = apiService.getReservations()
            if (response.isSuccessful) {
                response.body()?.let { reservations ->
                    val entities = reservations.map { it.toEntity() }
                    reservationDao.insertAll(entities)
                }
            }
        } catch (e: Exception) {
            throw e
        }
    }
}

