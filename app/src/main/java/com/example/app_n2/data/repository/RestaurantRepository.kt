package com.example.app_n2.data.repository


import com.example.app_n2.data.local.dao.RestaurantDao
import com.example.app_n2.data.local.populateInitialRestaurants
import com.example.app_n2.data.mapper.toDomain
import com.example.app_n2.data.mapper.toEntity
import com.example.app_n2.data.remote.MesacertaApiService
import com.example.app_n2.domain.model.Restaurant
import com.example.app_n2.util.ConnectivityManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RestaurantRepository @Inject constructor(
    private val restaurantDao: RestaurantDao,
    private val apiService: MesacertaApiService,
    private val connectivityManager: ConnectivityManager
) {
    fun getAllRestaurants(): Flow<List<Restaurant>> {
        return restaurantDao.getAllRestaurants().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun getRestaurantById(id: String): Restaurant? {
        // Primeiro tenta buscar localmente
        val local = restaurantDao.getRestaurantById(id)
        if (local != null) {
            return local.toDomain()
        }

        // Se não encontrou localmente e tem conexão, busca no servidor
        if (connectivityManager.isConnected()) {
            try {
                val response = apiService.getRestaurantById(id)
                if (response.isSuccessful) {
                    response.body()?.let { dto ->
                        val entity = dto.toEntity()
                        restaurantDao.insertRestaurant(entity)
                        return dto.toDomain()
                    }
                }
            } catch (e: Exception) {
                // Log error
            }
        }

        return null
    }

    fun getRestaurantsByCuisine(cuisineType: String): Flow<List<Restaurant>> {
        return restaurantDao.getRestaurantsByCuisine(cuisineType).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun searchRestaurants(query: String): Flow<List<Restaurant>> {
        return restaurantDao.searchRestaurants(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun syncRestaurants() {
        if (!connectivityManager.isConnected()) {
            return
        }

        try {
            val response = apiService.getRestaurants()
            if (response.isSuccessful) {
                response.body()?.let { restaurants ->
                    val entities = restaurants.map { it.toEntity() }
                    restaurantDao.insertAll(entities)
                }
            }
        } catch (e: Exception) {
            // Log error - será tratado pelo WorkManager retry
            throw e
        }
    }

    suspend fun ensureInitialRestaurants() {
        populateInitialRestaurants(restaurantDao)
    }
}

