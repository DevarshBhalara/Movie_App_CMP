package org.movie_app_cmp.project.ui.movie_detail

import org.movie_app_cmp.project.core.model.local.MovieDetailLocal
import org.movie_app_cmp.project.core.model.remote.CastCrewRemote
import org.movie_app_cmp.project.core.model.remote.RecommendedMoviesRemote
import org.movie_app_cmp.project.core.model.remote.UserReviewsRemote

data class MovieDetailState(
    var isLoading: Boolean = false,
    var movieDetails: MovieDetailLocal? = null,
    var movieCastAndCrew: CastCrewRemote? = null,
    var movieReviews: UserReviewsRemote? = null,
    var recommendedMovies: RecommendedMoviesRemote? = null,
    var error: String? = null
)