package com.example.composeapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.composeapp.ui.theme.ComposeAppTheme


@Composable
fun FullScreen(){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Blue),
    ) {
        items(10){ index ->
            ItemCardView2(
                title = "$index Item",
                supportText = "$index support"
            )
        }
    }
}

@Preview
@Composable
fun FullScreenPreview(){
    ComposeAppTheme{
        FullScreen()
    }
}