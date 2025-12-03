package com.example.app_n2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "reservations",
    foreignKeys = [
        ForeignKey(
            entity = RestaurantEntity::class,
            parentColumns = ["id"],
            childColumns = ["restaurantId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["id"], unique = true), Index(value = ["restaurantId"])]
)
data class ReservationEntity(
    @PrimaryKey
    val id: String,
    val restaurantId: String,
    val restaurantName: String,
    val date: String, // ISO format: YYYY-MM-DD
    val time: String, // HH:mm format
    val numberOfPeople: Int,
    val createdAt: Long = System.currentTimeMillis(),
    val lastSyncedAt: Long? = null,
    val isSynced: Boolean = false,
    val needsSync: Boolean = true
)

