package org.movie_app_cmp.project.ui.movie_review

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.movie_app_cmp.project.core.domain.onError
import org.movie_app_cmp.project.core.domain.onSuccess
import org.movie_app_cmp.project.core.network.KtorRemoteMovieDataSource
import org.movie_app_cmp.project.ui.navigation.Routes


class MovieReviewViewModel(
    private val remoteMovieDataSource: KtorRemoteMovieDataSource,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(MovieReviewState())
    var state = _state.asStateFlow()

    private val movieId: String =
        savedStateHandle.get<String>(Routes.MovieReview.MOVIE_ID) ?: error("Missing movieId")

    init {
        _state.update {
            it.copy(
                isLoading = true,
                page = 0,
                error = null
            )
        }
        getMovieReviews()
    }

    fun getMovieReviews() {

        viewModelScope.launch {
            remoteMovieDataSource.getMoviesReviews(movieId, _state.value.page + 1)
                .onSuccess { userReviews ->

                    _state.update {
                        println("ui reviews ${it.movieReviews}")
                        it.copy(
                            isLoading = false,
                            page = userReviews.page ?: 1,
                            totalPage = userReviews.totalPages ?: 1,
                            movieReviews = userReviews.results,
                            error = null
                        )
                    }.let {
                        println("ui review up ${state.value}")
                    }
                    println("MOvie review suc ${_state.value.movieReviews}")

                }
                .onError {
                    _state.update {
                        println("MOvie review $it")
                        it.copy(
                            isLoading = false,
                            error = it.error
                        )
                    }
                }
        }
    }

    fun toggleExpand(index: Int) {
        _state.update {
            it.copy(
                movieReviews = it.movieReviews?.mapIndexed { i, userReview ->
                    if (i == index) {
                        userReview.copy(isExpanded = !userReview.isExpanded)
                    } else {
                        userReview
                    }
                }
            )
        }
    }
}