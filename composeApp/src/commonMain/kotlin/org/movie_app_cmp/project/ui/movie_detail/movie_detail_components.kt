package org.movie_app_cmp.project.ui.movie_detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.rememberAsyncImagePainter
import org.movie_app_cmp.project.core.model.local.MovieDetailLocal
import org.movie_app_cmp.project.core.model.remote.Cast
import org.movie_app_cmp.project.core.model.remote.CastCrewRemote
import org.movie_app_cmp.project.core.model.remote.RecommendedMoviesRemote
import org.movie_app_cmp.project.core.model.remote.ResultUserReview
import org.movie_app_cmp.project.core.model.remote.UserReviewsRemote
import org.movie_app_cmp.project.theme.md_theme_dark_outline
import org.movie_app_cmp.project.theme.md_theme_light_inversePrimary
import org.movie_app_cmp.project.ui.home_screen.PopularMoviesItemView
import org.movie_app_cmp.project.ui.utils.AppConstants
import org.movie_app_cmp.project.ui.utils.formatOneDecimal
import org.movie_app_cmp.project.ui.utils.getScreenWidth
import org.movie_app_cmp.project.ui.utils.openBrowser
import kotlin.math.round


@Composable
fun TopView(
    movieDetail: MovieDetailLocal,
    modifier: Modifier = Modifier,
    onWatchVideoClick: () -> Unit,
    onBackPressed: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {

        Image(
            painter = rememberAsyncImagePainter(AppConstants.BASE_POSTER_PATH + movieDetail.backdropPath),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
                .offset(y = 24.dp)
        ) {

            MovieRatingDetails(
                movieDetailLocal = movieDetail,
                modifier = Modifier
            )

            Spacer(modifier = Modifier.height(6.dp))

            Button(
                onClick = { onWatchVideoClick() },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = md_theme_light_inversePrimary,
                    contentColor = Color.White,
                    disabledBackgroundColor = Color.Gray,
                    disabledContentColor = Color.White,
                ),

                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Play",
                        tint = Color.Black,
                        modifier = Modifier
                            .fillMaxHeight()
                    )
                    Spacer(modifier = modifier.width(12.dp))
                    Text(
                        text = "Related Video",
                        style = TextStyle(
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                    )
                }

            }
        }


        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 32.dp, start = 12.dp)
                .clickable {
                    onBackPressed()
                }
        )
    }

}


@Composable
fun MovieRatingDetails(
    movieDetailLocal: MovieDetailLocal,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = Modifier
            .widthIn(max = getScreenWidth().dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0x80000000)),
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(6.dp)

        ) {

            Icon(
                imageVector = Icons.Filled.Star,
                tint = md_theme_light_inversePrimary,
                contentDescription = "Rating"
            )

            Text(
                text = "${(round((movieDetailLocal.voteAverage ?: 0.0) * 10) / 10)}",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.White
                )
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "(Total count: ${movieDetailLocal.voteCount})",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White
                )
            )
        }

    }
}

@Composable
fun CastCrewSection(
    castCrewRemote: CastCrewRemote,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit
) {

    Column(
        modifier = modifier
    ) {

        Text(
            text = "Cast & Crew",
            style = TextStyle(
                color = Color.White,
                fontSize = 22.sp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(6) { index ->
                CastCrewItem(castCrewRemote.cast?.get(index), index, onClick)
            }
        }

    }


}

@Composable
fun CastCrewItem(item: Cast?, index: Int, onClick: (String) -> Unit) {

    val screenWidth = getScreenWidth().dp
    val itemWidth = screenWidth * 0.25f

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable {
                if (index == 5) {
                    onClick("see_all")
                } else {
                    onClick(item?.id.toString())
                }
            }
    ) {

        if (index < 5) {
            Image(
                painter = rememberAsyncImagePainter(AppConstants.BASE_POSTER_PATH + item?.profilePath),
                contentDescription = "photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(itemWidth)
                    .height(itemWidth)
                    .clip(RoundedCornerShape(50))
            )
        } else {
            Icon(
                imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
                contentDescription = "photo",
                tint = Color.White,
                modifier = Modifier
                    .width(itemWidth)
                    .height(itemWidth)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xB3FFB951))
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = if (index == 5) {
                "See All"
            } else {
                item?.name ?: "N/A"
            },
            style = TextStyle(
                color = Color.White,
                fontSize = 14.sp
            )
        )
    }
}


@Composable
fun InfoView(movieDetail: MovieDetailLocal) {

//    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = "More Info (IMDB) : ",
                style = TextStyle(
                    color = md_theme_dark_outline,
                    fontSize = 14.sp
                ),
                modifier = Modifier
                    .padding(horizontal = 12.dp)
            )

            Text(
                text = AppConstants.IMDB_PATH + movieDetail.imdbId,
                style = TextStyle(
                    color = md_theme_dark_outline,
                    fontSize = 14.sp
                ),
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .clickable {
                        openBrowser(
                            AppConstants.IMDB_PATH + movieDetail.imdbId,
                        )
                    }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        movieDetail.homepage?.let {
            if (it.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Watch Movie : ",
                        style = TextStyle(
                            color = md_theme_dark_outline,
                            fontSize = 14.sp
                        ),
                        modifier = Modifier
                            .padding(horizontal = 12.dp)
                    )

                    Text(
                        text = movieDetail.homepage,
                        style = TextStyle(
                            color = md_theme_dark_outline,
                            fontSize = 14.sp
                        ),
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .padding(horizontal = 12.dp)
                            .clickable {
                                openBrowser(
                                    movieDetail.homepage,
                                )
//                                AppConstants.openBrowser(movieDetail.homepage, context)
                            }
                    )
                }
            }
        }
    }
}


@Composable
fun UserReviewItem(
    resultUserReview: ResultUserReview
) {

//    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = (resultUserReview.author ?: "N/A"),
                style = TextStyle(
                    fontSize = 14.sp,
                    color = md_theme_dark_outline,
                )
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "•",
                style = TextStyle(color = Color.White, fontSize = 14.sp)
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = (resultUserReview.createdAt ?: "N/A"),
                style = TextStyle(
                    fontSize = 14.sp,
                    color = md_theme_dark_outline,
                )
            )
        }
        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = (resultUserReview.content ?: "N/A"),
            maxLines = 2,
            style = TextStyle(
                fontSize = 14.sp,
                color = Color.White,
            ),
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        Box(
            modifier = Modifier
                .widthIn(max = getScreenWidth().dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x80000000)),
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier

            ) {

                Icon(
                    imageVector = Icons.Filled.Star,
                    tint = md_theme_light_inversePrimary,
                    contentDescription = "Rating"
                )

                Text(
                    text = formatOneDecimal(
                        resultUserReview.authorDetails?.rating
                            ?: 0.0
                    ),
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.White
                    )
                )


            }
        }
    }

}


@Composable
fun UserReviewSection(reviews: UserReviewsRemote, onSeeAllClick: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        val count = if ((reviews.results?.size ?: 0) < 3) reviews.results?.size ?: 0 else 3
        if (count > 0) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "User Reviews",
                    style = TextStyle(
                        fontSize = 20.sp,
                        color = Color.White,
                    )
                )

                Text(
                    text = "See All",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color.White,
                    ),
                    modifier = Modifier
                        .clickable {
                            onSeeAllClick()
                        }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .heightIn(max = 1000.dp)
            ) {
                items(count) { index ->
                    reviews.results?.get(index)?.let { UserReviewItem(it) }
                }

            }
        }

    }

}

@Composable
fun RecommendedMoviesSection(
    movies: RecommendedMoviesRemote,
    onSeeAllClick: () -> Unit,
    onClick: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {

            Text(
                text = "Movies Like this",
                style = TextStyle(
                    fontSize = 20.sp,
                    color = Color.White,
                )
            )

            Icon(
                imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.White,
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

            itemsIndexed(movies.results) { index, item ->
                PopularMoviesItemView(item = item) {
                    onClick(it)
                }
            }

        }
    }
}

