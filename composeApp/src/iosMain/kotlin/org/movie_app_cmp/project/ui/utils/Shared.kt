package org.movie_app_cmp.project.ui.utils

// In iosMain
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreGraphics.CGRectGetHeight
import platform.UIKit.UIScreen
import platform.CoreGraphics.CGRectGetWidth
import platform.Foundation.NSURL
import platform.UIKit.UIApplication

@OptIn(ExperimentalForeignApi::class)
actual fun getScreenWidth(): Float {
    val bounds = UIScreen.mainScreen.bounds
    return CGRectGetWidth(bounds).toFloat()
}

@OptIn(ExperimentalForeignApi::class)
actual fun getScreenHeight(): Float {
    val bounds = UIScreen.mainScreen.bounds
    return CGRectGetHeight(bounds).toFloat()
}

actual fun openBrowser(url: String, completionHandler: (Boolean) -> Unit) {
    NSURL.URLWithString(url)?.let {
        UIApplication.sharedApplication.openURL(
            url = it,
            options = emptyMap<Any?, Any>(),
            completionHandler = completionHandler
        )
    }
}