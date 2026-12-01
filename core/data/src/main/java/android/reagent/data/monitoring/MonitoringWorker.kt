package android.reagent.data.monitoring

import android.Manifest
import android.content.Context
import android.reagent.domain.usecase.DetectWhitelistUseCase
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class MonitoringWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val detectWhitelist: DetectWhitelistUseCase,
    private val preferences: MonitoringPreferences,
    private val notifier: MonitoringNotifier
) : CoroutineWorker(context, params) {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override suspend fun doWork(): Result {
        val current = detectWhitelist()
        val previous = preferences.updateState(current)

        Log.d(TAG, "Previous confirmed state: $previous")
        Log.d(TAG, "Current observed state: $current")

        notifier.notifyStateChanged(
            previous = previous,
            current = current
        )

        return Result.success()
    }

    private companion object {
        const val TAG = "MonitoringWorker"
    }
}