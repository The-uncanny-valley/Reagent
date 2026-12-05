package android.reagent.monitoring.components

import android.reagent.designsystem.Nero
import android.reagent.designsystem.Platinum
import android.reagent.designsystem.ReagentTheme
import android.reagent.domain.model.MonitoringState
import android.reagent.monitoring.R
import android.reagent.monitoring.mapper.displayName
import android.reagent.monitoring.mapper.formatTimestamp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
                text = stringResource(R.string.monitoring_network_status)
                    .uppercase(),
                style = MaterialTheme.typography.labelLarge,
                color = Nero
            )

            Text(
                text = stringResource(state.displayName()),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = Nero
            )

            HorizontalDivider()

            Text(
                text = stringResource(
                    R.string.monitoring_network_last_checked,
                    formatTimestamp(lastCheckedAt) ?:
                    R.string.monitoring_never
                ),
                style = MaterialTheme.typography.bodySmall,
                color = Nero
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000)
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