package org.movie_app_cmp.project.ui.movie_review

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.movie_app_cmp.project.core.model.remote.ResultUserReview
import org.movie_app_cmp.project.theme.md_theme_dark_outline
import org.movie_app_cmp.project.theme.md_theme_light_inversePrimary
import kotlin.math.round

@Composable
fun UserReviewItem(
    resultUserReview: ResultUserReview,
    onClick: () -> Unit
) {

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

        ExpandableText(userReview = resultUserReview, onClick)

        Spacer(modifier = Modifier.height(4.dp))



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
                text = "${(round((resultUserReview.authorDetails?.rating ?: 0.0) * 10) / 10)}",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = Color.White
                )
            )


        }

    }

}

@Composable
fun ExpandableText(userReview: ResultUserReview, onClick: () -> Unit) {

    val text = userReview.content.orEmpty()
    val endText = if (userReview.isExpanded) "Less" else "More"


    Column(
        modifier = Modifier
            .clickable {
                onClick()
            }
    ) {
        Text(
            text = text,
            maxLines = if (userReview.isExpanded) Int.MAX_VALUE else 4,
            overflow = TextOverflow.Ellipsis,
            style = TextStyle(
                fontSize = 14.sp,
                color = Color.White,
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