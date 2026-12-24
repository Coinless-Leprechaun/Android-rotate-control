
package com.example.rotatecontrol

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.widget.RemoteViews

class RotationWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { updateOne(context, manager, it) }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_SET_MODE) {
            val mode = intent.getStringExtra(EXTRA_MODE) ?: return
            if (!Settings.System.canWrite(context)) {
                context.getSharedPreferences("rotate", Context.MODE_PRIVATE)
                    .edit().putString(RotationMode.PENDING, mode).apply()
                val open = Intent(context, MainActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(open)
            } else {
                RotationMode.apply(context, mode)
                refreshAll(context)
            }
        }
    }

    private fun updateOne(context: Context, manager: AppWidgetManager, id: Int) {
        val views = RemoteViews(context.packageName, R.layout.rotation_widget)

        views.setOnClickPendingIntent(
            R.id.widgetPortrait,
            pending(context, RotationMode.PORTRAIT, 2)
        )

        views.setOnClickPendingIntent(
            R.id.widgetLandscape,
            pending(context, RotationMode.LANDSCAPE, 3)
        )

        manager.updateAppWidget(id, views)
    }

    private fun pending(context: Context, mode: String, request: Int): PendingIntent {
        val intent = Intent(context, RotationWidget::class.java)
            .setAction(ACTION_SET_MODE)
            .putExtra(EXTRA_MODE, mode)

        return PendingIntent.getBroadcast(
            context,
            request,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    companion object {
        private const val ACTION_SET_MODE = "com.example.rotatecontrol.SET_MODE"
        private const val EXTRA_MODE = "mode"

        fun refreshAll(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(
                ComponentName(context, RotationWidget::class.java)
            )
            RotationWidget().onUpdate(context, manager, ids)
        }
    }
}

