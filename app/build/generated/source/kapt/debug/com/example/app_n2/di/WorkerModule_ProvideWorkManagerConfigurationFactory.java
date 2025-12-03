package com.example.app_n2.di;

import android.content.Context;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.work.Configuration;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class WorkerModule_ProvideWorkManagerConfigurationFactory implements Factory<Configuration> {
  private final Provider<Context> contextProvider;

  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public WorkerModule_ProvideWorkManagerConfigurationFactory(Provider<Context> contextProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.contextProvider = contextProvider;
    this.workerFactoryProvider = workerFactoryProvider;
  }

  @Override
  public Configuration get() {
    return provideWorkManagerConfiguration(contextProvider.get(), workerFactoryProvider.get());
  }

  public static WorkerModule_ProvideWorkManagerConfigurationFactory create(
      Provider<Context> contextProvider, Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new WorkerModule_ProvideWorkManagerConfigurationFactory(contextProvider, workerFactoryProvider);
  }

  public static Configuration provideWorkManagerConfiguration(Context context,
      HiltWorkerFactory workerFactory) {
    return Preconditions.checkNotNullFromProvides(WorkerModule.INSTANCE.provideWorkManagerConfiguration(context, workerFactory));
  }
}
