package com.example.app_n2.data.mapper

import com.example.app_n2.data.local.entity.RestaurantEntity
import com.example.app_n2.data.remote.dto.RestaurantDto
import com.example.app_n2.domain.model.Restaurant

fun RestaurantDto.toDomain(): Restaurant {
    return Restaurant(
        id = id,
        name = name,
        cuisineType = cuisineType,
        rating = rating,
        imageUrl = imageUrl,
        description = description,
        address = address,
        phone = phone
    )
}

fun RestaurantDto.toEntity(): RestaurantEntity {
    return RestaurantEntity(
        id = id,
        name = name,
        cuisineType = cuisineType,
        rating = rating,
        imageUrl = imageUrl,
        description = description,
        address = address,
        phone = phone,
        isSynced = true,
        lastSyncedAt = System.currentTimeMillis()
    )
}

fun RestaurantEntity.toDomain(): Restaurant {
    return Restaurant(
        id = id,
        name = name,
        cuisineType = cuisineType,
        rating = rating,
        imageUrl = imageUrl,
        description = description,
        address = address,
        phone = phone
    )
}

fun Restaurant.toEntity(): RestaurantEntity {
    return RestaurantEntity(
        id = id,
        name = name,
        cuisineType = cuisineType,
        rating = rating,
        imageUrl = imageUrl,
        description = description,
        address = address,
        phone = phone,
        isSynced = false,
        lastSyncedAt = System.currentTimeMillis()
    )
}

