package org.movie_app_cmp.project.core.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import org.movie_app_cmp.project.core.data.safeCall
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

private const val BASE_URL = "https://api.themoviedb.org/3"


class KtorRemoteMovieDataSource(
    private val httpClient: HttpClient
): RemoteMovieDataSource {

    override suspend fun getUpcomingMovies(): Result<UpcomingMoviesRemote, DataError.Remote> {
        return safeCall<UpcomingMoviesRemote> {
            httpClient.get(
                "$BASE_URL/movie/upcoming"
            )
        }
    }

    override suspend fun getDiscoveredMovies(
        genreId: String,
        page: Int
    ): Result<CommonMovieResponse, DataError.Remote> {
        return safeCall<CommonMovieResponse> {
            httpClient.get(
                "$BASE_URL/discover/movie?with_genres=$genreId&page=$page"
            )
        }
    }

    override suspend fun getPopularMovies(): Result<CommonMovieResponse, DataError.Remote> {
        return safeCall<CommonMovieResponse> {
            httpClient.get(
                "$BASE_URL/movie/popular"
            )
        }
    }

    override suspend fun getTopRatedMovies(): Result<CommonMovieResponse, DataError.Remote> {
        return safeCall<CommonMovieResponse> {
            httpClient.get(
                "$BASE_URL/movie/top_rated"
            )
        }
    }

    override suspend fun getAllGenres(): Result<GenresRemote, DataError.Remote> {
        return safeCall<GenresRemote> {
            httpClient.get(
                "$BASE_URL/genre/movie/list"
            )
        }
    }

    override suspend fun getMovieDetails(movieId: String): Result<MovieDetailsRemote, DataError.Remote> {
        return safeCall<MovieDetailsRemote> {
            httpClient.get(
                "$BASE_URL/movie/$movieId"
            )
        }
    }

    override suspend fun getMoviesCastAndCrew(movieId: String): Result<CastCrewRemote, DataError.Remote> {
        return safeCall<CastCrewRemote> {
            httpClient.get(
                "$BASE_URL/movie/$movieId/credits"
            )
        }
    }

    override suspend fun getMoviesReviews(
        movieId: String,
        page: Int
    ): Result<UserReviewsRemote, DataError.Remote> {
        return safeCall<UserReviewsRemote> {
            httpClient.get(
                "$BASE_URL/movie/$movieId/reviews?page=$page"
            )
        }
    }

    override suspend fun getRecommendedMovies(
        movieId: String,
        page: Int
    ): Result<RecommendedMoviesRemote, DataError.Remote> {
        return safeCall<RecommendedMoviesRemote> {
            httpClient.get(
                "$BASE_URL/movie/$movieId/recommendations?page=$page"
            )
        }
    }

    override suspend fun getPersonDetail(personId: String): Result<PersonDetailRemote, DataError.Remote> {
        return safeCall<PersonDetailRemote> {
            httpClient.get(
                "$BASE_URL/person/$personId"
            )
        }
    }

    override suspend fun getPersonMovies(personId: String): Result<PersonMoviesRemote, DataError.Remote> {
        return safeCall<PersonMoviesRemote> {
            httpClient.get(
                "$BASE_URL/person/$personId/movie_credits"
            )
        }
    }

    override suspend fun getMovieReviews(
        movieId: String,
        page: Int
    ): Result<UserReviewsRemote, DataError.Remote> {
        return safeCall<UserReviewsRemote> {
            httpClient.get(
                "$BASE_URL/movie/$movieId/reviews?page=$page"
            )
        }
    }
}