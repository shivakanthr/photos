package com.example.photosclone.feature.camera

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.wrapContentSize

@Composable
fun CameraScreen(modifier: Modifier = Modifier) {
    Text(text = "Camera", modifier = modifier.fillMaxSize().wrapContentSize())
}
