package org.movie_app_cmp.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform