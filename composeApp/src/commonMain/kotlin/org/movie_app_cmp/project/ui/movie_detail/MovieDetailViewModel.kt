package org.movie_app_cmp.project.ui.movie_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.movie_app_cmp.project.core.domain.onError
import org.movie_app_cmp.project.core.domain.onSuccess
import org.movie_app_cmp.project.core.network.KtorRemoteMovieDataSource

class MovieDetailViewModel(
    private val remoteMovieDataSource: KtorRemoteMovieDataSource,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(MovieDetailState())
    var state = _state.asStateFlow()

    val movieId: String =
        savedStateHandle.get<String>("movie_id") ?: error("Missing movieId")


    init {
        getMovieDetail(movieId)
        getMovieCastAndCrew(movieId)
        getMovieReviews(movieId)
        getRecommendedMovies(movieId)
    }

    private fun getMovieDetail(movieId: String) {
        viewModelScope.launch {
            remoteMovieDataSource.getMovieDetails(movieId)
                .onSuccess { movieDetailsRemote ->

                    _state.value = _state.value.copy(
                        isLoading = false,
                        movieDetails = movieDetailsRemote.toLocal(),
                        error = null
                    )

                }
                .onError { error ->

                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.name
                    )

                }
        }
    }

    private fun getMovieCastAndCrew(movieId: String) {

        viewModelScope.launch {

            remoteMovieDataSource.getMoviesCastAndCrew(movieId)
                .onSuccess {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        movieCastAndCrew = it,
                        error = null
                    )
                }
                .onError {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = it.name
                    )
                }
        }
    }

    private fun getMovieReviews(movieId: String) {

        viewModelScope.launch {
            remoteMovieDataSource.getMoviesReviews(movieId)
                .onSuccess {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        movieReviews = it,
                        error = null
                    )
                }
                .onError {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = it.name
                    )
                }
        }
    }


    private fun getRecommendedMovies(movieId: String) {

        viewModelScope.launch {
            remoteMovieDataSource.getRecommendedMovies(movieId, 1)
                .onSuccess {
                    println("recommend $it")
                    _state.value = _state.value.copy(
                        isLoading = false,
                        recommendedMovies = it,
                        error = null
                    )
                }
                .onError {
                    println("recommend error $it")
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = it.name
                    )
                }
        }
    }


}