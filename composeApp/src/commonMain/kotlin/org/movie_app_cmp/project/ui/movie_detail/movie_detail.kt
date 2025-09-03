package org.movie_app_cmp.project.ui.movie_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.movie_app_cmp.project.core.model.remote.CastCrewRemote
import org.movie_app_cmp.project.theme.md_theme_dark_outline

@Composable
fun MovieDetailScreen(
    viewModel: MovieDetailViewModel,
    onBackPress: () -> Unit,
    onRecommendedMovieClick: (String) -> Unit,
    onRecommendedMovieSeeAllClick: (String) -> Unit,
    onPersonClick: (String?, CastCrewRemote?) -> Unit,
    onReviewSeeAllClick: (String) -> Unit,
    onWatchVideoClick: (String) -> Unit
) {

    val state: MovieDetailState by viewModel.state.collectAsState()

    Scaffold (
        modifier = Modifier
            .background(Color.Black)
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .verticalScroll(rememberScrollState())
        ) {

            state.movieDetails?.let { movieDetail ->

                TopView(movieDetail = movieDetail, onWatchVideoClick =  {
                    onWatchVideoClick(movieDetail.id.toString())
                }, onBackPressed = {
                    onBackPress()
                })

                Spacer(modifier = Modifier.height(32.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = movieDetail.genres ?: "N/A",
                            textAlign = TextAlign.Center,
                            style = TextStyle(color = md_theme_dark_outline)
                        )

                        Text(
                            text = movieDetail.runtime ?: "N/A",
                            textAlign = TextAlign.Center,
                            style = TextStyle(color = md_theme_dark_outline)
                        )

                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = movieDetail.title ?: "N/A",
                        style = TextStyle(
                            fontSize = 18.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,

                            )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = movieDetail.overview ?: "N/A" ,
                        textAlign = TextAlign.Justify,
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.White,
                        )
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))

                state.movieCastAndCrew?.let {

                    CastCrewSection(
                        it,
                        modifier = Modifier
                            .fillMaxWidth()
                    )  { id ->

                        if(id == "see_all") {
                            onPersonClick(id, state.movieCastAndCrew)
                        } else {
                            onPersonClick(id,null)
                        }

                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Spoken Languages : " + movieDetail.languages,
                    style = TextStyle(
                        color = md_theme_dark_outline,
                        fontSize = 14.sp
                    ),
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Release Date : " + movieDetail.releaseDate,
                    style = TextStyle(
                        color = md_theme_dark_outline,
                        fontSize = 14.sp
                    ),
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                InfoView(movieDetail)

                Spacer(modifier = Modifier.height(8.dp))

                state.movieReviews?.let { reviews ->
                    UserReviewSection(reviews) {
                        onReviewSeeAllClick(viewModel.movieId)
                    }

                }

                state.recommendedMovies?.let { movies ->
                    RecommendedMoviesSection(movies, onSeeAllClick = {
                        onRecommendedMovieSeeAllClick("Recomonended Movies")
                    }, onClick =  {
                        onRecommendedMovieClick(it)
                    })
                }
            }
        }
    }
}



