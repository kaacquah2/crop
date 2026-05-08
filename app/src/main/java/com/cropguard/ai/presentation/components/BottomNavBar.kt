package com.cropguard.ai.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.cropguard.ai.R
import com.cropguard.ai.presentation.navigation.NavRoute
import com.cropguard.ai.presentation.theme.CropGuardColors

data class BottomNavItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
)

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStack?.destination?.route

    val items = listOf(
        BottomNavItem(NavRoute.Home.route, Icons.Filled.Home, stringResource(R.string.nav_home)),
        BottomNavItem(NavRoute.Scanner.route, Icons.Filled.CameraAlt, stringResource(R.string.nav_scan)),
        BottomNavItem(NavRoute.History.route, Icons.Filled.History, stringResource(R.string.nav_history)),
        BottomNavItem(NavRoute.Settings.route, Icons.Filled.Settings, stringResource(R.string.nav_settings)),
    )

    NavigationBar(
        containerColor = CropGuardColors.Surface,
        tonalElevation = 0.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            popUpTo(NavRoute.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },
                label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = CropGuardColors.Primary,
                    selectedTextColor = CropGuardColors.Primary,
                    indicatorColor = CropGuardColors.HealthyBg,
                    unselectedIconColor = CropGuardColors.OnBackgroundSecondary,
                    unselectedTextColor = CropGuardColors.OnBackgroundSecondary
                )
            )
        }
    }
}
