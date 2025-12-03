package com.example.app_n2.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.example.app_n2.data.repository.ReservationRepository;
import com.example.app_n2.data.repository.RestaurantRepository;
import dagger.internal.DaggerGenerated;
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
public final class SyncWorker_Factory {
  private final Provider<RestaurantRepository> restaurantRepositoryProvider;

  private final Provider<ReservationRepository> reservationRepositoryProvider;

  public SyncWorker_Factory(Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<ReservationRepository> reservationRepositoryProvider) {
    this.restaurantRepositoryProvider = restaurantRepositoryProvider;
    this.reservationRepositoryProvider = reservationRepositoryProvider;
  }

  public SyncWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, restaurantRepositoryProvider.get(), reservationRepositoryProvider.get());
  }

  public static SyncWorker_Factory create(
      Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<ReservationRepository> reservationRepositoryProvider) {
    return new SyncWorker_Factory(restaurantRepositoryProvider, reservationRepositoryProvider);
  }

  public static SyncWorker newInstance(Context context, WorkerParameters params,
      RestaurantRepository restaurantRepository, ReservationRepository reservationRepository) {
    return new SyncWorker(context, params, restaurantRepository, reservationRepository);
  }
}
