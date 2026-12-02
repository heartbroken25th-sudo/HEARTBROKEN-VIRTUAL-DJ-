package com.heartbroken.virtualdj.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heartbroken.virtualdj.ui.theme.*

@Composable
fun DJStudioScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
    ) {
        // TOP SECTION: Master Waveform Area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.25f) // Takes 25% of screen height
                .background(DarkSurface)
                .border(1.dp, DarkGold),
            contentAlignment = Alignment.Center
        ) {
            Text("MASTER WAVEFORM AREA", color = LightGray, fontSize = 14.sp)
        }

        // BOTTOM SECTION: Decks and Mixer
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.75f) // Takes 75% of screen height
        ) {
            // DECK A (Left)
            DeckLayout(
                modifier = Modifier.weight(1f),
                deckName = "DECK A",
                accentColor = Color(0xFF00BFFF) // Deep Sky Blue
            )

            // MIXER (Center)
            MixerLayout(
                modifier = Modifier.weight(0.7f) // Slightly narrower than decks
            )

            // DECK B (Right)
            DeckLayout(
                modifier = Modifier.weight(1f),
                deckName = "DECK B",
                accentColor = Color(0xFFFF4500) // Orange Red
            )
        }
    }
}

@Composable
fun DeckLayout(
    modifier: Modifier = Modifier,
    deckName: String,
    accentColor: Color
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(BlackBackground)
            .border(1.dp, DarkSurface)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Track Info Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(accentColor.copy(alpha = 0.2f))
                .border(1.dp, accentColor)
                .padding(8.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Column {
                Text(deckName, color = accentColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Text("Track Title", color = LightGray, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text("Artist Name", color = LightGray, fontSize = 10.sp)
            }
        }

        // Waveform (Individual Deck)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.2f)
                .background(DarkSurface),
            contentAlignment = Alignment.Center
        ) {
            Text("${deckName} WAVEFORM", color = accentColor, fontSize = 12.sp)
        }

        // Jog Wheel Area (Placeholder for now)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.5f),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(DarkSurface, shape = androidx.compose.foundation.shape.CircleShape)
                    .border(3.dp, DarkGold, shape = androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("JOG WHEEL", color = Gold, fontWeight = FontWeight.Bold)
            }
        }

        // Controls (Play, Cue, Sync)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.3f),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("CUE", color = LightGray, fontWeight = FontWeight.Bold)
            Text("PLAY", color = accentColor, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("SYNC", color = LightGray, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MixerLayout(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(DarkSurface)
            .border(1.dp, DarkGold)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text("MIXER", color = Gold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        
        // EQ and Volume Placeholders
        Row(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("A", color = LightGray)
            Text("B", color = LightGray)
        }

        // Crossfader Placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .background(BlackBackground)
                .border(1.dp, Gold),
            contentAlignment = Alignment.Center
        ) {
            Text("CROSSFADER", color = Gold, fontSize = 10.sp)
        }
    }
}
