package android.reagent.tester.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun EndpointTesterPortraitLayout(
    header: @Composable () -> Unit,
    controls: @Composable () -> Unit,
    recents: @Composable () -> Unit,
    history: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        header()

        controls()

        recents()

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            history()
        }
    }
}