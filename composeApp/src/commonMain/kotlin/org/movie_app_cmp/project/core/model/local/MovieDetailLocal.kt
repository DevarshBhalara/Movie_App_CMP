package org.movie_app_cmp.project.core.model.local

import org.movie_app_cmp.project.core.model.remote.ProductionCompany
import org.movie_app_cmp.project.core.model.remote.ProductionCountry
import org.movie_app_cmp.project.core.model.remote.SpokenLanguage


data class MovieDetailLocal(
    val adult: Boolean?,
    val backdropPath: String?,
    val budget: Int?,
    val genres: String?,
    val homepage: String?,
    val id: Int?,
    val imdbId: String?,
    val originCountry: List<String>?,
    val originalLanguage: String?,
    val originalTitle: String?,
    val overview: String?,
    val popularity: Double?,
    val posterPath: String?,
    val productionCompanies: List<ProductionCompany>?,
    val productionCountries: List<ProductionCountry>?,
    val releaseDate: String?,
    val revenue: Int?,
    val runtime: String?,
    val spokenLanguages: List<SpokenLanguage>?,
    val languages: String,
    val status: String?,
    val tagline: String?,
    val title: String?,
    val video: Boolean?,
    val voteAverage: Double?,
    val voteCount: Int?
)