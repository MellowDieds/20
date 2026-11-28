package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.preferences.UserPreferences
import com.example.service.EyeCareStateHolder

class EyeCareWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (widgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, widgetId)
        }
    }

    companion object {
        fun updateAppWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val views = RemoteViews(context.packageName, R.layout.widget_eye_care)
            val prefs = UserPreferences.getInstance(context)

            val isRunning = EyeCareStateHolder.isServiceRunning.value
            val isAlert = EyeCareStateHolder.isBreakAlertActive.value ||
                (!isRunning && prefs.isSavedAlertActive())
            val elapsed = if (isRunning) {
                EyeCareStateHolder.currentElapsedSeconds.value
            } else {
                prefs.getSavedElapsedSeconds()
            }
            val target = if (isRunning) {
                EyeCareStateHolder.targetDurationSeconds.value
            } else {
                prefs.getEffectiveTargetSeconds()
            }
            val remainingSeconds = maxOf(0, target - elapsed)
            val todayCount = maxOf(
                EyeCareStateHolder.todayCompletedCount.value,
                prefs.getTodayCompletedCount()
            )

            val statusText = when {
                isAlert -> "Mola zamanı geldi! (6m uzağa bakın)"
                !isRunning && !prefs.isServiceEnabled.value -> "Koruma servisi kapalı"
                else -> "Sonraki mola: ${EyeCareStateHolder.formatShortRemainingTime(remainingSeconds)}"
            }

            views.setTextViewText(R.id.widget_status, statusText)
            views.setTextViewText(R.id.widget_today_count, "Bugün: $todayCount mola")

            // Intent to open Main App
            val openAppIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val openAppPendingIntent = PendingIntent.getActivity(
                context,
                0,
                openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_container, openAppPendingIntent)

            // Intent to open Break Exercise immediately
            val breakIntent = Intent(context, MainActivity::class.java).apply {
                action = MainActivity.ACTION_OPEN_EXERCISE
                putExtra(MainActivity.EXTRA_OPEN_EXERCISE, true)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val breakPendingIntent = PendingIntent.getActivity(
                context,
                1,
                breakIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_action_btn, breakPendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }

        fun updateAllWidgets(context: Context) {
            try {
                val appWidgetManager = AppWidgetManager.getInstance(context)
                val ids = appWidgetManager.getAppWidgetIds(
                    ComponentName(context, EyeCareWidgetProvider::class.java)
                )
                if (ids.isNotEmpty()) {
                    for (id in ids) {
                        updateAppWidget(context, appWidgetManager, id)
                    }
                }
            } catch (_: Exception) {}
        }
    }
}
