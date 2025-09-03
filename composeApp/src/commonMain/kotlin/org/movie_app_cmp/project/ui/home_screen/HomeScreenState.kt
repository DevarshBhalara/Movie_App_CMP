package org.movie_app_cmp.project.ui.home_screen

import org.movie_app_cmp.project.core.model.remote.Genre
import org.movie_app_cmp.project.core.model.remote.Result


data class HomeScreenState(
    var isLoading: Boolean = false,
    var upcomingMovies: List<Result>? = null,
    var discoveredMovies: List<Result>? = null,
    var popularMovies: List<Result>? = null,
    var topRatedMovies: List<Result>? = null,
    var allGenres: List<Genre>? = null,
    var error: String? = null
)