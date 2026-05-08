package com.cropguard.ai.util

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages app-wide language settings using AndroidX LocaleManager.
 */
@Singleton
class LanguageManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    enum class Language(val code: String, val displayName: String) {
        ENGLISH("en", "English"),
        TWI("tw", "Twi (Ghana)"),
        FRENCH("fr", "Français"),
        HAUSA("ha", "Hausa"),
        EWE("ee", "Ewe")
    }

    fun setLanguage(language: Language) {
        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(language.code)
        AppCompatDelegate.setApplicationLocales(appLocale)
    }

    fun getCurrentLanguage(): Language {
        val currentLocale = AppCompatDelegate.getApplicationLocales().get(0)
        val code = currentLocale?.language ?: "en"
        return Language.values().find { it.code == code } ?: Language.ENGLISH
    }
}
