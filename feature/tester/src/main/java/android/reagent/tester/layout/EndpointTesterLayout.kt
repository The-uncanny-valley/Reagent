package android.reagent.tester.layout

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val TwoPaneMinWidth = 840.dp

@Composable
internal fun EndpointTesterLayout(
    header: @Composable () -> Unit,
    controls: @Composable () -> Unit,
    recents: @Composable () -> Unit,
    history: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier.fillMaxSize()
    ) {
        val useTwoPaneLayout = maxWidth >= TwoPaneMinWidth && maxWidth > maxHeight

        if (useTwoPaneLayout) {
            EndpointTesterLandscapeLayout(
                header = header,
                controls = controls,
                recents = recents,
                history = history
            )
        } else {
            EndpointTesterPortraitLayout(
                header = header,
                controls = controls,
                recents = recents,
                history = history
            )
        }
    }
}