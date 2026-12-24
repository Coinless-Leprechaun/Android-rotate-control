package com.example.rotatecontrol

import android.content.Context
import android.provider.Settings

object RotationMode {
    const val AUTO = "auto"
    const val PORTRAIT = "portrait"
    const val LANDSCAPE = "landscape"
    const val PENDING = "pending_rotation_mode"

    fun apply(context: Context, mode: String): Boolean {
        if (!Settings.System.canWrite(context)) return false
        return try {
            when (mode) {
                AUTO -> Settings.System.putInt(context.contentResolver, Settings.System.ACCELEROMETER_ROTATION, 1)
                PORTRAIT -> {
                    Settings.System.putInt(context.contentResolver, Settings.System.ACCELEROMETER_ROTATION, 0)
                    Settings.System.putInt(context.contentResolver, Settings.System.USER_ROTATION, 0)
                }
                LANDSCAPE -> {
                    Settings.System.putInt(context.contentResolver, Settings.System.ACCELEROMETER_ROTATION, 0)
                    Settings.System.putInt(context.contentResolver, Settings.System.USER_ROTATION, 1)
                }
                else -> false
            }
        } catch (_: Exception) { false }
    }

    fun label(mode: String) = when (mode) {
        AUTO -> "Otomatik döndürme açık"
        PORTRAIT -> "Dikey ekran sabitlendi"
        LANDSCAPE -> "Yatay ekran sabitlendi"
        else -> "Bir mod seç"
    }
}
