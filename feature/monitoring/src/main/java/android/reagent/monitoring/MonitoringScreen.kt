package android.reagent.monitoring

import android.reagent.designsystem.Nero
import android.reagent.designsystem.Platinum
import android.reagent.designsystem.ReagentTheme
import android.reagent.designsystem.SystemBarsStyle
import android.reagent.domain.model.MonitoringState
import android.reagent.monitoring.components.MonitoringStatusCard
import android.reagent.monitoring.components.MonitoringSwitch
import android.reagent.monitoring.state.MonitoringUiState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MonitoringScreen(
    uiState: MonitoringUiState,
    onMonitoringEnabledChange: (Boolean) -> Unit,
    onCheckNowClicked: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    SystemBarsStyle(
        darkIcons = false
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Nero)
            .verticalScroll(rememberScrollState())
            .systemBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.monitoring_title),
            style = MaterialTheme.typography.titleMedium,
            color = Platinum
        )

        Spacer(modifier = Modifier.height(8.dp))

        MonitoringSwitch(
            checked = uiState.isMonitoringEnabled,
            onCheckedChange = onMonitoringEnabledChange,
            enabled = !uiState.isLoading
        )

        HorizontalDivider()

        MonitoringStatusCard(
            state = uiState.state,
            lastCheckedAt = uiState.lastCheckedAt
        )

        CheckNowButton(
            isChecking = uiState.isChecking,
            enabled = !uiState.isLoading,
            onClick = onCheckNowClicked
        )
    }
}

@Composable
private fun CheckNowButton(
    isChecking: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        enabled = enabled && !isChecking,
        colors = ButtonDefaults.buttonColors(
            disabledContainerColor = MaterialTheme.colorScheme.primary,
            disabledContentColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {
        if (isChecking) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Spacer(modifier = Modifier.width(8.dp))
        }

        Text(
            text = stringResource(
                if (isChecking) R.string.monitoring_checking
                else R.string.monitoring_check_now
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MonitoringScreen_Preview() {
    ReagentTheme {
        MonitoringScreen(
            uiState = MonitoringUiState(
                state = MonitoringState.UNRESTRICTED,
                isMonitoringEnabled = true,
                lastCheckedAt = System.currentTimeMillis(),
                isLoading = false
            ),
            onMonitoringEnabledChange = {},
            onCheckNowClicked = {},
            onBack = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MonitoringScreenRestricted_Preview() {
    ReagentTheme {
        MonitoringScreen(
            uiState = MonitoringUiState(
                state = MonitoringState.WHITE_LIST_ACTIVE,
                isMonitoringEnabled = true,
                lastCheckedAt = System.currentTimeMillis(),
                isLoading = false
            ),
            onMonitoringEnabledChange = {},
            onCheckNowClicked = {},
            onBack = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MonitoringScreenChecking_Preview() {
    ReagentTheme {
        MonitoringScreen(
            uiState = MonitoringUiState(
                isMonitoringEnabled = true,
                isChecking = true,
                isLoading = false
            ),
            onMonitoringEnabledChange = {},
            onCheckNowClicked = {},
            onBack = {}
        )
    }
}