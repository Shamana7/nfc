package com.shamana.taptosharenfc.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    var url by mutableStateOf("")
        private set

    var uiState by mutableStateOf<UiState>(UiState.Idle)
        private set

    var isNfcSupported by mutableStateOf(true)
        private set

    fun onUrlChange(value: String) {
        url = value
    }

    fun onWriteClicked() {
        if (!isNfcSupported || url.isBlank()) return
        uiState = UiState.WaitingForTag(url)
    }

    fun onWriteSuccess() {
        uiState = UiState.Success
    }

    fun onError(message: String) {
        uiState = UiState.Error(message)
    }

    fun setNfcUnsupported() {
        isNfcSupported = false
        uiState = UiState.Error("NFC not supported on this device")
    }
}

sealed class UiState {
    object Idle : UiState()
    data class WaitingForTag(val url: String) : UiState()
    object Success : UiState()
    data class Error(val message: String) : UiState()
}
