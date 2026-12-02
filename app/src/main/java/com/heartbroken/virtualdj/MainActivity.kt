package com.heartbroken.virtualdj

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.heartbroken.virtualdj.ui.theme.Gold
import com.heartbroken.virtualdj.ui.theme.HeartbrokenVirtualDJTheme
import com.heartbroken.virtualdj.ui.theme.BlackBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable Edge-to-Edge & Fullscreen Immersive Mode
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContent {
            HeartbrokenVirtualDJTheme {
                HeartbrokenVirtualDJApp()
            }
        }
    }
}

@Composable
fun HeartbrokenVirtualDJApp() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "HEARTBROKEN VIRTUAL DJ",
            color = Gold,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
