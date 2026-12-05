package android.reagent.tester.components

import android.reagent.tester.model.EndpointResultUiModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun EndpointRequestHistory(
    history: List<EndpointResultUiModel>,
    listState: LazyListState,
    onDeleteResult: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        state = listState,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = history,
            key = { it.id },
            contentType = { "endpoint_result" }
        ) { result ->
            SwipeToDeleteResultItem(
                result = result,
                onDelete = {
                    onDeleteResult(result.id)
                }
            )
        }
    }
}