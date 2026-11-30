package com.ducthang.tuoch

import android.content.Context
import android.view.WindowManager

object ScreenOptimizer {

    fun optimize(context: Context) {

        val windowManager =
            context.getSystemService(Context.WINDOW_SERVICE)
                    as WindowManager

        val display = windowManager.defaultDisplay
        val refreshRate = display.refreshRate

        android.util.Log.d(
            "DUC_THANG",
            "Refresh rate: $refreshRate Hz"
        )
    }
}
