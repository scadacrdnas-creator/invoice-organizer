package com.invoiceorganizer.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

/**
 * Utility object for permission handling.
 */
object PermissionUtils {

    /**
     * Camera permission constant.
     */
    const val CAMERA_PERMISSION = Manifest.permission.CAMERA

    /**
     * Storage permission for Android 12 and below.
     */
    const val STORAGE_PERMISSION = Manifest.permission.READ_EXTERNAL_STORAGE

    /**
     * Permission request code for camera.
     */
    const val REQUEST_CAMERA_PERMISSION = 1001

    /**
     * Permission request code for storage.
     */
    const val REQUEST_STORAGE_PERMISSION = 1002

    /**
     * Check if camera permission is granted.
     */
    fun hasCameraPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            CAMERA_PERMISSION
        ) == PackageManager.PERMISSION_GRANTED
    }

    /**
     * Check if storage permission is granted (for Android 12 and below).
     */
    fun hasStoragePermission(context: Context): Boolean {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.Q ||
                ContextCompat.checkSelfPermission(
                    context,
                    STORAGE_PERMISSION
                ) == PackageManager.PERMISSION_GRANTED
    }

    /**
     * Get list of permissions that need to be requested.
     */
    fun getRequiredPermissions(context: Context): List<String> {
        val permissions = mutableListOf<String>()

        if (!hasCameraPermission(context)) {
            permissions.add(CAMERA_PERMISSION)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
            Build.VERSION.SDK_INT < Build.VERSION_CODES.Q &&
            !hasStoragePermission(context)) {
            permissions.add(STORAGE_PERMISSION)
        }

        return permissions
    }

    /**
     * Request camera permission.
     */
    fun requestCameraPermission(activity: android.app.Activity) {
        ActivityCompat.requestPermissions(
            activity,
            arrayOf(CAMERA_PERMISSION),
            REQUEST_CAMERA_PERMISSION
        )
    }

    /**
     * Request storage permission (for Android 12 and below).
     */
    fun requestStoragePermission(activity: android.app.Activity) {
        ActivityCompat.requestPermissions(
            activity,
            arrayOf(STORAGE_PERMISSION),
            REQUEST_STORAGE_PERMISSION
        )
    }

    /**
     * Check if all required permissions are granted.
     */
    fun hasAllPermissions(context: Context): Boolean {
        return hasCameraPermission(context) && hasStoragePermission(context)
    }
}
