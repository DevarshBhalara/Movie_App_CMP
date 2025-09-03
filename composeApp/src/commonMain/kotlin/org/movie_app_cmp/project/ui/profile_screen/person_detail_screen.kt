package org.movie_app_cmp.project.ui.profile_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.rememberAsyncImagePainter
import org.movie_app_cmp.project.ui.utils.AppConstants

@Composable
fun PersonDetailScreen(
    viewModel: PersonDetailViewModel,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {

    val state: PersonDetailState by viewModel.state.collectAsState()

    Scaffold(
        modifier = modifier,
//        topBar = {
//
//            TopAppBar(
//                title = {
//                    Icon(
//                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                        contentDescription = "Back",
//                        tint = Color.Black,
//                    )
//                },
//                backgroundColor = Color.Transparent
////                contentColor = TopAppBarColors(
////                    containerColor = Color.Transparent,
////                    titleContentColor = Color.White,
////                    navigationIconContentColor = Color.Black,
////                    actionIconContentColor = Color.White,
////                    scrolledContainerColor = Color.Transparent
////                )
//
//            )
//        }

    ) { paddingValues ->


        state.personDetail?.let {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
                    .verticalScroll(rememberScrollState())
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp)),
                ) {

                    Image(
                        painter = rememberAsyncImagePainter(AppConstants.BASE_POSTER_PATH + state.personDetail?.profilePath),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                    )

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

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "${state.personDetail?.name}",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))

                BiographyText(state = state) {
                    viewModel.toggleBio()
                }

                Spacer(modifier = Modifier.height(16.dp))

                QuickFactsSection(details = it)

                state.personMoviesRemote?.let {

                    it.cast?.let { it1 ->

                        Spacer(modifier = Modifier.height(16.dp))

                        PersonMoviesList(list = it1) {

                        }

                    }

                    it.crew?.let { it1 ->

                        Spacer(modifier = Modifier.height(16.dp))

                        PersonCrewList(list = it1) {

                        }
                    }
                }
            }
        }
    }
}


