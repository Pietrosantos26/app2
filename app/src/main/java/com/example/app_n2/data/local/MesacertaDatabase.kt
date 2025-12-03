package com.example.app_n2.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.app_n2.data.local.dao.RestaurantDao
import com.example.app_n2.data.local.dao.ReservationDao
import com.example.app_n2.data.local.entity.RestaurantEntity
import com.example.app_n2.data.local.entity.ReservationEntity

@Database(
    entities = [RestaurantEntity::class, ReservationEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class MesacertaDatabase : RoomDatabase() {
    abstract fun restaurantDao(): RestaurantDao
    abstract fun reservationDao(): ReservationDao
}

