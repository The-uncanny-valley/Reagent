package android.reagent.tester.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal fun RecentRequests(
    recentEndpoints: List<String>,
    recentEndpointListState: LazyListState,
    onRunRecentRequest: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        if (!recentEndpoints.isEmpty()) {
            RecentEndpointsRow(
                listState = recentEndpointListState,
                endpoints = recentEndpoints,
                onRunRecentRequest = onRunRecentRequest
            )
        }
    }
}
