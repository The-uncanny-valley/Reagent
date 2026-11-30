package android.reagent.monitoring.components

import android.reagent.designsystem.Nero
import android.reagent.designsystem.Platinum
import android.reagent.designsystem.ReagentTheme
import android.reagent.domain.model.MonitoringState
import android.reagent.monitoring.mapper.displayName
import android.reagent.monitoring.mapper.formatTimestamp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MonitoringStatusCard(
    state: MonitoringState,
    lastCheckedAt: Long?,
    modifier: Modifier = Modifier
) {
    OutlinedCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.background(Platinum).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Network status",
                style = MaterialTheme.typography.labelLarge,
                color = Nero
            )

            Text(
                text = state.displayName(),
                style = MaterialTheme.typography.headlineSmall,
                color = Nero
            )

            HorizontalDivider()

            Text(
                text = "Last checked: ${formatTimestamp(lastCheckedAt)}",
                style = MaterialTheme.typography.bodySmall,
                color = Nero
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MonitoringStatusCard_Preview() {
    ReagentTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MonitoringState.entries.forEach { state ->
                MonitoringStatusCard(
                    state = state,
                    lastCheckedAt = System.currentTimeMillis()
                )
            }
        }
    }
}