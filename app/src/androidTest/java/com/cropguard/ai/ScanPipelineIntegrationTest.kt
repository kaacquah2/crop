package com.cropguard.ai

import android.graphics.Bitmap
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.cropguard.ai.domain.usecase.scan.AnalyzeScanUseCase
import com.cropguard.ai.ml.CropDiseaseClassifier
import com.cropguard.ai.domain.repository.DetectionRepository
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ScanPipelineIntegrationTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var analyzeScanUseCase: AnalyzeScanUseCase

    @Inject
    lateinit var repository: DetectionRepository

    @Before
    fun init() {
        hiltRule.inject()
    }

    @Test
    fun testFullScanPipeline() = runBlocking {
        // Create a dummy bitmap for testing
        val bitmap = Bitmap.createBitmap(224, 224, Bitmap.Config.ARGB_8888)
        val imagePath = "/mock/path/image.jpg"

        val result = analyzeScanUseCase(bitmap, imagePath)

        // Assert result is saved and returned
        assertTrue(result.id > 0)
        assertEquals(imagePath, result.imagePath)

        // Verify it exists in repository
        val saved = repository.getById(result.id)
        assertEquals(result.diseaseLabel, saved?.diseaseLabel)
    }
}
