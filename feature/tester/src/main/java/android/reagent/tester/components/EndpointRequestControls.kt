package android.reagent.tester.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun EndpointRequestControls(
    url: String,
    isTesting: Boolean,
    recentEndpoints: List<String>,
    recentEndpointListState: LazyListState,
    onUrlChange: (String) -> Unit,
    onPasteFromClipboard: () -> Unit,
    onRunRequest: () -> Unit,
    onRunRecentRequest: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Test any endpoint and see the response."
        )

        Spacer(Modifier.height(24.dp))

        EndpointInputField(
            value = url,
            onValueChange = onUrlChange,
            onPasteFromClipboard = onPasteFromClipboard
        )

        Spacer(Modifier.height(18.dp))

        RunRequestButton(
            loading = isTesting,
            onClick = onRunRequest
        )

        Spacer(Modifier.height(20.dp))

        RecentEndpointsRow(
            listState = recentEndpointListState,
            endpoints = recentEndpoints,
            onRunRecentRequest = onRunRecentRequest
        )
    }
}