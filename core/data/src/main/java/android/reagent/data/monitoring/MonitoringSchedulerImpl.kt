package android.reagent.data.monitoring

import android.reagent.domain.MonitoringScheduler
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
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

    override fun observeEnabled(): Flow<Boolean> =
        workManager
            .getWorkInfosForUniqueWorkFlow(PERIODIC_WORK_NAME)
            .map { workInfos ->
                workInfos.any() { !it.state.isFinished }
            }
            .distinctUntilChanged()

    override fun observeRunning(): Flow<Boolean> =
        combine(
            workManager.getWorkInfosForUniqueWorkFlow(PERIODIC_WORK_NAME),
            workManager.getWorkInfosForUniqueWorkFlow(IMMEDIATE_WORK_NAME)
        ) { periodic, immediate ->
            (periodic + immediate).any {
                it.state == WorkInfo.State.RUNNING
            }
        }.distinctUntilChanged()

    private companion object {
        const val PERIODIC_WORK_NAME = "whitelist_monitoring"
        const val IMMEDIATE_WORK_NAME = "whitelist_monitoring_now"
    }
}