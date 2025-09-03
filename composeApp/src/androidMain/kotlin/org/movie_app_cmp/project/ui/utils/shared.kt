package org.movie_app_cmp.project.ui.utils

import android.content.Intent
import android.content.res.Resources
import androidx.core.net.toUri
import org.movie_app_cmp.project.context

// In androidMain

// Android actual implementation
actual fun getScreenWidth(): Float {
    val configuration = Resources.getSystem().configuration
    return configuration.screenWidthDp.toFloat() // Returns screen width in dp
}

actual fun getScreenHeight(): Float {
    val configuration = Resources.getSystem().configuration
    return configuration.screenHeightDp.toFloat()
}

actual fun openBrowser(url: String, completionHandler: (Boolean) -> Unit) {
    try {
        val intent = Intent(
            Intent.ACTION_VIEW, url.toUri()
        ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
        context.startActivity(intent)
    } catch (e: Exception) {
        println(e.printStackTrace())
        completionHandler(false)
    }
}