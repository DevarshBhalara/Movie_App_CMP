package org.movie_app_cmp.project.ui.navigation

import io.ktor.http.decodeURLQueryComponent
import io.ktor.http.encodeURLParameter
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.movie_app_cmp.project.core.model.remote.CastCrewRemote

sealed interface Routes {

    data object HomeScreen: Routes {
        const val ROUTE = "home_screen"
    }

    data object MovieDetail: Routes {
        const val MOVIE_ID = "movie_id"
        const val ROUTE = "movie_detail/{$MOVIE_ID}"
        fun createRoute(movieId: String): String {
            return "movie_detail/$movieId"
        }
    }

    data object PersonDetail: Routes {
        const val PERSON_ID = "person_id"
        const val ROUTE = "person_details/{$PERSON_ID}"

        fun createRoute(personId: String): String {
            return "person_details/$personId"
        }
    }


    data object CastCrew : Routes {
        const val CAST_CREW = "cast_crew"
        const val ROUTE = "cast_crew/{$CAST_CREW}"


        fun createRoute(castCrew: CastCrewRemote): String {
            val json = Json.encodeToString(castCrew)
            val encodedJson = json.encodeURLParameter() // CMP safe
            return "cast_crew/$encodedJson"
        }

        fun decodeRoute(encodedRoute: String): CastCrewRemote {
            val decodedJson = encodedRoute.decodeURLQueryComponent()
            return Json.decodeFromString(decodedJson)
        }

    }

    data object MovieReview: Routes {
        const val MOVIE_ID = "movie_id"
        const val ROUTE = "movie_review/{$MOVIE_ID}"

        fun createRoute(movieId: String): String {
            return "movie_review/$movieId"
        }
    }

}