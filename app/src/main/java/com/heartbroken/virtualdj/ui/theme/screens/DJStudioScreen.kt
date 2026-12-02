package com.heartbroken.virtualdj.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.heartbroken.virtualdj.ui.theme.*

enum class DockTab { FX, SAMPLER, VIDEO, SCRATCH }

@Composable
fun DJStudioScreen(viewModel: DJViewModel = viewModel()) {
    var activeDockTab by remember { mutableStateOf(DockTab.FX) }
    val context = LocalContext.current

    val pickAudioA = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) viewModel.loadTrackA(uri, context)
    }
    val pickAudioB = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) viewModel.loadTrackB(uri, context)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.18f)
                .background(DarkSurface)
                .border(1.dp, DarkGold)
                .padding(4.dp)
        ) {
            Text(
                "MASTER WAVEFORM & BPM SYNC",
                color = LightGray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center)
            )
            
            Row(
                modifier = Modifier.align(Alignment.TopEnd),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).background(RedAlert, CircleShape))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("REC", color = LightGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = LightGray,
                    modifier = Modifier.size(18.dp).clickable { /* Open Settings */ }
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.55f)
        ) {
            DeckPanel(
                modifier = Modifier.weight(1f),
                deckName = "DECK A",
                accentColor = Color(0xFF00BFFF),
                trackName = viewModel.trackAName,
                isPlaying = viewModel.isPlayingA,
                onLoadClick = { pickAudioA.launch("audio/*") },
                onPlayPauseClick = { viewModel.togglePlayA(context) }
            )
            MixerPanel(modifier = Modifier.weight(0.7f))
            DeckPanel(
                modifier = Modifier.weight(1f),
                deckName = "DECK B",
                accentColor = Color(0xFFFF4500),
                trackName = viewModel.trackBName,
                isPlaying = viewModel.isPlayingB,
                onLoadClick = { pickAudioB.launch("audio/*") },
                onPlayPauseClick = { viewModel.togglePlayB(context) }
            )
        }

        BottomDock(
            modifier = Modifier.weight(0.27f),
            activeTab = activeDockTab,
            onTabSelected = { activeDockTab = it }
        )
    }
}

@Composable
fun DeckPanel(
    modifier: Modifier = Modifier, 
    deckName: String, 
    accentColor: Color,
    trackName: String,
    isPlaying: Boolean,
    onLoadClick: () -> Unit,
    onPlayPauseClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(BlackBackground)
            .border(1.dp, DarkSurface)
            .padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().background(accentColor.copy(alpha = 0.2f)).padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(deckName, color = accentColor, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                Text(
                    text = trackName, 
                    color = LightGray, 
                    fontSize = 12.sp, 
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Box(
                modifier = Modifier
                    .background(accentColor, RoundedCornerShape(4.dp))
                    .clickable { onLoadClick() }
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text("LOAD", color = BlackBackground, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Box(modifier = Modifier.fillMaxWidth().height(30.dp).background(DarkSurface), contentAlignment = Alignment.Center) {
            Text("WAVEFORM", color = accentColor, fontSize = 10.sp)
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(20.dp)
                    .height(100.dp)
                    .background(DarkSurface, RoundedCornerShape(4.dp))
                    .border(1.dp, LightGray, RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                Box(modifier = Modifier.width(10.dp).height(15.dp).background(accentColor))
            }

            Spacer(modifier = Modifier.width(16.dp))

            Box(
                modifier = Modifier
                    .size(130.dp)
                    .background(DarkSurface, CircleShape)
                    .border(2.dp, accentColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(85.dp)
                        .background(BlackBackground, CircleShape)
                        .border(1.dp, Gold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("HB\nVDJ", color = Gold, fontSize = 14.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("CUE", color = LightGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            
            // DYNAMIC PLAY/PAUSE BUTTON
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .background(accentColor, CircleShape)
                    .clickable { onPlayPauseClick() }, 
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isPlaying) "⏸" else "▶", 
                    color = BlackBackground, 
                    fontSize = 20.sp
                )
            }
            
            Text("SYNC", color = LightGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MixerPanel(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(DarkSurface)
            .border(1.dp, DarkGold)
            .padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("MIXER", color = Gold, fontWeight = FontWeight.Bold, fontSize = 10.sp)
        
        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("HI", color = LightGray, fontSize = 8.sp)
                Box(modifier = Modifier.size(22.dp).background(BlackBackground, CircleShape).border(1.dp, Gold, CircleShape))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("MID", color = LightGray, fontSize = 8.sp)
                Box(modifier = Modifier.size(22.dp).background(BlackBackground, CircleShape).border(1.dp, Gold, CircleShape))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("LOW", color = LightGray, fontSize = 8.sp)
                Box(modifier = Modifier.size(22.dp).background(BlackBackground, CircleShape).border(1.dp, Gold, CircleShape))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Box(modifier = Modifier.width(15.dp).height(90.dp).background(BlackBackground, RoundedCornerShape(4.dp)).border(1.dp, Color(0xFF00BFFF), RoundedCornerShape(4.dp)), contentAlignment = Alignment.TopCenter) {
                Box(modifier = Modifier.padding(top = 20.dp).width(10.dp).height(15.dp).background(Color(0xFF00BFFF)))
            }
            Box(modifier = Modifier.width(10.dp).height(90.dp).background(BlackBackground).border(1.dp, Gold)) {
                Box(modifier = Modifier.fillMaxHeight(0.6f).fillMaxWidth().background(Gold).align(Alignment.BottomCenter))
            }
            Box(modifier = Modifier.width(15.dp).height(90.dp).background(BlackBackground, RoundedCornerShape(4.dp)).border(1.dp, Color(0xFFFF4500), RoundedCornerShape(4.dp)), contentAlignment = Alignment.TopCenter) {
                Box(modifier = Modifier.padding(top = 20.dp).width(10.dp).height(15.dp).background(Color(0xFFFF4500)))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Box(modifier = Modifier.fillMaxWidth().height(30.dp).background(BlackBackground, RoundedCornerShape(4.dp)).border(1.dp, Gold, RoundedCornerShape(4.dp)), contentAlignment = Alignment.Center) {
            Box(modifier = Modifier.width(20.dp).height(25.dp).background(Gold, RoundedCornerShape(2.dp)))
        }
    }
}

@Composable
fun BottomDock(modifier: Modifier = Modifier, activeTab: DockTab, onTabSelected: (DockTab) -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(DarkSurface)
            .border(1.dp, DarkGold)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(30.dp).background(BlackBackground),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DockTab.values().forEach { tab ->
                val isSelected = tab == activeTab
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f)
                        .background(if (isSelected) DarkGold else Color.Transparent)
                        .clickable { onTabSelected(tab) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = tab.name,
                        color = if (isSelected) BlackBackground else LightGray,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize().padding(8.dp), contentAlignment = Alignment.Center) {
            when (activeTab) {
                DockTab.FX -> Text("EFFECTS: Echo | Reverb | Flanger | Phaser", color = Gold, fontSize = 12.sp)
                DockTab.SAMPLER -> Text("SAMPLER PADS: [1] [2] [3] [4]", color = Gold, fontSize = 12.sp)
                DockTab.VIDEO -> Text("VIDEO MIXER & PREVIEW", color = Gold, fontSize = 12.sp)
                DockTab.SCRATCH -> Text("SCRATCH SETTINGS & SENSITIVITY", color = Gold, fontSize = 12.sp)
            }
        }
    }
}
