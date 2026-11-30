package android.reagent.monitoring

import android.reagent.domain.MonitoringScheduler
import android.reagent.domain.repository.MonitoringRepository
import android.reagent.monitoring.state.MonitoringUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MonitoringViewModel @Inject constructor(
    repository: MonitoringRepository,
    private val scheduler: MonitoringScheduler
) : ViewModel() {

    val uiState: StateFlow<MonitoringUiState> = combine(
        repository.observeStatus(),
        scheduler.observeEnabled(),
        scheduler.observeRunning()
    ) { status, enabled, running ->
        MonitoringUiState(
            state = status.state,
            lastCheckedAt = status.lastCheckedAt,
            isMonitoringEnabled = enabled,
            isChecking = running,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MonitoringUiState()
    )

    fun onMonitoringEnabledChange(enabled: Boolean) {
        if (enabled) {
            scheduler.start()
        } else {
            scheduler.stop()
        }
    }

    fun onCheckNowClicked() {
        scheduler.checkNow()
    }
}