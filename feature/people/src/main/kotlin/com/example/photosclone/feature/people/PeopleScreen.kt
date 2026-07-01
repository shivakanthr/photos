package com.example.photosclone.feature.people

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.wrapContentSize

@Composable
fun PeopleScreen(modifier: Modifier = Modifier) {
    Text(text = "People", modifier = modifier.fillMaxSize().wrapContentSize())
}
