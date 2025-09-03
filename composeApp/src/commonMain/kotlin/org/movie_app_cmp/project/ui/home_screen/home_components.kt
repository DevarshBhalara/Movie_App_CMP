package org.movie_app_cmp.project.ui.home_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import coil3.compose.rememberAsyncImagePainter
import org.movie_app_cmp.project.theme.md_theme_light_inversePrimary
import org.movie_app_cmp.project.ui.utils.AppConstants
import kotlin.math.absoluteValue
import org.movie_app_cmp.project.core.model.remote.Result
import org.movie_app_cmp.project.core.model.remote.Genre
import org.movie_app_cmp.project.ui.utils.getScreenHeight
import org.movie_app_cmp.project.ui.utils.getScreenWidth


@Composable
fun PagerIndicator(pagerState: PagerState) {
    Row(
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(pagerState.pageCount) { iteration ->
            val color =
                if (pagerState.currentPage == iteration) md_theme_light_inversePrimary else Color.White
            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(color)
                    .size(6.dp)
            )
        }
    }
}


@Composable
fun PagerView(
    pagerState: PagerState,
    state: List<Result>,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    Box(modifier = Modifier.fillMaxWidth()) {


        HorizontalPager(state = pagerState) { page ->
            Card(
                Modifier
                    .graphicsLayer {
                        val pageOffset = (
                                (pagerState.currentPage - page) + pagerState
                                    .currentPageOffsetFraction
                                ).absoluteValue
                        alpha = lerp(
                            start = 0.5f,
                            stop = 1f,
                            fraction = 1f - pageOffset.coerceIn(0f, 1f)
                        )
                    }
                    .clickable {
                        onClick(state[page].id.toString())
                    }
            ) {

                val screenHeight = getScreenHeight()
                // Use the screen height to calculate item dimensions
                val itemHeight = screenHeight.dp * 0.6f

                Box(
                    modifier = Modifier
                        .height(itemHeight)
                        .background(Color.Red)
                ) {

                    Image(
                        painter = rememberAsyncImagePainter(AppConstants.BASE_POSTER_PATH + state[page].posterPath),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(),
                        contentScale = ContentScale.Crop
                    )


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black
                                    )
                                )
                            )
                    )


                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {

                        Text(
                            text = "Upcoming Movies",
                            style = TextStyle(
                                color = md_theme_light_inversePrimary,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = state[page].title ?: "N/A",
                            style = TextStyle(
                                color = Color.White,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = state[page].releaseDate ?: "N/A",
                            style = MaterialTheme.typography.body1.copy(color = Color.Gray),
                            maxLines = 2,
                        )

                    }
                }
            }
        }
    }
}


@Composable
fun DiscoverMovieView(discoverMovies: List<Result>, onSeeAllClick: () -> Unit, onClick: (String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {

            Text(
                text = "Discover",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = md_theme_light_inversePrimary
                )
            )

            Text(
                text = "See All",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = md_theme_light_inversePrimary
                ),
                modifier = Modifier
                    .clickable {
                        onSeeAllClick()
                    }
            )

        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            itemsIndexed(discoverMovies) { index: Int, item: Result ->
                Discover(movie = item, onClick)
            }

        }
    }

}

@Composable
fun Discover(
    movie: Result,
    onClick: (String) -> Unit,
) {

    val screenWidth = getScreenWidth()

    // Use the screen width to calculate item dimensions
    val itemWidth = screenWidth.dp * 0.6f
    val itemHeight = itemWidth * (192f / 342f)

    Box(
        modifier = Modifier
            .width(itemWidth)
            .height(itemHeight)
            .clickable {
                onClick(movie.id.toString())
            }

    ) {

        Image(
            painter = rememberAsyncImagePainter(AppConstants.BASE_POSTER_PATH + movie.backdropPath),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0x80000000)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(12.dp)
        ) {

            Text(
                text = movie.title ?: "N/A",
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = movie.overview ?: "N/A",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.White
                ),
                maxLines = 2
            )

        }
    }
}


@Composable
fun PopularMoviesView(titleText: String, popMovies: List<Result>, onClick: (String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Text(
            text = titleText,
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = md_theme_light_inversePrimary
            ),
            modifier = Modifier
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier
                .fillMaxWidth(),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            itemsIndexed(popMovies) { index: Int, item: Result ->
                PopularMoviesItemView(item, onClick)
            }
        }
    }
}

@Composable
fun PopularMoviesItemView(item: Result, onClick: (String) -> Unit) {

    val screenWidth = getScreenWidth()

    // Use the screen width to calculate item dimensions
    val itemWidth = screenWidth.dp * 0.3f
    val itemHeight = itemWidth * (513f / 342f)

    Image(
        painter = rememberAsyncImagePainter(AppConstants.BASE_POSTER_PATH + item.posterPath),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .width(itemWidth)
            .height(itemHeight)
            .background(Color.Red)
            .clickable {
                onClick("${item.id}")
            }
    )

}


@Composable
fun AllGenresView(genres: List<Genre>, onClick: (String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Text(
            text = "Watch by Genre",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = md_theme_light_inversePrimary
            ),
            modifier = Modifier
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier
                .fillMaxWidth(),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            itemsIndexed(genres) { index: Int, item: Genre ->
                GenreItem(item, onClick)
            }
        }
    }
}

@Composable
fun GenreItem(item: Genre, onClick: (String) -> Unit) {

    Button(
        onClick = {
            onClick(item.id.toString())
        },
        colors = ButtonDefaults.buttonColors(
            backgroundColor = md_theme_light_inversePrimary,
            contentColor = Color.White,
            disabledContentColor = md_theme_light_inversePrimary,
        ),
        shape = RoundedCornerShape(6.dp),
        modifier = Modifier
    ) {

        Text(
            text = item.name,
            style = TextStyle(
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .wrapContentWidth()
        )

    }

}

@Composable
fun getScreenSize(onSizeAvailable: @Composable (width: Dp, height: Dp) -> Unit) {
    BoxWithConstraints {
        val width = constraints.maxWidth
        val height = constraints.maxHeight

        if (width > 0 && height > 0) {
            val widthInDp = with(LocalDensity.current) { width.toDp() }
            val heightInDp = with(LocalDensity.current) { height.toDp() }

            println("getSize: ${widthInDp}dp x ${heightInDp}dp")
            onSizeAvailable(widthInDp, heightInDp)
        } else {
            println("Invalid constraints: width=$width, height=$height")
        }
    }
}
