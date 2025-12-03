package com.example.app_n2.data.repository;

import com.example.app_n2.data.local.dao.ReservationDao;
import com.example.app_n2.data.remote.MesacertaApiService;
import com.example.app_n2.util.ConnectivityManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ReservationRepository_Factory implements Factory<ReservationRepository> {
  private final Provider<ReservationDao> reservationDaoProvider;

  private final Provider<MesacertaApiService> apiServiceProvider;

  private final Provider<ConnectivityManager> connectivityManagerProvider;

  public ReservationRepository_Factory(Provider<ReservationDao> reservationDaoProvider,
      Provider<MesacertaApiService> apiServiceProvider,
      Provider<ConnectivityManager> connectivityManagerProvider) {
    this.reservationDaoProvider = reservationDaoProvider;
    this.apiServiceProvider = apiServiceProvider;
    this.connectivityManagerProvider = connectivityManagerProvider;
  }

  @Override
  public ReservationRepository get() {
    return newInstance(reservationDaoProvider.get(), apiServiceProvider.get(), connectivityManagerProvider.get());
  }

  public static ReservationRepository_Factory create(
      Provider<ReservationDao> reservationDaoProvider,
      Provider<MesacertaApiService> apiServiceProvider,
      Provider<ConnectivityManager> connectivityManagerProvider) {
    return new ReservationRepository_Factory(reservationDaoProvider, apiServiceProvider, connectivityManagerProvider);
  }

  public static ReservationRepository newInstance(ReservationDao reservationDao,
      MesacertaApiService apiService, ConnectivityManager connectivityManager) {
    return new ReservationRepository(reservationDao, apiService, connectivityManager);
  }
}
