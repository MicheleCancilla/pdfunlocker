package io.openappex.pdfunlocker.data

import android.net.Uri

sealed interface PdfUnlockResult {
    data class Success(
        val outputPath: String,
        val outputUri: Uri,
        val outputName: String
    ) : PdfUnlockResult
    data object InvalidPassword : PdfUnlockResult
    data class Error(val message: String) : PdfUnlockResult
}
