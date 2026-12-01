package android.reagent.designsystem

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.graphics.Color
import android.os.Build
import android.view.View
import android.view.Window
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.view.WindowCompat

/**
 * Parameter [restoreDarkIconsOnDispose] set to true restores dark icons on previous screen
 * **/
@Composable
fun SystemBarsStyle(
    darkIcons: Boolean,
    restoreDarkIconsOnDispose: Boolean? = null
) {
    val view = LocalView.current
    val window = view.findCurrentWindow() ?: return

    SideEffect {
        window.applySystemBarStyle(
            view = view,
            darkIcons = darkIcons
        )
    }

    DisposableEffect(window, view, restoreDarkIconsOnDispose) {
        onDispose {
            val restoreDarkIcons = restoreDarkIconsOnDispose ?: return@onDispose

            window.applySystemBarStyle(
                view = view,
                darkIcons = restoreDarkIcons
            )
        }
    }
}

@Suppress("DEPRECATION")
private fun Window.applySystemBarStyle(
    view: View,
    darkIcons: Boolean
) {
    val controller = WindowCompat.getInsetsController(this, view)

    controller.isAppearanceLightStatusBars = darkIcons
    controller.isAppearanceLightNavigationBars = darkIcons

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        isNavigationBarContrastEnforced = false
    }

    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
        navigationBarColor = Color.TRANSPARENT
    }
}

private fun View.findCurrentWindow(): Window? {
    findDialogWindowProvider()?.window?.let { dialogWindow ->
        return dialogWindow
    }

    return context.findActivity()?.window
}

fun View.findDialogWindowProvider(): DialogWindowProvider? {
    var current: View? = this

    while (current != null) {
        val provider = current as? DialogWindowProvider
        if (provider != null) return provider

        current = current.parent as? View
    }

    return null
}

/**
 * Traverses the [Context] hierarchy to find the nearest [Activity].
 * Returns null if the [Context] is not an [Activity] or does not wrap an [Activity].
 */
tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
