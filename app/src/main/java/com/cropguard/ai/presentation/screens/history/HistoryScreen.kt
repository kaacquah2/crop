package com.cropguard.ai.presentation.screens.history

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cropguard.ai.R
import com.cropguard.ai.presentation.components.PrimaryButton
import com.cropguard.ai.presentation.screens.home.RecentScanRow
import com.cropguard.ai.presentation.theme.CropGuardColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    onNavigateToResult: (Int) -> Unit,
    onNavigateToScanner: () -> Unit,
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val detections by viewModel.detections.collectAsState()
    val selectedTab by viewModel.selectedTab.collectAsState()

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(stringResource(R.string.history_title), fontWeight = FontWeight.Bold)
                            Text(stringResource(R.string.history_subtitle), style = MaterialTheme.typography.labelSmall, color = CropGuardColors.OnBackgroundSecondary)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = CropGuardColors.Surface)
                )
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = CropGuardColors.Surface,
                    contentColor = CropGuardColors.Primary,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = CropGuardColors.Primary
                        )
                    }
                ) {
                    val tabs = listOf(
                        stringResource(R.string.history_filter_all),
                        stringResource(R.string.history_filter_diseased),
                        stringResource(R.string.history_filter_healthy)
                    )
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { viewModel.setTab(index) },
                            text = {
                                Text(
                                    text = title,
                                    style = if (selectedTab == index) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        if (detections.isEmpty()) {
            EmptyHistory(padding, onNavigateToScanner)
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(detections) { scan ->
                    RecentScanRow(scan = scan, onClick = { onNavigateToResult(scan.id) })
                    Divider(color = CropGuardColors.Divider, thickness = 0.5.dp)
                }
            }
        }
    }
}

@Composable
fun EmptyHistory(padding: PaddingValues, onScanClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            stringResource(R.string.history_empty_title),
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            stringResource(R.string.history_empty_body),
            style = MaterialTheme.typography.bodyLarge,
            color = CropGuardColors.OnBackgroundSecondary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Spacer(Modifier.height(32.dp))
        PrimaryButton(
            text = stringResource(R.string.history_scan_leaf),
            onClick = onScanClick
        )
    }
}
