package com.niktore.helox

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {
    private var taps = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val title = findViewById<TextView>(R.id.title)
        val counter = findViewById<TextView>(R.id.counter)
        val button = findViewById<Button>(R.id.action)

        title.text = getString(R.string.app_name)
        button.setOnClickListener {
            taps++
            counter.text = getString(R.string.tap_format, taps)
        }
    }
}
