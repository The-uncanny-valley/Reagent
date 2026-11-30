package android.reagent.domain.model

data class MonitoringStatus(
    val state: MonitoringState = MonitoringState.UNKNOWN,
    val lastCheckedAt: Long? = null
)