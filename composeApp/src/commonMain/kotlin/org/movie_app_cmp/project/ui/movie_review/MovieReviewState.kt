package org.movie_app_cmp.project.ui.movie_review

import org.movie_app_cmp.project.core.model.remote.ResultUserReview

data class MovieReviewState(
    var isLoading: Boolean = false,
    var page: Int = 1,
    var totalPage: Int = 1,
    var movieReviews:  List<ResultUserReview>? = null,
    var error: String? = null
)