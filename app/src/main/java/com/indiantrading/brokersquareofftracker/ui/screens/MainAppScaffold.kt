package com.indiantrading.brokersquareofftracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.indiantrading.brokersquareofftracker.ui.navigation.Screen
import com.indiantrading.brokersquareofftracker.ui.navigation.navItems
import com.indiantrading.brokersquareofftracker.ui.screens.calculator.CalculatorScreen
import com.indiantrading.brokersquareofftracker.ui.screens.calculator.CalculatorViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.comparison.BrokerComparisonScreen
import com.indiantrading.brokersquareofftracker.ui.screens.comparison.BrokerComparisonViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.dashboard.DashboardScreen
import com.indiantrading.brokersquareofftracker.ui.screens.dashboard.DashboardViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.database.SquareOffDatabaseScreen
import com.indiantrading.brokersquareofftracker.ui.screens.database.SquareOffDatabaseViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.policies.AlertsAndPoliciesScreen
import com.indiantrading.brokersquareofftracker.ui.screens.policies.AlertsAndPoliciesViewModel
import com.indiantrading.brokersquareofftracker.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScaffold(
    dashboardViewModel: DashboardViewModel,
    comparisonViewModel: BrokerComparisonViewModel,
    databaseViewModel: SquareOffDatabaseViewModel,
    calculatorViewModel: CalculatorViewModel,
    alertsViewModel: AlertsAndPoliciesViewModel
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Dashboard.route

    val alertsState by alertsViewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(PrimaryTeal.copy(alpha = 0.15f))
                                .border(1.dp, PrimaryTeal.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "NSE/BSE",
                                color = PrimaryTeal,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Broker Auto Square-Off Tracker",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = "India Upper Circuit RMS Shield",
                                fontSize = 10.sp,
                                color = TextSecondary
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.PoliciesAndAlerts.route) }) {
                        BadgedBox(
                            badge = {
                                if (alertsState.unreadAlertsCount > 0) {
                                    Badge(containerColor = CircuitRed) {
                                        Text("${alertsState.unreadAlertsCount}", color = TextPrimary)
                                    }
                                }
                            }
                        ) {
                            Icon(Icons.Default.Notifications, contentDescription = "Alerts", tint = TextPrimary)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkBackground,
                    titleContentColor = TextPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = DarkSurface,
                tonalElevation = 8.dp
            ) {
                navItems.forEach { screen ->
                    val selected = currentRoute == screen.route
                    NavigationBarItem(
                        icon = {
                            if (screen == Screen.PoliciesAndAlerts && alertsState.unreadAlertsCount > 0) {
                                BadgedBox(badge = {
                                    Badge(containerColor = CircuitRed) {
                                        Text("${alertsState.unreadAlertsCount}")
                                    }
                                }) {
                                    Icon(screen.icon, contentDescription = screen.title)
                                }
                            } else {
                                Icon(screen.icon, contentDescription = screen.title)
                            }
                        },
                        label = { Text(screen.title, fontSize = 10.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
                        selected = selected,
                        onClick = {
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryTeal,
                            selectedTextColor = PrimaryTeal,
                            unselectedIconColor = TextTertiary,
                            unselectedTextColor = TextTertiary,
                            indicatorColor = DarkSurfaceVariant
                        )
                    )
                }
            }
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    viewModel = dashboardViewModel,
                    onNavigateToCalculatorWithStock = { symbol, sellPrice, ucPrice ->
                        calculatorViewModel.setInputs(symbol, sellPrice, ucPrice)
                        navController.navigate(Screen.Calculator.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                        }
                    },
                    onNavigateToDatabase = {
                        navController.navigate(Screen.Database.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Screen.Comparison.route) {
                BrokerComparisonScreen(viewModel = comparisonViewModel)
            }

            composable(Screen.Database.route) {
                SquareOffDatabaseScreen(viewModel = databaseViewModel)
            }

            composable(Screen.Calculator.route) {
                CalculatorScreen(viewModel = calculatorViewModel)
            }

            composable(Screen.PoliciesAndAlerts.route) {
                AlertsAndPoliciesScreen(viewModel = alertsViewModel)
            }
        }
    }
}
