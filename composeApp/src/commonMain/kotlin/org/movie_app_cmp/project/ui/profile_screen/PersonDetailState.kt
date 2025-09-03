package org.movie_app_cmp.project.ui.profile_screen

import org.movie_app_cmp.project.core.model.remote.PersonDetailRemote
import org.movie_app_cmp.project.core.model.remote.PersonMoviesRemote

data class PersonDetailState(
    var isLoading: Boolean = false,
    var error: String? = null,
    var personDetail: PersonDetailRemote? = null,
    var personMoviesRemote: PersonMoviesRemote? = null,
    var isBioExpanded: Boolean = false
)