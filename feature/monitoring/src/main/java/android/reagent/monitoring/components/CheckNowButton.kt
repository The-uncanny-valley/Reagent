package android.reagent.monitoring.components

import android.reagent.designsystem.ReagentTheme
import android.reagent.monitoring.R
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
internal fun CheckNowButton(
    isChecking: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    CheckNowButtonContainer(
        enabled = enabled,
        isChecking = isChecking,
        onClick = onClick
    ) {
        if (isChecking) {
            CheckNowIndicator()

            Spacer(modifier = Modifier.width(8.dp))
        }

        CheckNowButtonLabel(isChecking = isChecking)
    }
}

@Composable
private fun CheckNowButtonContainer(
    enabled: Boolean,
    isChecking: Boolean,
    onClick: () -> Unit,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        enabled = enabled && !isChecking,
        colors = ButtonDefaults.buttonColors(
            disabledContainerColor = MaterialTheme.colorScheme.primary,
            disabledContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        content = content
    )

}
@Composable
private fun CheckNowButtonLabel(
    isChecking: Boolean
) {
    Text(
        text = stringResource(
            if (isChecking) R.string.monitoring_checking
            else R.string.monitoring_check_now
        )
    )
}

@Composable
private fun CheckNowIndicator() {
    CircularProgressIndicator(
        modifier = Modifier.size(18.dp),
        strokeWidth = 2.dp,
        color = MaterialTheme.colorScheme.onPrimary
    )
}

@Preview
@Composable
private fun CheckNowButton_Preview() {
    ReagentTheme {
        CheckNowButton(
            isChecking = true,
            enabled = true,
            onClick = {}
        )
    }
}