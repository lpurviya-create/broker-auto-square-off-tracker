package com.indiantrading.brokersquareofftracker.ui.screens.policies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indiantrading.brokersquareofftracker.data.model.*
import com.indiantrading.brokersquareofftracker.data.repository.AlertRepository
import com.indiantrading.brokersquareofftracker.data.repository.BrokerRepository
import com.indiantrading.brokersquareofftracker.data.repository.RmsPolicyRepository
import com.indiantrading.brokersquareofftracker.data.repository.StockRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class PoliciesAndAlertsUiState(
    val alerts: List<MarketAlertEntity> = emptyList(),
    val policies: List<RmsPolicyEntity> = emptyList(),
    val brokers: List<BrokerEntity> = emptyList(),
    val stocks: List<StockEntity> = emptyList(),
    val unreadAlertsCount: Int = 0,
    val selectedCategory: PolicyCategory? = null,
    val selectedTab: Int = 0, // 0 = Live Alerts, 1 = RMS Knowledge Base
    val showCreateAlertSheet: Boolean = false
)

class AlertsAndPoliciesViewModel(
    private val alertRepository: AlertRepository,
    private val rmsPolicyRepository: RmsPolicyRepository,
    private val brokerRepository: BrokerRepository,
    private val stockRepository: StockRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PoliciesAndAlertsUiState())
    val uiState: StateFlow<PoliciesAndAlertsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                alertRepository.allAlerts,
                alertRepository.unreadCount,
                rmsPolicyRepository.allPolicies,
                brokerRepository.allBrokers,
                stockRepository.allStocksOrderedByProximity
            ) { alerts, unread, policies, brokers, stocks ->
                _uiState.update {
                    it.copy(
                        alerts = alerts,
                        unreadAlertsCount = unread,
                        policies = policies,
                        brokers = brokers,
                        stocks = stocks
                    )
                }
            }.collect()
        }
    }

    fun setSelectedTab(tab: Int) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun setSelectedCategory(category: PolicyCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun markAlertAsRead(id: Long) {
        viewModelScope.launch {
            alertRepository.markAsRead(id)
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            alertRepository.markAllAsRead()
        }
    }

    fun deleteAlert(id: Long) {
        viewModelScope.launch {
            alertRepository.deleteAlert(id)
        }
    }

    fun toggleCreateAlert(show: Boolean) {
        _uiState.update { it.copy(showCreateAlertSheet = show) }
    }

    fun createCustomAlert(symbol: String, customThresholdPercent: Double, brokerCode: String) {
        viewModelScope.launch {
            val stock = stockRepository.getStockBySymbol(symbol)
            val broker = brokerRepository.getBrokerByCode(brokerCode)
            val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())

            val alert = MarketAlertEntity(
                alertType = AlertType.CIRCUIT_APPROACHING,
                severity = AlertSeverity.WARNING,
                title = "Custom Watch: $symbol near UC",
                message = "Watch trigger set for $symbol when price enters within %.1f%% of Upper Circuit ₹%.2f under %s rules.".format(
                    customThresholdPercent, stock?.upperCircuit ?: 0.0, broker?.shortName ?: "Broker"
                ),
                stockSymbol = symbol,
                stockName = stock?.companyName ?: symbol,
                brokerCode = brokerCode,
                brokerName = broker?.displayName,
                upperCircuitPrice = stock?.upperCircuit,
                ltpAtAlert = stock?.ltp,
                distanceToUcPercent = customThresholdPercent,
                timestamp = System.currentTimeMillis(),
                formattedTime = sdf.format(Date()),
                isRead = false,
                isUserCreated = true
            )
            alertRepository.insertAlert(alert)
            _uiState.update { it.copy(showCreateAlertSheet = false) }
        }
    }
}
