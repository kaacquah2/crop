package com.cropguard.ai.domain.usecase.scan

import android.content.Context
import android.net.Uri
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.*
import javax.inject.Inject

/**
 * Saves a URI (e.g. from gallery) to the persistent /files/CropGuard directory.
 */
class SaveScanImageUseCase @Inject constructor(
    @ApplicationContext private val context: Context
) {
    suspend operator fun invoke(uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val storageDir = File(context.filesDir, "CropGuard").apply { mkdirs() }
            val file = File(storageDir, "scan_${UUID.randomUUID()}.jpg")
            
            // Compress to JPEG 80% to save ~95% storage space
            val bitmap = android.graphics.BitmapFactory.decodeStream(inputStream)
            val outputStream = FileOutputStream(file)
            outputStream.use { output ->
                bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 80, output)
            }
            bitmap.recycle()
            file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
