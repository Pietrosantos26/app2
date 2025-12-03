package com.example.app_n2.data.local.dao

import androidx.room.*
import com.example.app_n2.data.local.entity.ReservationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReservationDao {
    @Query("SELECT * FROM reservations ORDER BY date DESC, time DESC")
    fun getAllReservations(): Flow<List<ReservationEntity>>

    @Query("SELECT * FROM reservations WHERE id = :id")
    suspend fun getReservationById(id: String): ReservationEntity?

    @Query("SELECT * FROM reservations WHERE restaurantId = :restaurantId ORDER BY date DESC, time DESC")
    fun getReservationsByRestaurant(restaurantId: String): Flow<List<ReservationEntity>>

    @Query("SELECT * FROM reservations WHERE needsSync = 1")
    suspend fun getPendingSyncReservations(): List<ReservationEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReservation(reservation: ReservationEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(reservations: List<ReservationEntity>)

    @Update
    suspend fun updateReservation(reservation: ReservationEntity)

    @Delete
    suspend fun deleteReservation(reservation: ReservationEntity)

    @Query("DELETE FROM reservations WHERE id = :id")
    suspend fun deleteReservationById(id: String)

    @Query("SELECT * FROM reservations WHERE date >= date('now') ORDER BY date ASC, time ASC")
    fun getUpcomingReservations(): Flow<List<ReservationEntity>>
}

