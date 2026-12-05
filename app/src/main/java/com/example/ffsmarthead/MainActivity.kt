package com.example.ffsmarthead

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 40, 24, 40)
            setBackgroundColor(Color.rgb(17, 17, 22))
        }

        val title = TextView(this).apply {
            text = "FF SMART HEAD PRO"
            textSize = 25f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "SMART PANEL: OFF"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(10, 35, 10, 35)
        }

        val toggle = Button(this).apply {
            text = "ACTIVATE PANEL"
            setOnClickListener {
                if (status.text.toString().contains("OFF")) {
                    status.text = "SMART PANEL: ON"
                    text = "DEACTIVATE PANEL"
                } else {
                    status.text = "SMART PANEL: OFF"
                    text = "ACTIVATE PANEL"
                }
            }
        }

        val info = TextView(this).apply {
            text = "Oppo A16e | Android 11\nOne-Tap Companion"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(toggle)
        layout.addView(info)

        setContentView(layout)
    }
}
