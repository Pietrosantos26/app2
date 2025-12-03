package com.example.app_n2.data.local

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.app_n2.data.local.dao.RestaurantDao
import com.example.app_n2.data.local.entity.RestaurantEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class DatabaseCallback : RoomDatabase.Callback() {

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        // O banco será populado quando o RestaurantDao estiver disponível
        // Isso será feito através da função populateInitialRestaurants
    }
}

suspend fun populateInitialRestaurants(restaurantDao: RestaurantDao) {
    // Verifica se já existem restaurantes no banco
    val count = restaurantDao.getRestaurantCount()
    
    // Se não houver restaurantes, popula o banco
    if (count == 0) {
        val restaurants = getInitialRestaurants()
        restaurantDao.insertAll(restaurants)
    }
}

fun getInitialRestaurants(): List<RestaurantEntity> {
    return listOf(
        RestaurantEntity(
            id = "rest_001",
            name = "O Bosque Encantado",
            cuisineType = "Japonesa (Sushi e Sashimi)",
            rating = 4.9,
            imageUrl = "https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=800",
            description = "Restaurante histórico com ambiente encantador ao ar livre, especializado em culinária japonesa autêntica.",
            address = "Rua das Açácias, 123, Jardim Bontro",
            phone = "(11) 3456-7890",
            isSynced = true
        ),
        RestaurantEntity(
            id = "rest_002",
            name = "Sabor da Vila",
            cuisineType = "Brasileira Regional",
            rating = 4.3,
            imageUrl = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=800",
            description = "Restaurante tradicional com ambiente acolhedor, oferecendo pratos típicos da culinária brasileira regional.",
            address = "Praça Central, 45, Salvador - BA",
            phone = "(71) 2345-6789",
            isSynced = true
        ),
            RestaurantEntity(
                id = "rest_003",
                name = "Brasa Forte Grill",
                cuisineType = "Churrascaria",
                rating = 4.9,
                imageUrl = "https://images.unsplash.com/photo-1544025162-d76694265947?w=800",
                description = "Churrascaria premium especializada em carnes nobres grelhadas na brasa, com ambiente sofisticado.",
                address = "Av. Paulista, 2000, São Paulo - SP",
                phone = "(11) 3456-7890",
                isSynced = true
            ),
        RestaurantEntity(
            id = "rest_004",
            name = "Sushi Kai",
            cuisineType = "Japonesa (Sushi e Sashimi)",
            rating = 4.5,
            imageUrl = "https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=800",
            description = "Restaurante japonês moderno com foco em sushi e sashimi de alta qualidade, preparados por chefs experientes.",
            address = "Alameda Santos, 55, Rio de Janeiro - RJ",
            phone = "(21) 2345-6789",
            isSynced = true
        ),
        RestaurantEntity(
            id = "rest_005",
            name = "Pizzaria Vesúvio",
            cuisineType = "Italiana",
            rating = 4.8,
            imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=800",
            description = "Pizzaria tradicional com forno a lenha, oferecendo pizzas artesanais com ingredientes frescos e autênticos.",
            address = "Av. Principal, 15, Porto Alegre - RS",
            phone = "(51) 3456-7890",
            isSynced = true
        )
    )
}

