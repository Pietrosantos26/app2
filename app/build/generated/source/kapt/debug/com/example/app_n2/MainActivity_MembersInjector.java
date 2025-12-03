package com.example.app_n2;

import com.example.app_n2.worker.WorkManagerInitializer;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<WorkManagerInitializer> workManagerInitializerProvider;

  public MainActivity_MembersInjector(
      Provider<WorkManagerInitializer> workManagerInitializerProvider) {
    this.workManagerInitializerProvider = workManagerInitializerProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<WorkManagerInitializer> workManagerInitializerProvider) {
    return new MainActivity_MembersInjector(workManagerInitializerProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectWorkManagerInitializer(instance, workManagerInitializerProvider.get());
  }

  @InjectedFieldSignature("com.example.app_n2.MainActivity.workManagerInitializer")
  public static void injectWorkManagerInitializer(MainActivity instance,
      WorkManagerInitializer workManagerInitializer) {
    instance.workManagerInitializer = workManagerInitializer;
  }
}
