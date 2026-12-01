package android.reagent.tester.components

import android.reagent.designsystem.ReagentTheme
import android.reagent.tester.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview

// TODO: refactor
@Composable
fun EndpointTesterHeader(
    onMonitoringClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        IconButton(
            modifier = Modifier.align(Alignment.CenterStart),
            onClick = onMonitoringClick
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_monitoring),
                contentDescription = stringResource(R.string.open_monitoring)
            )
        }

        Text(
            modifier = Modifier.align(Alignment.Center),
            text = stringResource(R.string.endpoint_tester_title),
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EndpointTesterHeader_Preview() {
    ReagentTheme {
        EndpointTesterHeader(onMonitoringClick = {})
    }
}