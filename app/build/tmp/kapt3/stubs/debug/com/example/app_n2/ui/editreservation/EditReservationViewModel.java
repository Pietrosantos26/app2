package com.example.app_n2.ui.editreservation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000fJ\u0014\u0010\u0017\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/example/app_n2/ui/editreservation/EditReservationViewModel;", "Landroidx/lifecycle/ViewModel;", "reservationRepository", "Lcom/example/app_n2/data/repository/ReservationRepository;", "(Lcom/example/app_n2/data/repository/ReservationRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/app_n2/ui/editreservation/EditReservationUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadReservation", "", "reservationId", "", "updateDate", "date", "updateNumberOfPeople", "people", "", "updateTime", "time", "validateAndSave", "onSuccess", "Lkotlin/Function0;", "validateReservation", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class EditReservationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.app_n2.data.repository.ReservationRepository reservationRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.app_n2.ui.editreservation.EditReservationUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.app_n2.ui.editreservation.EditReservationUiState> uiState = null;
    
    @javax.inject.Inject()
    public EditReservationViewModel(@org.jetbrains.annotations.NotNull()
    com.example.app_n2.data.repository.ReservationRepository reservationRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.app_n2.ui.editreservation.EditReservationUiState> getUiState() {
        return null;
    }
    
    public final void loadReservation(@org.jetbrains.annotations.NotNull()
    java.lang.String reservationId) {
    }
    
    public final void updateDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
    }
    
    public final void updateTime(@org.jetbrains.annotations.NotNull()
    java.lang.String time) {
    }
    
    public final void updateNumberOfPeople(int people) {
    }
    
    public final void validateAndSave(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSuccess) {
    }
    
    private final boolean validateReservation() {
        return false;
    }
}