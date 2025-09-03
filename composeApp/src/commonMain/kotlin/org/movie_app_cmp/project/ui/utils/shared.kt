package org.movie_app_cmp.project.ui.utils

import kotlinx.coroutines.CompletionHandler


expect fun getScreenWidth(): Float

expect fun getScreenHeight(): Float

expect fun openBrowser(url: String, completionHandler: (Boolean) -> Unit = {})