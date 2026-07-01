package com.example.photosclone.feature.photodetails

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.wrapContentSize

@Composable
fun PhotoDetailsScreen(
    photoId: Long,
    modifier: Modifier = Modifier,
) {
    Text(text = "Photo #$photoId", modifier = modifier.fillMaxSize().wrapContentSize())
}
