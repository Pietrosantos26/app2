package com.example.app_n2;

import androidx.hilt.work.HiltWorkerFactory;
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
public final class MesacertaApplication_MembersInjector implements MembersInjector<MesacertaApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  private final Provider<WorkManagerInitializer> workManagerInitializerProvider;

  public MesacertaApplication_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider,
      Provider<WorkManagerInitializer> workManagerInitializerProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
    this.workManagerInitializerProvider = workManagerInitializerProvider;
  }

  public static MembersInjector<MesacertaApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider,
      Provider<WorkManagerInitializer> workManagerInitializerProvider) {
    return new MesacertaApplication_MembersInjector(workerFactoryProvider, workManagerInitializerProvider);
  }

  @Override
  public void injectMembers(MesacertaApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
    injectWorkManagerInitializer(instance, workManagerInitializerProvider.get());
  }

  @InjectedFieldSignature("com.example.app_n2.MesacertaApplication.workerFactory")
  public static void injectWorkerFactory(MesacertaApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }

  @InjectedFieldSignature("com.example.app_n2.MesacertaApplication.workManagerInitializer")
  public static void injectWorkManagerInitializer(MesacertaApplication instance,
      WorkManagerInitializer workManagerInitializer) {
    instance.workManagerInitializer = workManagerInitializer;
  }
}
