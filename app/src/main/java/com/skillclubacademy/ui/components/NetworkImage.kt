package com.skillclubacademy.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent

@Composable
fun NetworkImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    cornerRadius: Dp = 0.dp
) {
    var isLoading by remember(url) { mutableStateOf(true) }

    Box(modifier = modifier) {
        SubcomposeAsyncImage(
            model = url,
            contentDescription = contentDescription,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(cornerRadius)),
            contentScale = contentScale,
            loading = {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .shimmerEffect()
                )
            },
            error = {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .shimmerEffect()
                )
            },
            success = {
                isLoading = false
                SubcomposeAsyncImageContent()
            }
        )
    }
}

@Composable
fun LogoImage(
    url: String,
    modifier: Modifier = Modifier,
    size: Dp = 120.dp
) {
    SubcomposeAsyncImage(
        model = url,
        contentDescription = "Skill Club Academy Logo",
        modifier = modifier.size(size),
        contentScale = ContentScale.Fit,
        loading = {
            Box(
                modifier = Modifier
                    .size(size)
                    .shimmerEffect()
            )
        }
    )
}
