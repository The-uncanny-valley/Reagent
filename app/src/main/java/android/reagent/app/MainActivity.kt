package android.reagent.app

import android.os.Bundle
import android.reagent.app.navigation.ReagentNavHost
import android.reagent.designsystem.ReagentTheme
import android.reagent.monitoring.permission.NotificationPermissionHandler
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NotificationPermissionHandler()

            ReagentTheme {
                ReagentNavHost()
            }
        }
    }
}
