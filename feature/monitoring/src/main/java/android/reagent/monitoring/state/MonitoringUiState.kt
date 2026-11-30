package android.reagent.monitoring.state

import android.reagent.domain.model.MonitoringState

data class MonitoringUiState(
    val state: MonitoringState = MonitoringState.UNKNOWN,
    val isMonitoringEnabled: Boolean = false,
    val isChecking: Boolean = false,
    val lastCheckedAt: Long? = null,
    val isLoading: Boolean = true
)