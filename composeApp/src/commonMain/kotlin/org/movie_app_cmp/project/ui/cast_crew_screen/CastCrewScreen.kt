package org.movie_app_cmp.project.ui.cast_crew_screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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
import org.movie_app_cmp.project.theme.md_theme_dark_outline
import org.movie_app_cmp.project.theme.md_theme_dark_surfaceVariant
import org.movie_app_cmp.project.ui.utils.AppConstants
import org.movie_app_cmp.project.ui.utils.getScreenWidth

@Composable
fun CastCrewScreen(
    viewModel: CastCrewViewModel,
    onBackPressed: () -> Unit
) {

    val state: CastCrewState by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .statusBarsPadding()
                            .background(Color.Transparent)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier
                                .clickable {
                                    onBackPressed()
                                }
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Cast & Crew",
                            style = TextStyle(
                                color = Color.White,
                                fontSize = 18.sp
                            )
                        )
                    }
                },
                backgroundColor = Color.Black, // Sets the background of the TopAppBar
                contentColor = Color.White
            )

        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color.Black)
                .padding(start = 12.dp, end = 12.dp, top = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {

            ExpandableSection(title = "Cast", content = {

                state.cast?.let { casts ->

                    Column(
                        modifier = Modifier
//                            .padding(horizontal = 12.dp)
                            .fillMaxWidth()
                    ) {
                        for (item in casts) {

                            PersonItem(
                                name = item.name ?: "",
                                role = "Role : ${item.character}",
                                image = item.profilePath ?: ""
                            )
                        }
                    }
                }
            })

            Spacer(modifier = Modifier.height(12.dp))

            ExpandableSection(title = "Crew", content = {

                state.crew?.let { crews ->


                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {

                        for (item in crews) {


                            PersonItem(
                                name = item.name ?: "",
                                role = "Role : ${item.job}",
                                image = item.profilePath ?: ""
                            )
                        }
                    }
                }
            })
        }
    }
}


@Composable
fun ExpandableSection(
    title: String,
    content: @Composable () -> Unit
) {

    var isExpanded by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .clickable {
                isExpanded = !isExpanded
            }

    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    shape = RoundedCornerShape(12.dp),
                    color = md_theme_dark_surfaceVariant
                )
                .padding(12.dp)
        ) {
            Text(
                text = title,
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )

            Icon(
                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = "",
                tint = Color.White
            )
        }




        AnimatedVisibility(
            modifier = Modifier
                .background(Color.Black)
                .fillMaxWidth(),
            visible = isExpanded
        ) {
            content()
        }

    }
}


@Composable
fun PersonItem(
    name: String,
    role: String,
    image: String
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = md_theme_dark_outline,
                    shape = RoundedCornerShape(16f)
                )
                .padding(12.dp)
        ) {


            val screenWidth = getScreenWidth().dp
            val itemWidth = screenWidth * 0.25f

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
            ) {

                Image(
                    painter = rememberAsyncImagePainter(model = AppConstants.BASE_POSTER_PATH + image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .width(itemWidth)
                        .height(itemWidth)
                )


                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {

                    Text(
                        text = "Name : $name",
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    )

                    Text(
                        text = role,
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    )
                }
            }
        }
    }

}
