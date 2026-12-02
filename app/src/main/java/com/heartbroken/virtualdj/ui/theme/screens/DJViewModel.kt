package com.heartbroken.virtualdj.ui.screens

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class DJViewModel : ViewModel() {

    private var playerA: ExoPlayer? = null
    private var playerB: ExoPlayer? = null

    var trackAName by mutableStateOf("No Track Loaded")
        private set
    var trackBName by mutableStateOf("No Track Loaded")
        private set

    var isPlayingA by mutableStateOf(false)
        private set
    var isPlayingB by mutableStateOf(false)
        private set

    // Initialize Players lazily so we have Context
    private fun getPlayerA(context: Context): ExoPlayer {
        if (playerA == null) {
            playerA = ExoPlayer.Builder(context).build()
        }
        return playerA!!
    }

    private fun getPlayerB(context: Context): ExoPlayer {
        if (playerB == null) {
            playerB = ExoPlayer.Builder(context).build()
        }
        return playerB!!
    }

    fun loadTrackA(uri: Uri, context: Context) {
        trackAName = getFileName(uri, context)
        val player = getPlayerA(context)
        player.setMediaItem(MediaItem.fromUri(uri))
        player.prepare()
        isPlayingA = false
    }

    fun loadTrackB(uri: Uri, context: Context) {
        trackBName = getFileName(uri, context)
        val player = getPlayerB(context)
        player.setMediaItem(MediaItem.fromUri(uri))
        player.prepare()
        isPlayingB = false
    }

    fun togglePlayA(context: Context) {
        val player = getPlayerA(context)
        if (player.isPlaying) {
            player.pause()
            isPlayingA = false
        } else {
            player.play()
            isPlayingA = true
        }
    }

    fun togglePlayB(context: Context) {
        val player = getPlayerB(context)
        if (player.isPlaying) {
            player.pause()
            isPlayingB = false
        } else {
            player.play()
            isPlayingB = true
        }
    }

    override fun onCleared() {
        super.onCleared()
        playerA?.release()
        playerB?.release()
        playerA = null
        playerB = null
    }

    private fun getFileName(uri: Uri, context: Context): String {
        var result: String? = null
        if (uri.scheme == "content") {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (index != -1) {
                        result = cursor.getString(index)
                    }
                }
            } finally {
                cursor?.close()
            }
        }
        if (result == null) {
            result = uri.path
            val cut = result?.lastIndexOf('/')
            if (cut != -1 && cut != null) {
                result = result?.substring(cut + 1)
            }
        }
        return result ?: "Unknown Track"
    }
}
