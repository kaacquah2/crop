package com.cropguard.ai.ml

import android.graphics.Bitmap
import android.graphics.Matrix
import androidx.exifinterface.media.ExifInterface
import java.nio.ByteBuffer
import java.nio.ByteOrder

object ImagePreprocessor {
    private const val INPUT_SIZE = 224
    private const val PIXEL_SIZE = 3
    private const val BYTES_PER_FLOAT = 4

    /**
     * Preprocesses a bitmap for TFLite inference.
     * Optionally rotates the bitmap based on EXIF data if [imagePath] is provided.
     */
    fun preprocess(bitmap: Bitmap, imagePath: String? = null): ByteBuffer {
        var processedBitmap = bitmap
        
        // Handle rotation if path is provided
        imagePath?.let {
            try {
                val exif = ExifInterface(it)
                val orientation = exif.getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL
                )
                val rotation = when (orientation) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> 90f
                    ExifInterface.ORIENTATION_ROTATE_180 -> 180f
                    ExifInterface.ORIENTATION_ROTATE_270 -> 270f
                    else -> 0f
                }
                if (rotation != 0f) {
                    val matrix = Matrix().apply { postRotate(rotation) }
                    processedBitmap = Bitmap.createBitmap(
                        bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        val scaled = Bitmap.createScaledBitmap(processedBitmap, INPUT_SIZE, INPUT_SIZE, true)
        val buffer = ByteBuffer.allocateDirect(
            1 * INPUT_SIZE * INPUT_SIZE * PIXEL_SIZE * BYTES_PER_FLOAT
        ).apply { order(ByteOrder.nativeOrder()) }

        val pixels = IntArray(INPUT_SIZE * INPUT_SIZE)
        scaled.getPixels(pixels, 0, INPUT_SIZE, 0, 0, INPUT_SIZE, INPUT_SIZE)

        for (pixel in pixels) {
            val r = (((pixel shr 16) and 0xFF) / 127.5f) - 1.0f
            val g = (((pixel shr 8) and 0xFF) / 127.5f) - 1.0f
            val b = ((pixel and 0xFF) / 127.5f) - 1.0f
            buffer.putFloat(r)
            buffer.putFloat(g)
            buffer.putFloat(b)
        }

        if (scaled != bitmap && scaled != processedBitmap) scaled.recycle()
        if (processedBitmap != bitmap) processedBitmap.recycle()
        
        return buffer
    }
}
