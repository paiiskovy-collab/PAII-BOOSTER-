
package com.paii.booster

import android.app.Activity
import android.app.ActivityManager
import android.os.Bundle
import android.os.Build
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

class MainActivity : Activity() {

    private lateinit var info: TextView
    private lateinit var shizukuStatus: TextView

    private fun makeText(text: String, size: Float = 16f): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.WHITE)
            setPadding(12, 12, 12, 12)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(10, 10, 15))
        }

        val title = makeText("PAII BOOSTER", 30f).apply {
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
        }

        val subtitle = makeText("GAMING DARK EDITION", 13f).apply {
            gravity = Gravity.CENTER
        }

        info = makeText("DEVICE INFORMATION")
        shizukuStatus = makeText("SHIZUKU: CHECKING...")

        val refresh = Button(this).apply {
            text = "REFRESH DASHBOARD"
            setOnClickListener { updateInfo() }
        }

        val check = Button(this).apply {
            text = "CHECK SHIZUKU"
            setOnClickListener { checkShizuku() }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(info)
        root.addView(shizukuStatus)
        root.addView(refresh)
        root.addView(check)

        setContentView(root)

        updateInfo()
        checkShizuku()
    }

    private fun updateInfo() {
        val manager = getSystemService(ACTIVITY_SERVICE)
                as ActivityManager

        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val total = memory.totalMem / (1024 * 1024)
        val available = memory.availMem / (1024 * 1024)
        val used = total - available

        val refreshRate = if (Build.VERSION.SDK_INT >= 30) {
            display?.refreshRate ?: 0f
        } else {
            @Suppress("DEPRECATION")
            windowManager.defaultDisplay.refreshRate
        }

        info.text = """
            DEVICE INFORMATION

            Device: ${Build.MANUFACTURER} ${Build.MODEL}

            Android: ${Build.VERSION.RELEASE}

            RAM Total: ${total} MB

            RAM Used: ${used} MB

            RAM Available: ${available} MB

            Display Refresh Rate: ${refreshRate} Hz

            FPS: Not measured
        """.trimIndent()
    }

    private fun checkShizuku() {
        try {
            if (Shizuku.pingBinder()) {
                shizukuStatus.text =
                    if (Shizuku.checkSelfPermission() ==
                        PackageManager.PERMISSION_GRANTED) {
                        "SHIZUKU: CONNECTED"
                    } else {
                        "SHIZUKU: PERMISSION REQUIRED"
                    }
            } else {
                shizukuStatus.text = "SHIZUKU: NOT RUNNING"
            }
        } catch (e: Exception) {
            shizukuStatus.text = "SHIZUKU: UNAVAILABLE"
        }
    }
}
