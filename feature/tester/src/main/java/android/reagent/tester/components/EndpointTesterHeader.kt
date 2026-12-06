package android.reagent.tester.components

import android.reagent.designsystem.ReagentTheme
import android.reagent.tester.R
import android.reagent.tester.components.buttons.DeleteButton
import android.reagent.tester.components.buttons.MonitoringButton
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun EndpointTesterHeader(
    onMonitoringClick: () -> Unit,
    onDeleteAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        MonitoringButton(
            modifier = Modifier.align(Alignment.CenterStart),
            onClick = onMonitoringClick
        )

        Text(
            modifier = Modifier.align(Alignment.Center),
            text = stringResource(R.string.endpoint_tester_title),
            style = MaterialTheme.typography.titleMedium
        )

        DeleteButton(
            modifier = Modifier.align(Alignment.CenterEnd),
            onClick = onDeleteAllClick
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EndpointTesterHeader_Preview() {
    ReagentTheme {
        EndpointTesterHeader(
            onMonitoringClick = {},
            onDeleteAllClick = {}
        )
    }
}