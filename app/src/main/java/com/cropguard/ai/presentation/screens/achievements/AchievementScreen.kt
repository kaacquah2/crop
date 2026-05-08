package com.cropguard.ai.presentation.screens.achievements

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.cropguard.ai.data.local.AchievementEntity
import com.cropguard.ai.presentation.theme.CropGuardColors

@Composable
fun AchievementScreen(
    navController: NavHostController,
    viewModel: AchievementViewModel = hiltViewModel()
) {
    val achievements by viewModel.achievements.collectAsStateWithLifecycle()
    val unlockedCount = achievements.count { it.isUnlocked }
    val total = achievements.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CropGuardColors.Background)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(CropGuardColors.PrimaryDark, CropGuardColors.Background)
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = "← Back",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.7f),
                    modifier = Modifier
                        .clickable { navController.popBackStack() }
                        .padding(bottom = 12.dp)
                )
                Text(
                    text = "🏆 Achievements",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                Text(
                    text = "$unlockedCount of $total badges unlocked",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(achievements, key = { it.id }) { achievement ->
                AchievementCard(achievement = achievement)
            }
        }
    }
}

@Composable
fun AchievementCard(achievement: AchievementEntity) {
    val bgColor by animateColorAsState(
        targetValue = if (achievement.isUnlocked) CropGuardColors.Primary else CropGuardColors.SurfaceVariant,
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "badge_color"
    )
    val textColor = if (achievement.isUnlocked) Color.White else CropGuardColors.Muted

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (achievement.isUnlocked) {
                    Brush.linearGradient(
                        colors = listOf(CropGuardColors.PrimaryLight, CropGuardColors.Primary),
                        start = Offset(0f, 0f),
                        end = Offset(300f, 300f)
                    )
                } else {
                    Brush.linearGradient(
                        colors = listOf(CropGuardColors.SurfaceVariant, CropGuardColors.SurfaceVariant)
                    )
                }
            )
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Shimmer effect on locked badges
            if (!achievement.isUnlocked) {
                LockedBadgeEmoji()
            } else {
                Text(text = achievement.emoji, fontSize = 36.sp)
            }

            Text(
                text = achievement.title,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = textColor,
                textAlign = TextAlign.Center
            )
            Text(
                text = achievement.description,
                style = MaterialTheme.typography.labelSmall,
                color = textColor.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            if (achievement.isUnlocked) {
                Text(
                    text = "✓ Unlocked",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun LockedBadgeEmoji() {
    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shimmer_alpha"
    )
    Text(
        text = "🔒",
        fontSize = 36.sp,
        modifier = Modifier.size(48.dp),
        color = Color.Gray.copy(alpha = alpha)
    )
}
