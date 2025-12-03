package com.example.app_n2.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/example/app_n2/di/WorkerModule;", "", "()V", "provideWorkManagerConfiguration", "Landroidx/work/Configuration;", "context", "Landroid/content/Context;", "workerFactory", "Landroidx/hilt/work/HiltWorkerFactory;", "provideWorkManagerInitializer", "Lcom/example/app_n2/worker/WorkManagerInitializer;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class WorkerModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.app_n2.di.WorkerModule INSTANCE = null;
    
    private WorkerModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.app_n2.worker.WorkManagerInitializer provideWorkManagerInitializer() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final androidx.work.Configuration provideWorkManagerConfiguration(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    androidx.hilt.work.HiltWorkerFactory workerFactory) {
        return null;
    }
}