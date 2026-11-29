package android.reagent.data.monitoring

import android.reagent.domain.MonitoringScheduler
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class MonitoringSchedulerImpl @Inject constructor(
    private val workManager: WorkManager
) : MonitoringScheduler {

    override fun start() {
        val request = PeriodicWorkRequestBuilder<MonitoringWorker>(
            15, TimeUnit.MINUTES
        ).build()

        workManager.enqueueUniquePeriodicWork(
            PERIODIC_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    override fun stop() {
        workManager.cancelUniqueWork(PERIODIC_WORK_NAME)
        workManager.cancelUniqueWork(IMMEDIATE_WORK_NAME)
    }

    override fun checkNow() {
        val request =
            OneTimeWorkRequestBuilder<MonitoringWorker>().build()

        workManager.enqueueUniqueWork(
            IMMEDIATE_WORK_NAME,
            ExistingWorkPolicy.KEEP,
            request
        )
    }

    private companion object {
        const val PERIODIC_WORK_NAME = "whitelist_monitoring"
        const val IMMEDIATE_WORK_NAME = "whitelist_monitoring_now"
    }
}