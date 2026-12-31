package com.indiantrading.brokersquareofftracker.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", "Radar", Icons.Default.Radar)
    object Comparison : Screen("comparison", "Brokers", Icons.Default.CompareArrows)
    object Database : Screen("database", "Database", Icons.Default.Storage)
    object Calculator : Screen("calculator", "Calculator", Icons.Default.Calculate)
    object PoliciesAndAlerts : Screen("policies_alerts", "Alerts & RMS", Icons.Default.Notifications)
}

val navItems = listOf(
    Screen.Dashboard,
    Screen.Comparison,
    Screen.Database,
    Screen.Calculator,
    Screen.PoliciesAndAlerts
)
