package com.example.app_n2.data.repository;

import com.example.app_n2.data.local.dao.RestaurantDao;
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
public final class RestaurantRepository_Factory implements Factory<RestaurantRepository> {
  private final Provider<RestaurantDao> restaurantDaoProvider;

  private final Provider<MesacertaApiService> apiServiceProvider;

  private final Provider<ConnectivityManager> connectivityManagerProvider;

  public RestaurantRepository_Factory(Provider<RestaurantDao> restaurantDaoProvider,
      Provider<MesacertaApiService> apiServiceProvider,
      Provider<ConnectivityManager> connectivityManagerProvider) {
    this.restaurantDaoProvider = restaurantDaoProvider;
    this.apiServiceProvider = apiServiceProvider;
    this.connectivityManagerProvider = connectivityManagerProvider;
  }

  @Override
  public RestaurantRepository get() {
    return newInstance(restaurantDaoProvider.get(), apiServiceProvider.get(), connectivityManagerProvider.get());
  }

  public static RestaurantRepository_Factory create(Provider<RestaurantDao> restaurantDaoProvider,
      Provider<MesacertaApiService> apiServiceProvider,
      Provider<ConnectivityManager> connectivityManagerProvider) {
    return new RestaurantRepository_Factory(restaurantDaoProvider, apiServiceProvider, connectivityManagerProvider);
  }

  public static RestaurantRepository newInstance(RestaurantDao restaurantDao,
      MesacertaApiService apiService, ConnectivityManager connectivityManager) {
    return new RestaurantRepository(restaurantDao, apiService, connectivityManager);
  }
}
