package com.ahr.cloneakun

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = WebViewClient()
        }

        val bar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        Presets.ALL.forEach { preset ->
            val btn = Button(this).apply {
                text = preset.name
                setOnClickListener { webView.loadUrl(preset.url) }
            }
            bar.addView(btn)
        }

        val scroll = HorizontalScrollView(this).apply { addView(bar) }
        root.addView(scroll)
        root.addView(webView, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        ))
        setContentView(root)
        webView.loadUrl(Presets.ALL.first().url)
    }
}
