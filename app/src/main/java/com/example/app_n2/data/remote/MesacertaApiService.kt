package com.example.app_n2.data.remote

import com.example.app_n2.data.remote.dto.CreateReservationRequest
import com.example.app_n2.data.remote.dto.ReservationDto
import com.example.app_n2.data.remote.dto.RestaurantDto
import com.example.app_n2.data.remote.dto.UpdateReservationRequest
import retrofit2.Response
import retrofit2.http.*

interface MesacertaApiService {
    @GET("restaurants")
    suspend fun getRestaurants(): Response<List<RestaurantDto>>

    @GET("restaurants/{id}")
    suspend fun getRestaurantById(@Path("id") id: String): Response<RestaurantDto>

    @GET("restaurants")
    suspend fun searchRestaurants(@Query("q") query: String): Response<List<RestaurantDto>>

    @GET("reservations")
    suspend fun getReservations(): Response<List<ReservationDto>>

    @GET("reservations/{id}")
    suspend fun getReservationById(@Path("id") id: String): Response<ReservationDto>

    @POST("reservations")
    suspend fun createReservation(@Body request: CreateReservationRequest): Response<ReservationDto>

    @PUT("reservations/{id}")
    suspend fun updateReservation(
        @Path("id") id: String,
        @Body request: UpdateReservationRequest
    ): Response<ReservationDto>

    @DELETE("reservations/{id}")
    suspend fun deleteReservation(@Path("id") id: String): Response<Unit>
}

