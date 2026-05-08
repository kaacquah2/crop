package com.cropguard.ai.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferencesRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
    private val LARGE_TEXT_MODE = booleanPreferencesKey("large_text_mode")
    private val SHOW_CONFIDENCE = booleanPreferencesKey("show_confidence")

    val onboardingComplete: Flow<Boolean> =
        dataStore.data.map { it[ONBOARDING_COMPLETE] ?: false }

    val largeTextMode: Flow<Boolean> =
        dataStore.data.map { it[LARGE_TEXT_MODE] ?: false }

    val showConfidence: Flow<Boolean> =
        dataStore.data.map { it[SHOW_CONFIDENCE] ?: true }

    suspend fun setOnboardingComplete() {
        dataStore.edit { it[ONBOARDING_COMPLETE] = true }
    }

    suspend fun setLargeTextMode(enabled: Boolean) {
        dataStore.edit { it[LARGE_TEXT_MODE] = enabled }
    }

    suspend fun setShowConfidence(enabled: Boolean) {
        dataStore.edit { it[SHOW_CONFIDENCE] = enabled }
    }
}
