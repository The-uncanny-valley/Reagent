package android.reagent.tester

import android.reagent.designsystem.Nero
import android.reagent.designsystem.ReagentTheme
import android.reagent.designsystem.SystemBarsStyle
import android.reagent.tester.components.EndpointRequestControls
import android.reagent.tester.components.EndpointRequestHistory
import android.reagent.tester.components.EndpointTesterHeader
import android.reagent.tester.components.RecentRequests
import android.reagent.tester.layout.EndpointTesterLayout
import android.reagent.tester.model.EndpointResultUiModel
import android.reagent.tester.state.EndpointTesterUiState
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val TesterPadding = 16.dp

@Composable
fun EndpointTesterScreen(
    state: EndpointTesterUiState,
    onUrlChange: (String) -> Unit,
    onRunRequest: () -> Unit,
    onRunRecentRequest: (String) -> Unit,
    onDeleteAll: () -> Unit,
    onDeleteResult: (Long) -> Unit,
    onPasteFromClipboard: () -> Unit,
    onMonitoring: () -> Unit
) {
    SystemBarsStyle(darkIcons = false)

    val recentEndpointListState = rememberLazyListState()
    val historyListState = rememberLazyListState()

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(state.history.firstOrNull()?.id) {
        if (state.history.isNotEmpty()) {
            historyListState.animateScrollToItem(0)
        }
    }

    LaunchedEffect(state.recentEndpoints.firstOrNull()) {
        if (state.recentEndpoints.isNotEmpty()) {
            recentEndpointListState.animateScrollToItem(0)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Nero
    ) {
        EndpointTesterLayout(
            modifier = Modifier.statusBarsPadding().padding(top = TesterPadding),
            header = {
                EndpointTesterHeader(
                    onMonitoringClick = onMonitoring,
                    onDeleteAllClick = onDeleteAll,
                    modifier = Modifier.padding(horizontal = TesterPadding)
                )
            },
            controls = {
                EndpointRequestControls(
                    url = state.url,
                    isTesting = state.isTesting,
                    onUrlChange = onUrlChange,
                    onPasteFromClipboard = onPasteFromClipboard,
                    onRunRequest = {
                        focusManager.clearFocus()
                        keyboardController?.hide()
                        onRunRequest()
                    },
                    modifier = Modifier.padding(horizontal = TesterPadding)
                )
            },
            recents = {
                RecentRequests(
                    recentEndpoints = state.recentEndpoints,
                    recentEndpointListState = recentEndpointListState,
                    onRunRecentRequest = onRunRecentRequest,
                    modifier = Modifier.padding(start = TesterPadding)
                )
            },
            history = {
                EndpointRequestHistory(
                    history = state.history,
                    listState = historyListState,
                    onDeleteResult = onDeleteResult,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = TesterPadding)
                )
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EndpointTesterScreenPreview() {
    ReagentTheme {
        EndpointTesterScreen(
            state = EndpointTesterUiState(
                url = "https://api.example.com/v1/status",
                recentEndpoints = listOf(
                    "https://api.example.com/v1",
                    "https://api.test.org/auth",
                    "localhost:8080/debug"
                ),
                history = listOf(
                    EndpointResultUiModel(
                        id = 1,
                        method = "GET",
                        url = "https://api.example.com/v1/users",
                        statusText = "200 OK",
                        durationMs = 150,
                        time = "10:30 AM",
                        isSuccessful = true,
                        body = "{\"status\":\"success\",\"data\":[]}"
                    ),
                    EndpointResultUiModel(
                        id = 2,
                        method = "POST",
                        url = "https://api.example.com/v1/login",
                        statusText = "401 Unauthorized",
                        durationMs = 80,
                        time = "10:35 AM",
                        isSuccessful = false,
                        body = "{\"error\":\"invalid_credentials\"}"
                    )
                )
            ),
            onUrlChange = {},
            onRunRequest = {},
            onRunRecentRequest = {},
            onDeleteAll = {},
            onDeleteResult = {},
            onPasteFromClipboard = {},
            onMonitoring = {}
        )
    }
}
