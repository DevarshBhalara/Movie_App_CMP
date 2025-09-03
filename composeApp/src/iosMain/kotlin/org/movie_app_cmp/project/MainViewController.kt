package org.movie_app_cmp.project

import androidx.compose.ui.window.ComposeUIViewController
import org.movie_app_cmp.project.di.initKoin
import platform.UIKit.UIRectEdgeAll

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }.apply {
    edgesForExtendedLayout = UIRectEdgeAll
    extendedLayoutIncludesOpaqueBars = true
}