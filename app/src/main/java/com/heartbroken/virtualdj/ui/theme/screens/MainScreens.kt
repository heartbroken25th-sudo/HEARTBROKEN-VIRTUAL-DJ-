package com.heartbroken.virtualdj.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.heartbroken.virtualdj.ui.theme.BlackBackground

@Composable
fun MainAppScreen() {
    // App launches directly into the All-in-One DJ Studio
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
    ) {
        DJStudioScreen()
    }
}
