package org.movie_app_cmp.project.ui.home_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.movie_app_cmp.project.core.domain.onError
import org.movie_app_cmp.project.core.domain.onSuccess
import org.movie_app_cmp.project.core.network.KtorRemoteMovieDataSource

class HomeViewModel (
    private val remoteMovieDataSource: KtorRemoteMovieDataSource
) : ViewModel() {

    private val _state = MutableStateFlow(HomeScreenState())
    val state = _state.asStateFlow()

    init {
        getUpcomingMovies()
        getDiscoveredMovies()
        getPopularMovies()
        getTopRatedMovies()
        getAllGenres()
    }

    private fun getUpcomingMovies() {
        viewModelScope.launch {
            remoteMovieDataSource.getUpcomingMovies()
                .onSuccess { data ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = null,
                            upcomingMovies = data.results
                        )
                    }
                }
                .onError {
                    error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.name
                        )
                    }
                }
        }
    }


    private fun getDiscoveredMovies() {

        viewModelScope.launch {
            remoteMovieDataSource.getDiscoveredMovies()
                .onSuccess { response ->
                    println("Discover $response")
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = null,
                            discoveredMovies = response.results
                        )
                    }
                }
                .onError { error ->
                    println("Discover $error")
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.name
                        )
                    }
                }
        }
    }

//    fun getDiscoveredMoviesByGenres(genre: String) {
//
//        viewModelScope.launch {
//            remoteMovieDataSource.getDiscoveredMoviesByGenres(genre)
//        }
//
//        viewModelScope.launch {
//            homeRepository.getDiscoveredMovies(genre).collectLatest { resource ->
//
//                when (resource) {
//                    is Resource.Error -> {
//                        Log.e("api_data", "error")
//                        _state.update {
//                            it.copy(
//                                isLoading = false,
//                                error = resource.message
//                            )
//                        }
//                    }
//
//                    is Resource.Loading -> {
//
//                        Log.e("api_data", "loading")
//                        _state.update {
//                            it.copy(
//                                isLoading = true,
//                                error = null
//                            )
//                        }
//
//                    }
//
//                    is Resource.Success -> {
//                        Log.e("api_data", "suc ${resource.data?.results}")
//                        _state.update {
//                            it.copy(
//                                isLoading = false,
//                                error = null,
//                                discoveredMovies = resource.data?.results
//                            )
//                        }
//                    }
//                }
//
//            }
//        }
//    }

    private fun getPopularMovies() {

        viewModelScope.launch {
            remoteMovieDataSource.getPopularMovies()
                .onSuccess { response ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = null,
                            popularMovies = response.results
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.name
                        )
                    }
                }

        }
    }


    private fun getTopRatedMovies() {

        viewModelScope.launch {
            remoteMovieDataSource.getTopRatedMovies()
                .onSuccess { response ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = null,
                            topRatedMovies = response.results
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.name
                        )
                    }
                }
        }
    }


    private fun getAllGenres() {

        viewModelScope.launch {
            remoteMovieDataSource.getAllGenres()
                .onSuccess { response ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = null,
                            allGenres = response.genres
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.name
                        )
                    }
                }
        }

    }


}