package com.heartbroken.virtualdj.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heartbroken.virtualdj.ui.theme.BlackBackground
import com.heartbroken.virtualdj.ui.theme.DarkSurface
import com.heartbroken.virtualdj.ui.theme.Gold
import com.heartbroken.virtualdj.ui.theme.LightGray

enum class AppScreen(val title: String) {
    DJ_MIXER("DJ MIXER"),
    VIDEO("VIDEO"),
    SCRATCH("SCRATCH"),
    MASTER("MASTER"),
    FILTERS("FILTERS"),
    SAMPLER("SAMPLER"),
    RECORDING("RECORDING"),
    EFFECTS("EFFECTS"),
    SETTINGS("SETTINGS")
}

@Composable
fun MainAppScreen() {
    var currentScreen by remember { mutableStateOf(AppScreen.DJ_MIXER) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
    ) {
        // Top Navigation Bar
        TopNavigationBar(
            currentScreen = currentScreen,
            onScreenSelected = { currentScreen = it },
            onAddMediaClick = { /* Will be implemented in Stage 4 */ }
        )

        // Main Content Area
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            when (currentScreen) {
                AppScreen.DJ_MIXER -> DJStudioScreen()
                else -> {
                    // Placeholder for other screens
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "WELCOME TO ${currentScreen.title}",
                            color = Gold,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TopNavigationBar(
    currentScreen: AppScreen,
    onScreenSelected: (AppScreen) -> Unit,
    onAddMediaClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(DarkSurface)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LazyRow(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items(AppScreen.values()) { screen ->
                val isSelected = screen == currentScreen
                Box(
                    modifier = Modifier
                        .background(if (isSelected) Gold else Color.Transparent)
                        .clickable { onScreenSelected(screen) }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = screen.title,
                        color = if (isSelected) BlackBackground else LightGray,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        IconButton(
            onClick = onAddMediaClick,
            modifier = Modifier
                .padding(start = 8.dp)
                .background(Gold)
                .size(36.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Media",
                tint = BlackBackground
            )
        }
    }
}
