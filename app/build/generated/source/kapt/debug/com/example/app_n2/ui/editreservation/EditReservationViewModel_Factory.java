package com.example.app_n2.ui.editreservation;

import com.example.app_n2.data.repository.ReservationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class EditReservationViewModel_Factory implements Factory<EditReservationViewModel> {
  private final Provider<ReservationRepository> reservationRepositoryProvider;

  public EditReservationViewModel_Factory(
      Provider<ReservationRepository> reservationRepositoryProvider) {
    this.reservationRepositoryProvider = reservationRepositoryProvider;
  }

  @Override
  public EditReservationViewModel get() {
    return newInstance(reservationRepositoryProvider.get());
  }

  public static EditReservationViewModel_Factory create(
      Provider<ReservationRepository> reservationRepositoryProvider) {
    return new EditReservationViewModel_Factory(reservationRepositoryProvider);
  }

  public static EditReservationViewModel newInstance(ReservationRepository reservationRepository) {
    return new EditReservationViewModel(reservationRepository);
  }
}
