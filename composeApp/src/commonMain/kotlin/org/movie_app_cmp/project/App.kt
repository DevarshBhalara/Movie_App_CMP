package org.movie_app_cmp.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.movie_app_cmp.project.ui.cast_crew_screen.CastCrewScreen
import org.movie_app_cmp.project.ui.cast_crew_screen.CastCrewViewModel
import org.movie_app_cmp.project.ui.home_screen.HomeScreen
import org.movie_app_cmp.project.ui.home_screen.HomeViewModel
import org.movie_app_cmp.project.ui.movie_detail.MovieDetailScreen
import org.movie_app_cmp.project.ui.movie_detail.MovieDetailViewModel
import org.movie_app_cmp.project.ui.movie_review.MovieReviewScreen
import org.movie_app_cmp.project.ui.movie_review.MovieReviewViewModel
import org.movie_app_cmp.project.ui.navigation.Routes
import org.movie_app_cmp.project.ui.profile_screen.PersonDetailScreen
import org.movie_app_cmp.project.ui.profile_screen.PersonDetailViewModel

@Composable
@Preview
fun App() {

    MaterialTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = Routes.HomeScreen.ROUTE
        ) {

            composable(route = Routes.HomeScreen.ROUTE) {
                val viewModel = it.sharedKoinViewModel<HomeViewModel>(navController)

                HomeScreen(
                    viewModel,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black),
                    onClick = { id ->
                        navController.navigate(Routes.MovieDetail.createRoute(id))
                    }, onGenreClick = { genreId ->
//                        Log.e(
//                            "genre_id_click",
//                            Routes.DiscoverMovieList.createRoute(genreId, "Genres Movies")
//                        )
//                        navController.navigate(
//                            Routes.DiscoverMovieList.createRoute(
//                                genreId,
//                                "Genres Movies"
//                            )
//                        )
                    }, onSeeDiscoverAllClick = {
//                        navController.navigate(
//                            Routes.DiscoverMovieList.createRoute(
//                                "",
//                                "Genres Movies"
//                            )
//                        )
                    }, onSearchClick = {
//                        navController.navigate(Routes.SearchMovie.createRoute("Search Movies"))
                    }
                )
            }

            composable(route = Routes.MovieDetail.ROUTE) {
                val movieId =
                    it.arguments?.getString(Routes.MovieDetail.MOVIE_ID) ?: ""

                println("movie id $movieId")

                val viewModel = it.sharedKoinViewModel<MovieDetailViewModel>(navController)

                MovieDetailScreen(
                    viewModel = viewModel,
                    onBackPress = {
                        navController.popBackStack()
                    },
                    onRecommendedMovieClick = { id ->
                        navController.navigate(Routes.MovieDetail.createRoute(id))
                    },
                    onReviewSeeAllClick = { id ->
                        navController.navigate(Routes.MovieReview.createRoute(id))
                    }, onPersonClick = { id, castCrewRemote ->

                        if(id == "see_all") {
                            castCrewRemote?.let {
                                navController.navigate(Routes.CastCrew.createRoute(it))
                            }
                        } else {
                            id?.let {
                                navController.navigate(Routes.PersonDetail.createRoute(it))
                            }
                        }


                    }, onWatchVideoClick = {

                    },
                    onRecommendedMovieSeeAllClick = {

                    }
                )
            }

            composable(route = Routes.PersonDetail.ROUTE) {
                val personId =
                    it.arguments?.getString(Routes.PersonDetail.PERSON_ID) ?: ""

                println("person id $personId")

                val viewModel = it.sharedKoinViewModel<PersonDetailViewModel>(navController)

                PersonDetailScreen(
                    viewModel = viewModel,
                    onBackPressed = {
                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = Routes.CastCrew.ROUTE
            ) {
                val viewModel = it.sharedKoinViewModel<CastCrewViewModel>(navController)

                CastCrewScreen(
                    viewModel = viewModel
                ) {
                    navController.popBackStack()
                }

            }

            composable(
                route = Routes.MovieReview.ROUTE
            ) {

                val viewModel  = it.sharedKoinViewModel<MovieReviewViewModel>(navController)

                MovieReviewScreen(
                    viewModel = viewModel,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )

            }

        }

    }

}

@Composable
private inline fun <reified T : ViewModel> NavBackStackEntry.sharedKoinViewModel(
    navController: NavController
): T {
    val navGraphRoute = destination.parent?.route ?: return koinViewModel<T>()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return koinViewModel(
        viewModelStoreOwner = parentEntry
    )

}