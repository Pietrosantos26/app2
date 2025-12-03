package com.example.app_n2.ui.restaurantdetail;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u001eR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001f"}, d2 = {"Lcom/example/app_n2/ui/restaurantdetail/RestaurantDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "restaurantRepository", "Lcom/example/app_n2/data/repository/RestaurantRepository;", "reservationRepository", "Lcom/example/app_n2/data/repository/ReservationRepository;", "(Lcom/example/app_n2/data/repository/RestaurantRepository;Lcom/example/app_n2/data/repository/ReservationRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/app_n2/ui/restaurantdetail/RestaurantDetailUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "createReservation", "", "restaurantId", "", "restaurantName", "onSuccess", "Lkotlin/Function0;", "loadRestaurant", "updateDate", "date", "updateNumberOfPeople", "people", "", "updateTime", "time", "validateReservation", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RestaurantDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.repository.RestaurantRepository restaurantRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.repository.ReservationRepository reservationRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.app_n2.ui.restaurantdetail.RestaurantDetailUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.app_n2.ui.restaurantdetail.RestaurantDetailUiState> uiState = null;
    
    @javax.inject.Inject()
    public RestaurantDetailViewModel(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.repository.RestaurantRepository restaurantRepository, @org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.repository.ReservationRepository reservationRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.app_n2.ui.restaurantdetail.RestaurantDetailUiState> getUiState() {
        return null;
    }
    
    public final void loadRestaurant(@org.jetbrains.annotations.NotNull()
    java.lang.String restaurantId) {
    }
    
    public final void updateDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
    }
    
    public final void updateTime(@org.jetbrains.annotations.NotNull()
    java.lang.String time) {
    }
    
    public final void updateNumberOfPeople(int people) {
    }
    
    public final boolean validateReservation() {
        return false;
    }
    
    public final void createReservation(@org.jetbrains.annotations.NotNull()
    java.lang.String restaurantId, @org.jetbrains.annotations.NotNull()
    java.lang.String restaurantName, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSuccess) {
    }
}