package android.reagent.app

import android.app.Application
import android.reagent.domain.MonitoringScheduler
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class ReagentApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    // TODO: remove
    @Inject
    lateinit var monitoringScheduler: MonitoringScheduler

    override fun onCreate() {
        super.onCreate()
        monitoringScheduler.start()
    }
}