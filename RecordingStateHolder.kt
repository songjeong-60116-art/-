package com.cleanrec.screenrecorder

import android.net.Uri
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class RecordingUiState(
    val isRecording: Boolean = false,
    val elapsedSeconds: Long = 0L,
    val lastSavedUri: Uri? = null,
    val lastSavedFileName: String? = null,
    val errorMessage: String? = null
)

object RecordingStateHolder {
    private val _state = MutableStateFlow(RecordingUiState())
    val state: StateFlow<RecordingUiState> = _state.asStateFlow()

    fun setRecording(elapsedSeconds: Long = 0L) {
        _state.value = _state.value.copy(
            isRecording = true,
            elapsedSeconds = elapsedSeconds,
            errorMessage = null
        )
    }

    fun updateElapsed(seconds: Long) {
        _state.value = _state.value.copy(elapsedSeconds = seconds)
    }

    fun setStopped(savedUri: Uri?, fileName: String?) {
        _state.value = _state.value.copy(
            isRecording = false,
            elapsedSeconds = 0L,
            lastSavedUri = savedUri ?: _state.value.lastSavedUri,
            lastSavedFileName = fileName ?: _state.value.lastSavedFileName
        )
    }

    fun setError(message: String) {
        _state.value = _state.value.copy(
            isRecording = false,
            errorMessage = message
        )
    }
}
