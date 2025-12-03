package com.example.app_n2.domain.model

data class Reservation(
    val id: String,
    val restaurantId: String,
    val restaurantName: String,
    val date: String, // ISO format: YYYY-MM-DD
    val time: String, // HH:mm format
    val numberOfPeople: Int
)

