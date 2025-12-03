package com.example.app_n2

import android.app.Application
import androidx.work.Configuration
import androidx.work.WorkManager
import com.example.app_n2.di.WorkerModule
import com.example.app_n2.worker.WorkManagerInitializer
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class MesacertaApplication : Application(), Configuration.Provider {

    override val workManagerConfiguration: androidx.work.Configuration
        get() = androidx.work.Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
    @Inject
    lateinit var workerFactory: androidx.hilt.work.HiltWorkerFactory

    @Inject
    lateinit var workManagerInitializer: WorkManagerInitializer

    override fun onCreate() {
        super.onCreate()
        // WorkManager será inicializado em MainActivity após Hilt estar pronto
    }


}

