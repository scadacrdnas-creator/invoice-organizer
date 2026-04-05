package com.invoiceorganizer.util

import android.app.Activity
import android.view.View
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar

/**
 * Utility class for managing user feedback (Toasts, Snackbars, Loading states).
 */
object FeedbackManager {

    /**
     * Show a short Toast message.
     */
    fun showShortToast(activity: Activity, message: String) {
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show()
    }

    /**
     * Show a long Toast message.
     */
    fun showLongToast(activity: Activity, message: String) {
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show()
    }

    /**
     * Show a Snackbar with optional action.
     */
    fun showSnackbar(
        view: View,
        message: String,
        actionLabel: String? = null,
        action: (() -> Unit)? = null
    ) {
        val snackbar = Snackbar.make(view, message, Snackbar.LENGTH_SHORT)
        
        actionLabel?.let { label ->
            action?.let { callback ->
                snackbar.setAction(label) { callback() }
            }
        }
        
        snackbar.show()
    }

    /**
     * Show a Snackbar with undo action.
     */
    fun showSnackbarWithUndo(
        view: View,
        message: String,
        onUndo: () -> Unit
    ) {
        Snackbar.make(view, message, Snackbar.LENGTH_LONG)
            .setAction("UNDO") { onUndo() }
            .show()
    }

    /**
     * Show loading overlay.
     */
    fun showLoadingOverlay(overlay: View) {
        overlay.visibility = View.VISIBLE
    }

    /**
     * Hide loading overlay.
     */
    fun hideLoadingOverlay(overlay: View) {
        overlay.visibility = View.GONE
    }

    /**
     * Enable/disable view with fade effect.
     */
    fun enableView(view: View, enabled: Boolean) {
        view.isEnabled = enabled
        view.alpha = if (enabled) 1.0f else 0.5f
    }
}
