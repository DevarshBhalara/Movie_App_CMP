package org.movie_app_cmp.project.core.network

import org.movie_app_cmp.project.core.domain.DataError
import org.movie_app_cmp.project.core.domain.Result
import org.movie_app_cmp.project.core.model.remote.CastCrewRemote
import org.movie_app_cmp.project.core.model.remote.CommonMovieResponse
import org.movie_app_cmp.project.core.model.remote.GenresRemote
import org.movie_app_cmp.project.core.model.remote.MovieDetailsRemote
import org.movie_app_cmp.project.core.model.remote.PersonDetailRemote
import org.movie_app_cmp.project.core.model.remote.PersonMoviesRemote
import org.movie_app_cmp.project.core.model.remote.RecommendedMoviesRemote
import org.movie_app_cmp.project.core.model.remote.UserReviewsRemote
import org.movie_app_cmp.project.ui.home_screen.models.UpcomingMoviesRemote

interface RemoteMovieDataSource {

    suspend fun getUpcomingMovies(): Result<UpcomingMoviesRemote, DataError.Remote>

    suspend fun getDiscoveredMovies(genreId: String = "", page: Int = 1): Result<CommonMovieResponse, DataError.Remote>

    suspend fun getPopularMovies(): Result<CommonMovieResponse, DataError.Remote>

    suspend fun getTopRatedMovies(): Result<CommonMovieResponse, DataError.Remote>

    suspend fun getAllGenres(): Result<GenresRemote, DataError.Remote>

    suspend fun getMovieDetails(movieId: String): Result<MovieDetailsRemote, DataError.Remote>

    suspend fun getMoviesCastAndCrew(movieId: String): Result<CastCrewRemote, DataError.Remote>

    suspend fun getMoviesReviews(movieId: String, page: Int = 1): Result<UserReviewsRemote, DataError.Remote>

    suspend fun getRecommendedMovies(
         movieId: String,
         page: Int = 1
    ): Result<RecommendedMoviesRemote, DataError.Remote>

    suspend fun getPersonDetail(personId: String): Result<PersonDetailRemote, DataError.Remote>

    suspend fun getPersonMovies(personId: String): Result<PersonMoviesRemote, DataError.Remote>

//    @GET("movie/{movieId}/reviews")
//    suspend fun getMovieReviews(@Path("movieId") movieId: String, @Query("page") page: Int = 1): Response<UserReviewsRemote>

    suspend fun getMovieReviews(movieId: String, page: Int = 1): Result<UserReviewsRemote, DataError.Remote>
}