package com.example.app_n2.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\nH\'J\u0018\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u000eH\'J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\n2\u0006\u0010\u0018\u001a\u00020\u000eH\'J\u0016\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\u001a"}, d2 = {"Lcom/example/app_n2/data/local/dao/RestaurantDao;", "", "deleteAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRestaurant", "restaurant", "Lcom/example/app_n2/data/local/entity/RestaurantEntity;", "(Lcom/example/app_n2/data/local/entity/RestaurantEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRestaurants", "Lkotlinx/coroutines/flow/Flow;", "", "getRestaurantById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRestaurantsByCuisine", "cuisineType", "getUnsyncedRestaurants", "insertAll", "restaurants", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertRestaurant", "searchRestaurants", "query", "updateRestaurant", "app_debug"})
@androidx.room.Dao()
public abstract interface RestaurantDao {
    
    @androidx.room.Query(value = "SELECT * FROM restaurants ORDER BY name ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.data.local.entity.RestaurantEntity>> getAllRestaurants();
    
    @androidx.room.Query(value = "SELECT * FROM restaurants WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurantById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.app_n2.data.local.entity.RestaurantEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM restaurants WHERE cuisineType = :cuisineType ORDER BY rating DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.data.local.entity.RestaurantEntity>> getRestaurantsByCuisine(@org.jetbrains.annotations.NotNull()
    java.lang.String cuisineType);
    
    @androidx.room.Query(value = "SELECT * FROM restaurants WHERE name LIKE \'%\' || :query || \'%\' OR cuisineType LIKE \'%\' || :query || \'%\' ORDER BY rating DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.data.local.entity.RestaurantEntity>> searchRestaurants(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertRestaurant(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.local.entity.RestaurantEntity restaurant, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.app_n2.data.local.entity.RestaurantEntity> restaurants, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateRestaurant(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.local.entity.RestaurantEntity restaurant, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteRestaurant(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.local.entity.RestaurantEntity restaurant, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM restaurants")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM restaurants WHERE isSynced = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnsyncedRestaurants(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.app_n2.data.local.entity.RestaurantEntity>> $completion);
}