package com.example.app_n2.domain.model

data class Restaurant(
    val id: String,
    val name: String,
    val cuisineType: String,
    val rating: Double,
    val imageUrl: String?,
    val description: String?,
    val address: String?,
    val phone: String?
)

