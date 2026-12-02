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

class Widget4x4Provider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        WidgetBitmapHelper.updateWidgets(context, appWidgetManager, appWidgetIds, Widget4x4Provider::class.java)
    }

    companion object {
        const val PNG_FILE = "widget_4x4.png"
    }
}


