
package com.paii.booster

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import rikka.shizuku.Shizuku

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(10, 10, 15))
        }

        val title = TextView(this).apply {
            text = "PAII BOOSTER"
            textSize = 30f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "SHIZUKU: CHECKING..."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 35)
        }

        val button = Button(this).apply {
            text = "CHECK SHIZUKU"
            setOnClickListener {
                checkShizuku()
            }
        }

        root.addView(title)
        root.addView(status)
        root.addView(button)

        setContentView(root)
        checkShizuku()
    }

    private fun checkShizuku() {
        try {
            if (Shizuku.pingBinder()) {
                status.text = if (
                    Shizuku.checkSelfPermission() ==
                    android.content.pm.PackageManager.PERMISSION_GRANTED
                ) {
                    "SHIZUKU: CONNECTED"
                } else {
                    "SHIZUKU: PERMISSION REQUIRED"
                }
            } else {
                status.text = "SHIZUKU: NOT RUNNING"
            }
        } catch (e: Exception) {
            status.text = "SHIZUKU: UNAVAILABLE"
        }
    }
}
