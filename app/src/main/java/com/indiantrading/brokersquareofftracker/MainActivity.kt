package com.indiantrading.brokersquareofftracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.indiantrading.brokersquareofftracker.ui.screens.MainAppScaffold
import com.indiantrading.brokersquareofftracker.ui.screens.calculator.CalculatorViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.comparison.BrokerComparisonViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.dashboard.DashboardViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.database.SquareOffDatabaseViewModel
import com.indiantrading.brokersquareofftracker.ui.screens.policies.AlertsAndPoliciesViewModel
import com.indiantrading.brokersquareofftracker.ui.theme.BrokerSquareOffTheme

class MainActivity : ComponentActivity() {

    private val app by lazy { application as BrokerSquareOffApp }

    private val dashboardViewModel by viewModels<DashboardViewModel> {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return DashboardViewModel(
                    app.stockRepository,
                    app.brokerRepository,
                    app.squareOffRepository,
                    app.marketFeedSimulator
                ) as T
            }
        }
    }

    private val comparisonViewModel by viewModels<BrokerComparisonViewModel> {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return BrokerComparisonViewModel(
                    app.brokerRepository,
                    app.rmsPolicyRepository
                ) as T
            }
        }
    }

    private val databaseViewModel by viewModels<SquareOffDatabaseViewModel> {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return SquareOffDatabaseViewModel(
                    app.squareOffRepository,
                    app.brokerRepository
                ) as T
            }
        }
    }

    private val calculatorViewModel by viewModels<CalculatorViewModel> {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return CalculatorViewModel(
                    app.brokerRepository,
                    app.stockRepository,
                    app.calculatorRepository
                ) as T
            }
        }
    }

    private val alertsViewModel by viewModels<AlertsAndPoliciesViewModel> {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AlertsAndPoliciesViewModel(
                    app.alertRepository,
                    app.rmsPolicyRepository,
                    app.brokerRepository,
                    app.stockRepository
                ) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BrokerSquareOffTheme {
                MainAppScaffold(
                    dashboardViewModel = dashboardViewModel,
                    comparisonViewModel = comparisonViewModel,
                    databaseViewModel = databaseViewModel,
                    calculatorViewModel = calculatorViewModel,
                    alertsViewModel = alertsViewModel
                )
            }
        }
    }
}
