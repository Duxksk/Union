package com.yourbrowser

import android.os.Bundle
import android.webkit.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {

    private val tabs = mutableListOf<BrowserTab>()
    private var currentTab = 0
    private val adblock = AdBlocker(this)
    private val downloader = Downloader(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        createNewTab("https://google.com")

        backBtn.setOnClickListener { getTab().webView.goBack() }
        forwardBtn.setOnClickListener { getTab().webView.goForward() }
        refreshBtn.setOnClickListener { getTab().webView.reload() }
        newTabBtn.setOnClickListener { createNewTab("https://google.com") }
        goBtn.setOnClickListener {
            val url = urlBox.text.toString()
            getTab().webView.loadUrl(url)
        }
    }

    private fun createNewTab(url: String) {
        val tab = BrowserTab(this, adblock, downloader)
        tabs.add(tab)
        currentTab = tabs.lastIndex
        container.removeAllViews()
        container.addView(tab.webView)
        tab.webView.loadUrl(url)
    }

    private fun getTab(): BrowserTab = tabs[currentTab]
}
