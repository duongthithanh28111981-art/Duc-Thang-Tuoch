package com.ducthang.tuoch

import android.content.Context
import android.content.Intent
import android.net.Uri

object GameOptimizer {

    fun optimize(context: Context) {

        // Mở trang thông tin ứng dụng Free Fire Việt Nam
        val intent = context.packageManager
            .getLaunchIntentForPackage("com.garena.ffvn")

        if (intent != null) {
            // Không tự động mở game.
            // Người dùng có thể mở game riêng.
        }
    }
}
