package com.ducthang.tuoch

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(Color.rgb(12, 15, 27))
        }

        val title = TextView(this).apply {
            text = "DUC THANG TUOCH"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "GAME & TOUCH OPTIMIZER V1"
            textSize = 13f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "TRẠNG THÁI: SẴN SÀNG"
            textSize = 15f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
            setPadding(10, 30, 10, 30)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)

        addButton(layout, "🎮 TỐI ƯU GAME") {
            GameOptimizer.optimize(this)
            status.text = "ĐÃ KÍCH HOẠT TỐI ƯU GAME"
        }

        addButton(layout, "📱 TỐI ƯU CẢM ỨNG") {
            TouchOptimizer.optimize(this)
            status.text = "ĐÃ KÍCH HOẠT TỐI ƯU CẢM ỨNG"
        }

        addButton(layout, "🖥 TỐI ƯU MÀN HÌNH") {
            ScreenOptimizer.optimize(this)
            status.text = "ĐÃ KIỂM TRA MÀN HÌNH"
        }

        addButton(layout, "⚡ TỐI ƯU TOÀN DIỆN") {
            GameOptimizer.optimize(this)
            TouchOptimizer.optimize(this)
            ScreenOptimizer.optimize(this)
            status.text = "ĐÃ HOÀN TẤT KIỂM TRA TỐI ƯU"
        }

        addButton(layout, "📊 THÔNG TIN THIẾT BỊ") {
            status.text = DeviceInfo.getInfo(this)
        }

        addButton(layout, "🔄 LÀM MỚI") {
            status.text = "TRẠNG THÁI: SẴN SÀNG"
        }

        val scroll = ScrollView(this)
        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun addButton(
        layout: LinearLayout,
        text: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            this.text = text
            textSize = 15f
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(30, 90, 160))
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            65
        )

        params.setMargins(0, 12, 0, 5)
        layout.addView(button, params)
    }
}
