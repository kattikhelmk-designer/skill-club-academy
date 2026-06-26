package com.skillclubacademy.ui.components

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.skillclubacademy.data.model.Course
import com.skillclubacademy.ui.theme.AccentGold

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun CourseCard(
    course: Course,
    onReadMore: () -> Unit,
    modifier: Modifier = Modifier,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
    compact: Boolean = false
) {
    val imageHeight = if (compact) 140.dp else 180.dp

    Card(
        modifier = modifier
            .then(if (compact) Modifier.width(260.dp) else Modifier.fillMaxWidth())
            .clickable(onClick = onReadMore),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        val imageModifier = Modifier
            .fillMaxWidth()
            .height(imageHeight)
            .then(
                if (sharedTransitionScope != null && animatedVisibilityScope != null) {
                    with(sharedTransitionScope) {
                        Modifier.sharedElement(
                            rememberSharedContentState(key = "course-image-${course.id}"),
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                    }
                } else Modifier
            )

        NetworkImage(
            url = course.imageUrl,
            contentDescription = course.title,
            modifier = imageModifier,
            contentScale = ContentScale.Crop,
            cornerRadius = 0.dp
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = course.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = course.ageRange,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onReadMore,
                colors = ButtonDefaults.buttonColors(containerColor = AccentGold)
            ) {
                Text("Read More", color = MaterialTheme.colorScheme.onSecondary)
            }
        }
    }
}
