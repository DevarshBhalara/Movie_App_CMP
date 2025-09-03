package org.movie_app_cmp.project.ui.profile_screen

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

class PersonDetailViewModel(
    private val remoteMovieDataSource: KtorRemoteMovieDataSource,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val personId = savedStateHandle.get<String>("person_id") ?: error("Missing personId")

    private val _state = MutableStateFlow(PersonDetailState())
    var state = _state.asStateFlow()


    init {
        getPersonDetail()
        getPersonMovies()
    }

    private fun getPersonDetail() {

        viewModelScope.launch {
            remoteMovieDataSource.getPersonDetail(personId)
                .onSuccess { personDetailRemote ->
                    println("response func  $personDetailRemote")
                    _state.value = _state.value.copy(
                        isLoading = false,
                        personDetail = personDetailRemote,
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


    private fun getPersonMovies() {

        viewModelScope.launch {
            remoteMovieDataSource.getPersonMovies(personId)
                .onSuccess { personMoviesRemote ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            personMoviesRemote = personMoviesRemote,
                            error = null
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

    fun toggleBio() {
        _state.update {
            it.copy(
                isBioExpanded = !it.isBioExpanded
            )
        }
    }
}