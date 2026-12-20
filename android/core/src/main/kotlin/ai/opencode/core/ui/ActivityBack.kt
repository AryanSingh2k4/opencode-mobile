package ai.opencode.core.ui

import android.app.Activity
import android.os.Build
import android.window.OnBackInvokedCallback
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback

/**
 * Registers a Back handler on an activity, returning the function that removes it.
 *
 * Android 13+ (API 33) uses the platform's `OnBackInvokedDispatcher` at the given priority, so an
 * overlay outranks the app's own handlers. Android 12 has no such dispatcher, so the handler goes on
 * the activity's `OnBackPressedDispatcher` instead, where the most recently registered handler
 * runs first. That gives the same order for the app's nested overlays, minus the priority classes.
 */
object ActivityBack {
    fun register(activity: Activity, priority: Int, onBack: () -> Unit): () -> Unit {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val callback = OnBackInvokedCallback { onBack() }
            activity.onBackInvokedDispatcher.registerOnBackInvokedCallback(priority, callback)
            return { activity.onBackInvokedDispatcher.unregisterOnBackInvokedCallback(callback) }
        }
        val dispatcher = (activity as? ComponentActivity)?.onBackPressedDispatcher ?: return {}
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = onBack()
        }
        dispatcher.addCallback(callback)
        return { callback.remove() }
    }
}
