package com.example.app_n2.data.local.dao

import androidx.room.*
import com.example.app_n2.data.local.entity.RestaurantEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RestaurantDao {
    @Query("SELECT * FROM restaurants ORDER BY name ASC")
    fun getAllRestaurants(): Flow<List<RestaurantEntity>>

    @Query("SELECT * FROM restaurants WHERE id = :id")
    suspend fun getRestaurantById(id: String): RestaurantEntity?

    @Query("SELECT * FROM restaurants WHERE cuisineType = :cuisineType ORDER BY rating DESC")
    fun getRestaurantsByCuisine(cuisineType: String): Flow<List<RestaurantEntity>>

    @Query("SELECT * FROM restaurants WHERE name LIKE '%' || :query || '%' OR cuisineType LIKE '%' || :query || '%' ORDER BY rating DESC")
    fun searchRestaurants(query: String): Flow<List<RestaurantEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRestaurant(restaurant: RestaurantEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(restaurants: List<RestaurantEntity>)

    @Update
    suspend fun updateRestaurant(restaurant: RestaurantEntity)

    @Delete
    suspend fun deleteRestaurant(restaurant: RestaurantEntity)

    @Query("DELETE FROM restaurants")
    suspend fun deleteAll()

    @Query("SELECT * FROM restaurants WHERE isSynced = 0")
    suspend fun getUnsyncedRestaurants(): List<RestaurantEntity>

    @Query("SELECT COUNT(*) FROM restaurants")
    suspend fun getRestaurantCount(): Int
}

