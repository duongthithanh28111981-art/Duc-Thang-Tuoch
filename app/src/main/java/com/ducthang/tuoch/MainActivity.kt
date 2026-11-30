package com.ducthang.tuoch

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(25, 35, 25, 25)
            setBackgroundColor(Color.rgb(10, 15, 30))
        }

        val title = TextView(this).apply {
            text = "DUC THANG TUOCH"
            textSize = 27f
            gravity = Gravity.CENTER
            setTextColor(Color.CYAN)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "GAME & TOUCH OPTIMIZER V1"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        status = TextView(this).apply {
            text = "● SYSTEM READY"
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(Color.GREEN)
            setPadding(10, 30, 10, 30)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)

        addButton(layout, "🎮 TỐI ƯU GAME") {
            GameOptimizer.optimize(this)
        }

        addButton(layout, "📱 TỐI ƯU CẢM ỨNG") {
            TouchOptimizer.optimize(this)
        }

        addButton(layout, "🖥 TỐI ƯU MÀN HÌNH") {
            ScreenOptimizer.optimize(this)
        }

        addButton(layout, "⚡ TỐI ƯU TOÀN DIỆN") {
            GameOptimizer.optimize(this)
            TouchOptimizer.optimize(this)
            ScreenOptimizer.optimize(this)
        }

        addButton(layout, "📊 THÔNG TIN THIẾT BỊ") {
            status.text = DeviceInfo.getInfo(this)
        }

        val scroll = ScrollView(this)
        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun addButton(
        layout: LinearLayout,
        name: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = name
            textSize = 15f
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(20, 100, 180))

            setOnClickListener {
                action()
                status.text = "● ĐÃ THỰC HIỆN YÊU CẦU"
            }
        }

        val params = LinearLayout.LayoutParams(
            -1, 65
        )

        params.setMargins(0, 12, 0, 5)
        layout.addView(button, params)
    }
}
