package org.movie_app_cmp.project.ui.cast_crew_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.movie_app_cmp.project.ui.navigation.Routes

class CastCrewViewModel (
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val json = savedStateHandle.get<String>(Routes.CastCrew.CAST_CREW).let {
        if (it != null) {
            return@let Routes.CastCrew.decodeRoute(it)
        } else {
            null
        }
    }

    private val _state = MutableStateFlow(CastCrewState())
    var state = _state.asStateFlow()


    init {

        println("cast_crew $json")

        _state.update {
            it.copy(
                isCastExpanded = true,
                cast = json?.cast,
                crew = json?.crew,
                isCrewExpanded = true
            )
        }

    }

}