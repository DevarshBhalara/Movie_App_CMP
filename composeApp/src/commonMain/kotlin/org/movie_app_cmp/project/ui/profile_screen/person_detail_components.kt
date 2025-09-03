package org.movie_app_cmp.project.ui.profile_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontVariation.width
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.rememberAsyncImagePainter
import org.movie_app_cmp.project.core.model.remote.PersonDetailRemote
import org.movie_app_cmp.project.core.model.remote.PersonMovieCast
import org.movie_app_cmp.project.core.model.remote.PersonMovieCrew
import org.movie_app_cmp.project.theme.md_theme_dark_outline
import org.movie_app_cmp.project.ui.utils.AppConstants
import org.movie_app_cmp.project.ui.utils.getScreenWidth

@Composable
fun BiographyText(state: PersonDetailState, onClick: () -> Unit) {
    val text = state.personDetail?.biography.orEmpty()
    val endText = if (state.isBioExpanded) "Less" else "More"


    Column(
        modifier = Modifier
            .padding(horizontal = 12.dp)
            .clickable {
                onClick()
            }
    ) {
        Text(
            text = text,
            maxLines = if (state.isBioExpanded) Int.MAX_VALUE else 5,
            overflow = TextOverflow.Ellipsis,
            style = TextStyle(
                color = Color.White,
                fontSize = 14.sp
            ),
        )
        Text(
            text = endText,
            maxLines = 1,
            style = TextStyle(
                color = md_theme_dark_outline,
                fontSize = 14.sp
            )
        )
    }
}

@Composable
fun PersonMoviesList(list: List<PersonMovieCast>, onSeeAllClick: () -> Unit) {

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
                text = "Filmography",
                style = TextStyle(
                    fontSize = 20.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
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

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(12.dp),
            modifier = Modifier
                .fillMaxWidth()
        ) {

            itemsIndexed(list) { index, item ->
                PersonMovieItem(item)
            }

        }
    }
}


@Composable
fun PersonCrewList(list: List<PersonMovieCrew>, onSeeAllClick: () -> Unit) {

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
                text = "Crew Movies",
                style = TextStyle(
                    fontSize = 20.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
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

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(12.dp),
            modifier = Modifier
                .fillMaxWidth()
        ) {

            itemsIndexed(list) { index, item ->
                PersonCrewItem(item)
            }

        }
    }
}

@Composable
fun PersonMovieItem(movie: PersonMovieCast) {

    val screenWidth = getScreenWidth().dp
    val itemWidth = screenWidth * 0.6f
    val itemHeight = screenWidth * (192f / 342f)

    Box(
        modifier = Modifier
            .width(itemWidth)
            .height(itemHeight)
            .clip(RoundedCornerShape(18.dp))

    ) {

        Image(
            painter = rememberAsyncImagePainter(
                AppConstants.BASE_POSTER_PATH + (movie.backdropPath ?: movie.posterPath)
            ),
            contentDescription = null,
            contentScale = if (movie.backdropPath == null) {
                ContentScale.Crop
            } else {
                ContentScale.Fit
            },
            modifier = Modifier
                .fillMaxSize()
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color(0x66000000))
                .padding(12.dp)

        ) {
            Text(
                text = "Role - ${movie.character}",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0x80FFFFFF)
                ),
                maxLines = 1
            )
            Text(
                text = movie.title ?: "",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White
                ),
                maxLines = 1
            )
        }
    }
}


@Composable
fun PersonCrewItem(movie: PersonMovieCrew) {

    val screenWidth = getScreenWidth().dp
    val itemWidth = screenWidth * 0.6f
    val itemHeight = itemWidth * (192f / 342f)

    Box(
        modifier = Modifier
            .width(itemWidth)
            .height(itemHeight)
            .clip(RoundedCornerShape(18.dp))

    ) {

        Image(
            painter = rememberAsyncImagePainter(
                AppConstants.BASE_POSTER_PATH + (movie.backdropPath ?: movie.posterPath)
            ),
            contentDescription = null,
            contentScale = if (movie.backdropPath == null) {
                ContentScale.Crop
            } else {
                ContentScale.Fit
            },
            modifier = Modifier
                .fillMaxSize()
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color(0x66000000))
                .padding(12.dp)

        ) {
            Text(
                text = "Role - ${movie.job}",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0x80FFFFFF)
                ),
                maxLines = 1
            )
            Text(
                text = movie.title ?: "",
                style = TextStyle(
                    fontSize = 12.sp,
                    color = Color.White
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
fun QuickFactsSection(details: PersonDetailRemote) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 12.dp)
    ) {

        Text(
            text = "Quick Facts",
            style = TextStyle(
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Birthdate: ${details.birthday}",
            style = TextStyle(
                fontSize = 14.sp,
                color = md_theme_dark_outline,
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Birth place: ${details.placeOfBirth}",
            style = TextStyle(
                fontSize = 14.sp,
                color = md_theme_dark_outline,
            )
        )
        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Gender: ${if (details.gender == 1) "Female" else "Male"}",
            style = TextStyle(
                fontSize = 14.sp,
                color = md_theme_dark_outline,
            )
        )
    }
}
