package com.ducthang.tuoch

import android.content.Context
import android.provider.Settings

object TouchOptimizer {

    fun optimize(context: Context) {

        // Kiểm tra trạng thái thời gian chạm giữ.
        // Không tự ý thay đổi thiết lập hệ thống.

        val value = Settings.Secure.getLong(
            context.contentResolver,
            "long_press_timeout",
            500L
        )
    }
}
