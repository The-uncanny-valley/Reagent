package android.reagent.monitoring.navigation

import android.reagent.monitoring.MonitoringScreen
import android.reagent.monitoring.MonitoringViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MonitoringRoute(
    onBack: () -> Unit,
    viewModel: MonitoringViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MonitoringScreen(
        uiState = uiState,
        onMonitoringEnabledChange = viewModel::onMonitoringEnabledChange,
        onCheckNowClicked = viewModel::onCheckNowClicked,
        onBack = onBack
    )
}