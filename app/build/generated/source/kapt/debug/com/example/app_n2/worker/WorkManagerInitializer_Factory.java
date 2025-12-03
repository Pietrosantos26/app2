package com.example.app_n2.worker;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class WorkManagerInitializer_Factory implements Factory<WorkManagerInitializer> {
  @Override
  public WorkManagerInitializer get() {
    return newInstance();
  }

  public static WorkManagerInitializer_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WorkManagerInitializer newInstance() {
    return new WorkManagerInitializer();
  }

  private static final class InstanceHolder {
    private static final WorkManagerInitializer_Factory INSTANCE = new WorkManagerInitializer_Factory();
  }
}
