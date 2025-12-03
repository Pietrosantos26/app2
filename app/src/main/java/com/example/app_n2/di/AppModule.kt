package com.example.app_n2.di

import android.content.Context
import androidx.room.Room
import com.example.app_n2.data.local.DatabaseCallback
import com.example.app_n2.data.local.MesacertaDatabase
import com.example.app_n2.data.remote.MesacertaApiService
import com.example.app_n2.data.remote.RetryInterceptor
import com.example.app_n2.util.ConnectivityManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideConnectivityManager(@ApplicationContext context: Context): ConnectivityManager {
        return ConnectivityManager(context)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MesacertaDatabase {
        return Room.databaseBuilder(
            context,
            MesacertaDatabase::class.java,
            "mesacerta_database"
        )
        .addCallback(DatabaseCallback())
        .build()
    }

    @Provides
    @Singleton
    fun provideRestaurantDao(database: MesacertaDatabase) = database.restaurantDao()

    @Provides
    @Singleton
    fun provideReservationDao(database: MesacertaDatabase) = database.reservationDao()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(RetryInterceptor(maxRetries = 3, baseDelayMs = 1000))
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        // TODO: Substituir pela URL real da API
        val baseUrl = "https://api.mesacerta.com/api/"
        
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): MesacertaApiService {
        return retrofit.create(MesacertaApiService::class.java)
    }
}

