package org.movie_app_cmp.project

import android.content.Context
import android.os.Build
import org.koin.java.KoinJavaComponent.inject
import org.movie_app_cmp.project.Platform

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

val context: Context by inject(Context::class.java)

