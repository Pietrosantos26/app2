package com.example.app_n2.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u0018\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0012\u001a\u00020\u000fJ\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/example/app_n2/data/repository/RestaurantRepository;", "", "restaurantDao", "Lcom/example/app_n2/data/local/dao/RestaurantDao;", "apiService", "Lcom/example/app_n2/data/remote/MesacertaApiService;", "connectivityManager", "Lcom/example/app_n2/util/ConnectivityManager;", "(Lcom/example/app_n2/data/local/dao/RestaurantDao;Lcom/example/app_n2/data/remote/MesacertaApiService;Lcom/example/app_n2/util/ConnectivityManager;)V", "getAllRestaurants", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/app_n2/domain/model/Restaurant;", "getRestaurantById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRestaurantsByCuisine", "cuisineType", "searchRestaurants", "query", "syncRestaurants", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class RestaurantRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.local.dao.RestaurantDao restaurantDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.remote.MesacertaApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.util.ConnectivityManager connectivityManager = null;
    
    @javax.inject.Inject()
    public RestaurantRepository(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.local.dao.RestaurantDao restaurantDao, @org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.remote.MesacertaApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.app_n2.util.ConnectivityManager connectivityManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.domain.model.Restaurant>> getAllRestaurants() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getRestaurantById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.app_n2.domain.model.Restaurant> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.domain.model.Restaurant>> getRestaurantsByCuisine(@org.jetbrains.annotations.NotNull()
    java.lang.String cuisineType) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.domain.model.Restaurant>> searchRestaurants(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncRestaurants(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}