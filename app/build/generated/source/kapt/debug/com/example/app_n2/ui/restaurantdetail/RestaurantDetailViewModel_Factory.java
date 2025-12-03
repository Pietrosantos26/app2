package com.example.app_n2.ui.restaurantdetail;

import com.example.app_n2.data.repository.ReservationRepository;
import com.example.app_n2.data.repository.RestaurantRepository;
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
public final class RestaurantDetailViewModel_Factory implements Factory<RestaurantDetailViewModel> {
  private final Provider<RestaurantRepository> restaurantRepositoryProvider;

  private final Provider<ReservationRepository> reservationRepositoryProvider;

  public RestaurantDetailViewModel_Factory(
      Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<ReservationRepository> reservationRepositoryProvider) {
    this.restaurantRepositoryProvider = restaurantRepositoryProvider;
    this.reservationRepositoryProvider = reservationRepositoryProvider;
  }

  @Override
  public RestaurantDetailViewModel get() {
    return newInstance(restaurantRepositoryProvider.get(), reservationRepositoryProvider.get());
  }

  public static RestaurantDetailViewModel_Factory create(
      Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<ReservationRepository> reservationRepositoryProvider) {
    return new RestaurantDetailViewModel_Factory(restaurantRepositoryProvider, reservationRepositoryProvider);
  }

  public static RestaurantDetailViewModel newInstance(RestaurantRepository restaurantRepository,
      ReservationRepository reservationRepository) {
    return new RestaurantDetailViewModel(restaurantRepository, reservationRepository);
  }
}
