package org.movie_app_cmp.project.core.model.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.movie_app_cmp.project.ui.home_screen.models.Dates

@Serializable
data class RecommendedMoviesRemote(
    @SerialName("dates")
    val dates: Dates? = null,
    @SerialName("page")
    val page: Int?,
    @SerialName("results")
    val results: List<Result>,
    @SerialName("total_pages")
    val totalPages: Int?,
    @SerialName("total_results")
    val totalResults: Int?
)