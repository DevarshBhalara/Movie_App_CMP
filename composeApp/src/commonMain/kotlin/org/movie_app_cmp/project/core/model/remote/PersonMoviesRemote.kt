package org.movie_app_cmp.project.core.model.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PersonMoviesRemote(
    @SerialName("cast")
    val cast: List<PersonMovieCast>?,
    @SerialName("crew")
    val crew: List<PersonMovieCrew>?,
    @SerialName("id")
    val id: Int?
)