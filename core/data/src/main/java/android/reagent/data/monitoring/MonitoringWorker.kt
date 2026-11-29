package android.reagent.data.monitoring

import android.content.Context
import android.reagent.domain.usecase.DetectWhitelistUseCase
import android.util.Log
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
    private val preferences: MonitoringPreferences
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val current = detectWhitelist()
        val previous = preferences.updateState(current)

        Log.d(TAG, "Previous network state: $previous")
        Log.d(TAG, "Current network state: $current")

        if (previous != current) {
            Log.d(TAG, "Network state changed: $previous -> $current")
        }

        return Result.success()
    }

    private companion object {
        const val TAG = "MonitoringWorker"
    }
}