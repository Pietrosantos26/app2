package com.example.app_n2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "restaurants",
    indices = [Index(value = ["id"], unique = true)]
)
data class RestaurantEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val cuisineType: String,
    val rating: Double,
    val imageUrl: String?,
    val description: String?,
    val address: String?,
    val phone: String?,
    val lastSyncedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = true
)

