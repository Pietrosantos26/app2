package com.example.app_n2.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RestaurantDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("cuisineType")
    val cuisineType: String,
    @SerializedName("rating")
    val rating: Double,
    @SerializedName("imageUrl")
    val imageUrl: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("address")
    val address: String?,
    @SerializedName("phone")
    val phone: String?
)

