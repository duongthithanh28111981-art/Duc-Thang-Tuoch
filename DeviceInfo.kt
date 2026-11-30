package com.ducthang.tuoch

import android.content.Context
import android.os.Build
import android.view.WindowManager

object DeviceInfo {

    fun getInfo(context: Context): String {

        val manager =
            context.getSystemService(Context.WINDOW_SERVICE)
                    as WindowManager

        val refreshRate = manager.defaultDisplay.refreshRate

        return """
            DEVICE INFORMATION

            Hãng: ${Build.MANUFACTURER}

            Thiết bị: ${Build.MODEL}

            Android: ${Build.VERSION.RELEASE}

            SDK: ${Build.VERSION.SDK_INT}

            Màn hình: ${refreshRate}Hz

            APP: DUC THANG TUOCH V1
        """.trimIndent()
    }
}
