package com.example.app_n2.di;

import com.example.app_n2.data.local.MesacertaDatabase;
import com.example.app_n2.data.local.dao.ReservationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideReservationDaoFactory implements Factory<ReservationDao> {
  private final Provider<MesacertaDatabase> databaseProvider;

  public AppModule_ProvideReservationDaoFactory(Provider<MesacertaDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ReservationDao get() {
    return provideReservationDao(databaseProvider.get());
  }

  public static AppModule_ProvideReservationDaoFactory create(
      Provider<MesacertaDatabase> databaseProvider) {
    return new AppModule_ProvideReservationDaoFactory(databaseProvider);
  }

  public static ReservationDao provideReservationDao(MesacertaDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideReservationDao(database));
  }
}
