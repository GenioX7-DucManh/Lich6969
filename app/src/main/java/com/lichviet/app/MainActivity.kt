package com.lichviet.app

import android.annotation.SuppressLint
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.util.Base64
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        webView = WebView(this)
        setContentView(webView)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = true
            cacheMode = WebSettings.LOAD_DEFAULT
        }
        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()
        webView.addJavascriptInterface(WidgetBridge(this), "AndroidWidgetBridge")
        webView.loadUrl("file:///android_asset/index.html")
    }

    override fun onBackPressed() {
        if (this::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    class WidgetBridge(private val context: Context) {
        @JavascriptInterface
        fun saveWidgets(b64_2x2: String, b64_4x2: String, b64_4x4: String) {
            writePng("widget_2x2.png", b64_2x2)
            writePng("widget_4x2.png", b64_4x2)
            writePng("widget_4x4.png", b64_4x4)
            updateAllWidgets()
        }

        private fun writePng(fileName: String, dataUrl: String) {
            try {
                val clean = dataUrl.substringAfter("base64,", dataUrl)
                val bytes = Base64.decode(clean, Base64.DEFAULT)
                File(context.filesDir, fileName).writeBytes(bytes)
            } catch (_: Exception) {}
        }

        private fun updateAllWidgets() {
            val mgr = AppWidgetManager.getInstance(context)
            listOf(
                Widget2x2Provider::class.java,
                Widget4x2Provider::class.java,
                Widget4x4Provider::class.java
            ).forEach { cls ->
                val ids = mgr.getAppWidgetIds(ComponentName(context, cls))
                if (ids.isNotEmpty()) {
                    WidgetBitmapHelper.updateWidgets(context, mgr, ids, cls)
                }
            }
        }
    }
}
