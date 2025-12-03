package com.example.app_n2.util;

import android.content.Context;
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
public final class ConnectivityManager_Factory implements Factory<ConnectivityManager> {
  private final Provider<Context> contextProvider;

  public ConnectivityManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ConnectivityManager get() {
    return newInstance(contextProvider.get());
  }

  public static ConnectivityManager_Factory create(Provider<Context> contextProvider) {
    return new ConnectivityManager_Factory(contextProvider);
  }

  public static ConnectivityManager newInstance(Context context) {
    return new ConnectivityManager(context);
  }
}
