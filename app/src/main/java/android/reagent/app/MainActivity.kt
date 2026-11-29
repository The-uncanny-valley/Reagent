package android.reagent.app

import android.app.Notification
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import android.reagent.designsystem.ReagentTheme
import android.reagent.monitoring.NotificationPermissionHandler
import android.reagent.tester.EndpointTesterRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NotificationPermissionHandler()

            ReagentTheme {
                EndpointTesterRoute()
            }
        }
    }
}
