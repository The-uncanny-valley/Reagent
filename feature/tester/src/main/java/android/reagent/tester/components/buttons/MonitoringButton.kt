package android.reagent.tester.components.buttons

import android.reagent.designsystem.ReagentTheme
import android.reagent.tester.R
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
internal fun MonitoringButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    IconButton(
        modifier = modifier.size(48.dp),
        onClick = onClick
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_monitoring),
            contentDescription = stringResource(R.string.open_monitoring)
        )
    }
}

@Preview
@Composable
private fun MonitoringButton_Preview() {
    ReagentTheme {
        MonitoringButton(
            onClick = {}
        )
    }
}