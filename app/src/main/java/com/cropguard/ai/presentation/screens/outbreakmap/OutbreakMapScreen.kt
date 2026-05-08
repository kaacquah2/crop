package com.cropguard.ai.presentation.screens.outbreakmap

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.cropguard.ai.R
import com.cropguard.ai.presentation.components.CropGuardCard
import com.cropguard.ai.presentation.components.OfflineBanner
import com.cropguard.ai.presentation.components.PrimaryButton
import com.cropguard.ai.presentation.theme.CropGuardColors
import com.cropguard.ai.presentation.theme.maxReadableContentWidth
import com.cropguard.ai.presentation.theme.minimumTouchTarget
import com.cropguard.ai.presentation.theme.rememberDeviceClass
import com.cropguard.ai.presentation.theme.screenHorizontalPadding

@Composable
fun OutbreakMapScreen(
    navController: NavHostController,
    viewModel: OutbreakMapViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val deviceClass = rememberDeviceClass()
    val screenPadding = deviceClass.screenHorizontalPadding()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CropGuardColors.Background)
    ) {
        OfflineBanner(isOffline = state.isOffline)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(screenPadding)
                .widthIn(max = deviceClass.maxReadableContentWidth()),
            verticalArrangement = Arrangement.spacedBy(screenPadding),
        ) {
            Text(
                text = stringResource(R.string.common_back),
                style = MaterialTheme.typography.bodyMedium,
                color = CropGuardColors.Muted,
                modifier = Modifier
                    .minimumTouchTarget()
                    .clickable { navController.popBackStack() },
            )
            Text(
                text = stringResource(R.string.feature_outbreak_map_title),
                style = MaterialTheme.typography.headlineSmall,
                color = CropGuardColors.OnBackground,
            )

            when {
                state.isLoading -> {
                    Text(
                        text = stringResource(R.string.result_loading),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CropGuardColors.Muted,
                    )
                }

                !state.errorMessage.isNullOrBlank() -> {
                    CropGuardCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = state.errorMessage.orEmpty(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = CropGuardColors.Error,
                        )
                        PrimaryButton(
                            text = stringResource(R.string.common_retry),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = screenPadding),
                            onClick = { navController.popBackStack() },
                        )
                    }
                }

                state.hotspots.isEmpty() -> {
                    CropGuardCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = stringResource(R.string.outbreak_empty_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = CropGuardColors.OnBackground,
                        )
                        Text(
                            text = stringResource(R.string.outbreak_empty_body),
                            style = MaterialTheme.typography.bodySmall,
                            color = CropGuardColors.Muted,
                            modifier = Modifier.padding(top = screenPadding),
                        )
                    }
                }

                else -> {
                    CropGuardCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = stringResource(R.string.outbreak_map_summary),
                            style = MaterialTheme.typography.bodyMedium,
                            color = CropGuardColors.Muted,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        
                        StylizedRegionMap(
                            hotspots = state.hotspots,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .background(CropGuardColors.Surface, RoundedCornerShape(8.dp))
                        )
                    }
                    state.hotspots.forEach { hotspot ->
                        CropGuardCard(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = hotspot.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = CropGuardColors.OnBackground,
                            )
                            Text(
                                text = stringResource(
                                    R.string.outbreak_case_count,
                                    hotspot.affectedCount,
                                    hotspot.riskLevel,
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = CropGuardColors.Muted,
                                modifier = Modifier.padding(top = 8.dp),
                            )
                            Text(
                                text = hotspot.locationHint,
                                style = MaterialTheme.typography.labelSmall,
                                color = CropGuardColors.Muted,
                                modifier = Modifier.padding(top = 4.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StylizedRegionMap(
    hotspots: List<OutbreakHotspot>,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.Canvas(modifier = modifier.padding(16.dp)) {
        val width = size.width
        val height = size.height
        
        // Draw a stylized region outline (e.g., a simple polygon representing a region)
        val path = androidx.compose.ui.graphics.Path().apply {
            moveTo(width * 0.2f, height * 0.2f)
            lineTo(width * 0.8f, height * 0.1f)
            lineTo(width * 0.9f, height * 0.7f)
            lineTo(width * 0.4f, height * 0.9f)
            lineTo(width * 0.1f, height * 0.6f)
            close()
        }
        
        drawPath(
            path = path,
            color = CropGuardColors.Primary.copy(alpha = 0.1f),
            style = androidx.compose.ui.graphics.drawscope.Fill
        )
        drawPath(
            path = path,
            color = CropGuardColors.Primary.copy(alpha = 0.3f),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
        )
        
        // Plot hotspots
        hotspots.forEach { hotspot ->
            // Simple projection: map lat/long to canvas coordinates
            // For a "stylized" map, we can just use the indices or random-ish positions if lat/long are null
            val x = if (hotspot.avgLon != null) {
                ((hotspot.avgLon % 1.0) * width).toFloat().coerceIn(0f, width)
            } else {
                (java.util.Random(hotspot.title.hashCode().toLong()).nextFloat() * width)
            }
            
            val y = if (hotspot.avgLat != null) {
                ((hotspot.avgLat % 1.0) * height).toFloat().coerceIn(0f, height)
            } else {
                (java.util.Random(hotspot.title.hashCode().toLong() + 1).nextFloat() * height)
            }
            
            val color = when (hotspot.riskLevel) {
                "High" -> CropGuardColors.DiseaseRed
                "Medium" -> Color.Yellow
                else -> CropGuardColors.Primary
            }
            
            drawCircle(
                color = color,
                radius = 6.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(x, y)
            )
            drawCircle(
                color = color.copy(alpha = 0.3f),
                radius = 12.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(x, y)
            )
        }
    }
}
