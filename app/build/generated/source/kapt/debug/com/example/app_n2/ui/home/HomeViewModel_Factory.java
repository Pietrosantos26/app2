package com.example.app_n2.ui.home;

import com.example.app_n2.data.repository.RestaurantRepository;
import com.example.app_n2.util.ConnectivityManager;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<RestaurantRepository> restaurantRepositoryProvider;

  private final Provider<ConnectivityManager> connectivityManagerProvider;

  public HomeViewModel_Factory(Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<ConnectivityManager> connectivityManagerProvider) {
    this.restaurantRepositoryProvider = restaurantRepositoryProvider;
    this.connectivityManagerProvider = connectivityManagerProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(restaurantRepositoryProvider.get(), connectivityManagerProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<RestaurantRepository> restaurantRepositoryProvider,
      Provider<ConnectivityManager> connectivityManagerProvider) {
    return new HomeViewModel_Factory(restaurantRepositoryProvider, connectivityManagerProvider);
  }

  public static HomeViewModel newInstance(RestaurantRepository restaurantRepository,
      ConnectivityManager connectivityManager) {
    return new HomeViewModel(restaurantRepository, connectivityManager);
  }
}
