package com.example.app_n2.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000f0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0010J$\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000f0\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u0017H\u00a7@\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/example/app_n2/data/remote/MesacertaApiService;", "", "createReservation", "Lretrofit2/Response;", "Lcom/example/app_n2/data/remote/dto/ReservationDto;", "request", "Lcom/example/app_n2/data/remote/dto/CreateReservationRequest;", "(Lcom/example/app_n2/data/remote/dto/CreateReservationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteReservation", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReservationById", "getReservations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRestaurantById", "Lcom/example/app_n2/data/remote/dto/RestaurantDto;", "getRestaurants", "searchRestaurants", "query", "updateReservation", "Lcom/example/app_n2/data/remote/dto/UpdateReservationRequest;", "(Ljava/lang/String;Lcom/example/app_n2/data/remote/dto/UpdateReservationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface MesacertaApiService {
    
    @retrofit2.http.GET(value = "restaurants")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurants(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.example.app_n2.data.remote.dto.RestaurantDto>>> $completion);
    
    @retrofit2.http.GET(value = "restaurants/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurantById(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.app_n2.data.remote.dto.RestaurantDto>> $completion);
    
    @retrofit2.http.GET(value = "restaurants")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchRestaurants(@retrofit2.http.Query(value = "q")
    @org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.example.app_n2.data.remote.dto.RestaurantDto>>> $completion);
    
    @retrofit2.http.GET(value = "reservations")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getReservations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.example.app_n2.data.remote.dto.ReservationDto>>> $completion);
    
    @retrofit2.http.GET(value = "reservations/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getReservationById(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.app_n2.data.remote.dto.ReservationDto>> $completion);
    
    @retrofit2.http.POST(value = "reservations")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createReservation(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.remote.dto.CreateReservationRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.app_n2.data.remote.dto.ReservationDto>> $completion);
    
    @retrofit2.http.PUT(value = "reservations/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateReservation(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.remote.dto.UpdateReservationRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.app_n2.data.remote.dto.ReservationDto>> $completion);
    
    @retrofit2.http.DELETE(value = "reservations/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteReservation(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
}