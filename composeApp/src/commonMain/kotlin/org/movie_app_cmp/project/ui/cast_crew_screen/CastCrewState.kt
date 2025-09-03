package org.movie_app_cmp.project.ui.cast_crew_screen

import org.movie_app_cmp.project.core.model.remote.Cast
import org.movie_app_cmp.project.core.model.remote.Crew

data class CastCrewState(
    var isCastExpanded: Boolean = false,
    var isCrewExpanded: Boolean = false,
    var cast: List<Cast>? = null,
    var crew: List<Crew>? = null,
)