package com.example.app_n2.ui.reservations;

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
public final class ReservationsViewModel_Factory implements Factory<ReservationsViewModel> {
  private final Provider<ReservationRepository> reservationRepositoryProvider;

  public ReservationsViewModel_Factory(
      Provider<ReservationRepository> reservationRepositoryProvider) {
    this.reservationRepositoryProvider = reservationRepositoryProvider;
  }

  @Override
  public ReservationsViewModel get() {
    return newInstance(reservationRepositoryProvider.get());
  }

  public static ReservationsViewModel_Factory create(
      Provider<ReservationRepository> reservationRepositoryProvider) {
    return new ReservationsViewModel_Factory(reservationRepositoryProvider);
  }

  public static ReservationsViewModel newInstance(ReservationRepository reservationRepository) {
    return new ReservationsViewModel(reservationRepository);
  }
}
