package android.reagent.tester.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val ControlsWidth = 360.dp
private val PaneSpacing = 24.dp

@Composable
internal fun EndpointTesterLandscapeLayout(
    header: @Composable () -> Unit,
    controls: @Composable () -> Unit,
    history: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        header()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(PaneSpacing)
        ) {
            Box(
                modifier = Modifier
                    .width(ControlsWidth)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState())
            ) {
                controls()
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                history()
            }
        }
    }
}