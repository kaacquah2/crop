package com.cropguard.ai.presentation.theme

import androidx.compose.ui.graphics.Color

/**
 * Unified color palette for CropGuard AI.
 * Includes tokens for brand identity, status results, and advanced UI features.
 */
object CropGuardColors {
    // Brand Colors
    val Primary = Color(0xFF2D6A1F)      // Dark green
    val PrimaryDark = Color(0xFF1A3D0A)  // Toolbar background
    val PrimaryLight = Color(0xFF4C9A3C) // Secondary brand green
    val ToolbarGreen = Color(0xFF2D6A1F)
    val ToolbarRed = Color(0xFFB00020)

    // Result States
    val Healthy = Color(0xFF639922)      // Medium green
    val HealthyGreen = Color(0xFF639922) // Alias
    val HealthyBg = Color(0xFFF0F9EB)    // Light green
    val HealthyBorder = Color(0xFF97C459)
    val HealthyBadgeText = Color(0xFF3B6D11)

    val DiseaseRed = Color(0xFFE24B4A)   // Red
    val DiseaseBg = Color(0xFFFFF0F0)    // Light red
    val DiseaseBorder = Color(0xFFE24B4A)
    val DiseaseBadgeText = Color(0xFFA32D2D)

    val LowConfidence = Color(0xFFEF9F27) // Amber
    val LowConfidenceBg = Color(0xFFFDF5E4) // Light amber
    val LowConfidenceBadgeText = Color(0xFF854F0B)

    // UI Tokens
    val Background = Color(0xFFFFFFFF)
    val Surface = Color(0xFFFFFFFF)
    val SurfaceVariant = Color(0xFFF5F5F5) // Light grey background_secondary
    val SurfaceSecondary = Color(0xFFF5F5F5) // Alias for existing screens
    
    val OnPrimary = Color(0xFFFFFFFF)
    val OnBackground = Color(0xFF1A1A1A)
    val OnBackgroundSecondary = Color(0xFF666666)
    val OnSurface = Color(0xFF1A1A1A)
    
    val Divider = Color(0xFFEEEEEE)
    val Border = Color(0xFFDDDDDD)
    val Muted = Color(0xFF888888)
    
    // Status & Feedback
    val Info = Color(0xFF2196F3)
    val Error = Color(0xFFB00020)
    val Success = Color(0xFF4CAF50)
    val Warning = Color(0xFFFFC107)

    // Specific tokens for existing screens
    val DarkM = Color(0xFF0F260A) // Used in Login/Profile gradients
    val GreenXL = Color(0xFF2E7D32) // Highlight green for "Sign Up" etc.
}
