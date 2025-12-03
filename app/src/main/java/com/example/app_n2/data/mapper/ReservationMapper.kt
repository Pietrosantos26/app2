package com.example.app_n2.data.mapper

import com.example.app_n2.data.local.entity.ReservationEntity
import com.example.app_n2.data.remote.dto.ReservationDto
import com.example.app_n2.domain.model.Reservation

fun ReservationDto.toDomain(): Reservation {
    return Reservation(
        id = id,
        restaurantId = restaurantId,
        restaurantName = restaurantName,
        date = date,
        time = time,
        numberOfPeople = numberOfPeople
    )
}

fun ReservationDto.toEntity(): ReservationEntity {
    return ReservationEntity(
        id = id,
        restaurantId = restaurantId,
        restaurantName = restaurantName,
        date = date,
        time = time,
        numberOfPeople = numberOfPeople,
        isSynced = true,
        lastSyncedAt = System.currentTimeMillis(),
        needsSync = false
    )
}

fun ReservationEntity.toDomain(): Reservation {
    return Reservation(
        id = id,
        restaurantId = restaurantId,
        restaurantName = restaurantName,
        date = date,
        time = time,
        numberOfPeople = numberOfPeople
    )
}

fun Reservation.toEntity(): ReservationEntity {
    val id = this.id.ifEmpty() { "local_${System.currentTimeMillis()}" }
    return ReservationEntity(
        id = id,
        restaurantId = restaurantId,
        restaurantName = restaurantName,
        date = date,
        time = time,
        numberOfPeople = numberOfPeople,
        isSynced = false,
        lastSyncedAt = null,
        needsSync = true
    )
}

