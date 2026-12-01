package android.reagent.app.navigation

import android.reagent.monitoring.navigation.MonitoringRoute
import android.reagent.tester.EndpointTesterRoute
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
internal fun ReagentNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destination.Tester
    ) {
        composable<Destination.Tester> {
            EndpointTesterRoute(
                onMonitoringClick = {
                    navController.navigate(Destination.Monitoring) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<Destination.Monitoring> {
            MonitoringRoute(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}