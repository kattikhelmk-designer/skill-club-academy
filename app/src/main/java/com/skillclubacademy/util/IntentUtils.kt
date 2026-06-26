package com.skillclubacademy.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.net.toUri

object IntentUtils {
    fun openPhone(context: Context, phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, "tel:$phone".toUri())
        context.startActivity(intent)
    }

    fun openEmail(context: Context, email: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:$email".toUri()
        }
        context.startActivity(Intent.createChooser(intent, "Send email"))
    }

    fun openMaps(context: Context, query: String) {
        val uri = Uri.parse("geo:0,0?q=${Uri.encode(query)}")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        context.startActivity(Intent.createChooser(intent, "Open maps"))
    }

    fun openBrowser(context: Context, url: String) {
        val intent = Intent(Intent.ACTION_VIEW, url.toUri())
        context.startActivity(intent)
    }

    fun openWhatsApp(context: Context, url: String) {
        openBrowser(context, url)
    }
}
