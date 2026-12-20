package com.spotfix.android.viewmodel

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Shares the captured photo and selected repair issue across screens.
 */
class CameraViewModel : ViewModel() {
    private val _capturedBitmap = MutableStateFlow<Bitmap?>(null)
    val capturedBitmap: StateFlow<Bitmap?> = _capturedBitmap.asStateFlow()

    private val _selectedIssueId = MutableStateFlow<String?>(null)
    val selectedIssueId: StateFlow<String?> = _selectedIssueId.asStateFlow()

    fun setCapturedBitmap(bitmap: Bitmap?) {
        _capturedBitmap.value = bitmap
    }

    fun selectIssue(issueId: String) {
        _selectedIssueId.value = issueId
    }

    fun clearSession() {
        _capturedBitmap.value = null
        _selectedIssueId.value = null
    }
}
