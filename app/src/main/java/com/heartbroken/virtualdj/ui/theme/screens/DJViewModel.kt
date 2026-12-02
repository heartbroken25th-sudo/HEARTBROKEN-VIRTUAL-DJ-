package com.heartbroken.virtualdj.ui.screens

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DJViewModel : ViewModel() {

    var trackAName by mutableStateOf("No Track Loaded")
        private set
    var trackBName by mutableStateOf("No Track Loaded")
        private set

    var trackAUri by mutableStateOf<Uri?>(null)
        private set
    var trackBUri by mutableStateOf<Uri?>(null)
        private set

    fun loadTrackA(uri: Uri, context: Context) {
        trackAUri = uri
        trackAName = getFileName(uri, context)
    }

    fun loadTrackB(uri: Uri, context: Context) {
        trackBUri = uri
        trackBName = getFileName(uri, context)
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
