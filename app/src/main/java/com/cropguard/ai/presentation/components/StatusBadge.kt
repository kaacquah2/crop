package com.cropguard.ai.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.cropguard.ai.presentation.theme.CropGuardColors

enum class BadgeStatus { HEALTHY, DISEASED, UNCERTAIN }

@Composable
fun StatusBadge(status: BadgeStatus, modifier: Modifier = Modifier) {
    val (bg, textColor, label) = when (status) {
        BadgeStatus.HEALTHY -> Triple(CropGuardColors.HealthyBadgeBg, CropGuardColors.HealthyBadgeText, "Healthy")
        BadgeStatus.DISEASED -> Triple(CropGuardColors.DiseaseBadgeBg, CropGuardColors.DiseaseBadgeText, "Diseased")
        BadgeStatus.UNCERTAIN -> Triple(CropGuardColors.LowConfBadgeBg, CropGuardColors.LowConfBadgeText, "Uncertain")
    }
    Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = textColor,
        modifier = modifier
            .clip(RoundedCornerShape(99.dp))
            .background(bg)
            .padding(horizontal = 7.dp, vertical = 2.dp)
            .semantics { contentDescription = "Status: $label" }
    )
}
