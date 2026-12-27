package android.reagent.tester.components

import android.reagent.designsystem.ReagentTheme
import android.reagent.tester.R
import android.reagent.tester.components.buttons.RunRequestButton
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
internal fun EndpointRequestControls(
    url: String,
    isTesting: Boolean,
    onUrlChange: (String) -> Unit,
    onPasteFromClipboard: () -> Unit,
    onRunRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.endpoint_tester_description),
            textAlign = TextAlign.Center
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
    }
}

@Preview
@Composable
internal fun EndpointRequestControls_Preview() {
    ReagentTheme {
        EndpointRequestControls(
            url = "",
            isTesting = false,
            onUrlChange = {},
            onPasteFromClipboard = {},
            onRunRequest = {}
        )
    }
}