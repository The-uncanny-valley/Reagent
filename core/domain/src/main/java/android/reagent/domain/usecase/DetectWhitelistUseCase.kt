package android.reagent.domain.usecase

import android.reagent.domain.RequestErrorType
import android.reagent.domain.model.EndpointTestResult
import android.reagent.domain.model.MonitoringState
import android.reagent.domain.repository.MonitoringRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class DetectWhitelistUseCase(
    private val repository: MonitoringRepository
) {

    suspend operator fun invoke(): MonitoringState = coroutineScope {
        val google = async { repository.probe(GOOGLE_URL) }
        val apple = async { repository.probe(APPLE_URL) }
        val dzen = async { repository.probe(DZEN_URL) }
        val rbc = async { repository.probe(RBC_URL) }

        detectState(
            restricted = listOf(google.await(), apple.await()),
            controls = listOf(dzen.await(), rbc.await())
        )
    }

    private fun detectState(
        restricted: List<EndpointTestResult>,
        controls: List<EndpointTestResult>
    ): MonitoringState {
        val results = restricted + controls

        if (results.any { it is EndpointTestResult.Cancelled }) {
            return MonitoringState.UNKNOWN
        }

        val reachable = restricted.count { it.isReachable() }
        val availableControls = controls.count { it.isReachable() }
        val connectionFailed = restricted.all { it.isConnectionFailed() }

        return when {
            reachable == 2 -> MonitoringState.UNRESTRICTED
            availableControls == 0 -> MonitoringState.UNAVAILABLE
            connectionFailed && availableControls == 2 -> MonitoringState.WHITE_LIST_ACTIVE
            connectionFailed -> MonitoringState.WHITELIST_SUSPECTED
            else -> MonitoringState.UNKNOWN
        }
    }

    private fun EndpointTestResult.isReachable(): Boolean =
        this is EndpointTestResult.HttpResponse

    private fun EndpointTestResult.isConnectionFailed(): Boolean =
        this is EndpointTestResult.Failure &&
                errorType in RESTRICTION_COMPATIBLE_ERRORS

    private companion object {
        const val GOOGLE_URL = "https://google.com"
        const val APPLE_URL = "https://apple.com"
        const val DZEN_URL = "https://dzen.ru"
        const val RBC_URL = "https://rbc.ru"

        val RESTRICTION_COMPATIBLE_ERRORS = setOf(
            RequestErrorType.CONNECTION_FAILED,
            RequestErrorType.CONNECT_TIMEOUT,
            RequestErrorType.IO_ERROR,
            RequestErrorType.CONNECTION_RESET,
            RequestErrorType.READ_TIMEOUT,
            RequestErrorType.TLS_HANDSHAKE_FAILED,
            RequestErrorType.CONNECTION_REFUSED
        )
    }
}