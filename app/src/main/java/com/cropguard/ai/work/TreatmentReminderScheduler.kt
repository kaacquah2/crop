package com.cropguard.ai.work

import android.content.Context
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Schedules three treatment reminder notifications for a diseased crop detection:
 *  - Day 1: Apply treatment reminder
 *  - Day 3: Mid-progress check-in
 *  - Day 7: Final verification scan
 */
@Singleton
class TreatmentReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun schedule(detectionId: Int, diseaseName: String) {
        val workManager = WorkManager.getInstance(context)
        listOf(1 to 1L, 3 to 3L, 7 to 7L).forEach { (day, delayDays) ->
            val inputData = Data.Builder()
                .putInt(TreatmentReminderWorker.KEY_DETECTION_ID, detectionId)
                .putString(TreatmentReminderWorker.KEY_DISEASE_NAME, diseaseName)
                .putInt(TreatmentReminderWorker.KEY_DAY, day)
                .build()

            val request = OneTimeWorkRequestBuilder<TreatmentReminderWorker>()
                .setInputData(inputData)
                .setInitialDelay(delayDays, TimeUnit.DAYS)
                .addTag("treatment_reminder_${detectionId}_day$day")
                .build()

            workManager.enqueue(request)
        }
    }

    fun cancel(detectionId: Int) {
        val workManager = WorkManager.getInstance(context)
        listOf(1, 3, 7).forEach { day ->
            workManager.cancelAllWorkByTag("treatment_reminder_${detectionId}_day$day")
        }
    }
}
