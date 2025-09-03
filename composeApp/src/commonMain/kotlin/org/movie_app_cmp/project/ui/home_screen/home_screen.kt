package org.movie_app_cmp.project.ui.home_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.movie_app_cmp.project.theme.md_theme_light_inversePrimary_50
import org.movie_app_cmp.project.theme.md_theme_light_shadow

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit,
    onGenreClick: (String) -> Unit,
    onSeeDiscoverAllClick: () -> Unit,
    onSearchClick: () -> Unit
) {

    val state: HomeScreenState by viewModel.state.collectAsState()

    val pagerState = rememberPagerState(pageCount = {
        5
    })

    Scaffold(
        modifier = modifier
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(md_theme_light_shadow)
                .verticalScroll(rememberScrollState())
        ) {

            Box {
                state.upcomingMovies?.let {
                    Column {
                        PagerView(
                            pagerState = pagerState,
                            state = it,
                            onClick = onClick
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        PagerIndicator(pagerState)
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(20.dp)
                        .background(
                            color = md_theme_light_inversePrimary_50,
                            shape = RoundedCornerShape(4.dp)
                        )
                        .clickable {
                            onSearchClick()
                        }
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "search",
                        tint = Color.White,
                        modifier = Modifier
                            .height(30.dp)
                            .width(30.dp)
                            .padding(2.dp)
                    )
                }
            }


            state.allGenres?.let {

                Spacer(modifier = Modifier.height(16.dp))

                AllGenresView(it) { id ->
                    onGenreClick(id)
                }
            }

            state.discoveredMovies?.let {
                DiscoverMovieView(it, onSeeAllClick = {
                    onSeeDiscoverAllClick()
                }, onClick = { id ->
                    onClick(id)
                })
            }

            state.popularMovies?.let {

                Spacer(modifier = Modifier.height(16.dp))

                PopularMoviesView("Popular Movies", it, onClick)
            }

            state.topRatedMovies?.let {

                Spacer(modifier = Modifier.height(16.dp))

                PopularMoviesView("Top-Rated Movies", it, onClick)
            }


        }

    }
}
