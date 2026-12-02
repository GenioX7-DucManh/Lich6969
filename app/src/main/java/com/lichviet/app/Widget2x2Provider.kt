package com.lichviet.app

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.view.View
import android.widget.RemoteViews
import java.io.File

class Widget2x2Provider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        WidgetBitmapHelper.updateWidgets(context, appWidgetManager, appWidgetIds, Widget2x2Provider::class.java)
    }

    companion object {
        const val PNG_FILE = "widget_2x2.png"
    }
}


object WidgetBitmapHelper {
    fun updateWidgets(context: Context, mgr: AppWidgetManager, ids: IntArray, cls: Class<*>) {
        val fileName = when (cls) {
            Widget2x2Provider::class.java -> "widget_2x2.png"
            Widget4x2Provider::class.java -> "widget_4x2.png"
            else -> "widget_4x4.png"
        }
        val file = File(context.filesDir, fileName)
        val bmp = if (file.exists()) BitmapFactory.decodeFile(file.absolutePath) else null
        val launchIntent = Intent(context, MainActivity::class.java)
        val pi = PendingIntent.getActivity(
            context, 0, launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        ids.forEach { id ->
            val views = RemoteViews(context.packageName, R.layout.widget_bitmap)
            views.setOnClickPendingIntent(R.id.widgetRoot, pi)
            if (bmp != null) {
                views.setImageViewBitmap(R.id.widgetImageView, bmp)
                views.setViewVisibility(R.id.widgetPlaceholder, View.GONE)
            } else {
                views.setViewVisibility(R.id.widgetPlaceholder, View.VISIBLE)
            }
            mgr.updateAppWidget(id, views)
        }
    }
}

