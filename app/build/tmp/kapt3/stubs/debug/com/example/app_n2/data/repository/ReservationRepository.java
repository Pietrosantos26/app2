package com.example.app_n2.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00190\u0018J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00190\u00182\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00190\u0018J\u000e\u0010\u001d\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u001eJ0\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/example/app_n2/data/repository/ReservationRepository;", "", "reservationDao", "Lcom/example/app_n2/data/local/dao/ReservationDao;", "apiService", "Lcom/example/app_n2/data/remote/MesacertaApiService;", "connectivityManager", "Lcom/example/app_n2/util/ConnectivityManager;", "(Lcom/example/app_n2/data/local/dao/ReservationDao;Lcom/example/app_n2/data/remote/MesacertaApiService;Lcom/example/app_n2/util/ConnectivityManager;)V", "createReservation", "Lcom/example/app_n2/domain/model/Reservation;", "restaurantId", "", "restaurantName", "date", "time", "numberOfPeople", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteReservation", "", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllReservations", "Lkotlinx/coroutines/flow/Flow;", "", "getReservationById", "getReservationsByRestaurant", "getUpcomingReservations", "syncPendingReservations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncReservationsFromServer", "updateReservation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ReservationRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.local.dao.ReservationDao reservationDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.remote.MesacertaApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.util.ConnectivityManager connectivityManager = null;
    
    @javax.inject.Inject()
    public ReservationRepository(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.local.dao.ReservationDao reservationDao, @org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.remote.MesacertaApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.app_n2.util.ConnectivityManager connectivityManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.domain.model.Reservation>> getAllReservations() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getReservationById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.app_n2.domain.model.Reservation> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.domain.model.Reservation>> getReservationsByRestaurant(@org.jetbrains.annotations.NotNull()
    java.lang.String restaurantId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.app_n2.domain.model.Reservation>> getUpcomingReservations() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createReservation(@org.jetbrains.annotations.NotNull()
    java.lang.String restaurantId, @org.jetbrains.annotations.NotNull()
    java.lang.String restaurantName, @org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    java.lang.String time, int numberOfPeople, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.app_n2.domain.model.Reservation> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateReservation(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    java.lang.String time, int numberOfPeople, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.app_n2.domain.model.Reservation> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteReservation(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncPendingReservations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncReservationsFromServer(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}