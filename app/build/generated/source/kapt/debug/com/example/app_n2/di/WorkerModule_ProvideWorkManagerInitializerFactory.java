package com.example.app_n2.di;

import com.example.app_n2.worker.WorkManagerInitializer;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class WorkerModule_ProvideWorkManagerInitializerFactory implements Factory<WorkManagerInitializer> {
  @Override
  public WorkManagerInitializer get() {
    return provideWorkManagerInitializer();
  }

  public static WorkerModule_ProvideWorkManagerInitializerFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WorkManagerInitializer provideWorkManagerInitializer() {
    return Preconditions.checkNotNullFromProvides(WorkerModule.INSTANCE.provideWorkManagerInitializer());
  }

  private static final class InstanceHolder {
    private static final WorkerModule_ProvideWorkManagerInitializerFactory INSTANCE = new WorkerModule_ProvideWorkManagerInitializerFactory();
  }
}
