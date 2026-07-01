package com.example.photosclone.feature.search

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.wrapContentSize

@Composable
fun SearchScreen(modifier: Modifier = Modifier) {
    Text(text = "Search", modifier = modifier.fillMaxSize().wrapContentSize())
}
