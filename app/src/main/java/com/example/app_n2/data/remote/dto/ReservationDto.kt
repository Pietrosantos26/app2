package com.example.app_n2.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ReservationDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("restaurantId")
    val restaurantId: String,
    @SerializedName("restaurantName")
    val restaurantName: String,
    @SerializedName("date")
    val date: String,
    @SerializedName("time")
    val time: String,
    @SerializedName("numberOfPeople")
    val numberOfPeople: Int
)

data class CreateReservationRequest(
    @SerializedName("restaurantId")
    val restaurantId: String,
    @SerializedName("date")
    val date: String,
    @SerializedName("time")
    val time: String,
    @SerializedName("numberOfPeople")
    val numberOfPeople: Int
)

data class UpdateReservationRequest(
    @SerializedName("date")
    val date: String,
    @SerializedName("time")
    val time: String,
    @SerializedName("numberOfPeople")
    val numberOfPeople: Int
)

