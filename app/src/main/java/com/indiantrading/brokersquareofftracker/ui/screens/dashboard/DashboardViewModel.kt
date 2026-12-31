package com.indiantrading.brokersquareofftracker.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import com.indiantrading.brokersquareofftracker.data.model.SquareOffEventEntity
import com.indiantrading.brokersquareofftracker.data.model.StockEntity
import com.indiantrading.brokersquareofftracker.data.repository.BrokerRepository
import com.indiantrading.brokersquareofftracker.data.repository.SquareOffRepository
import com.indiantrading.brokersquareofftracker.data.repository.StockRepository
import com.indiantrading.brokersquareofftracker.domain.feed.MarketFeedSimulator
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class DashboardUiState(
    val stocks: List<StockEntity> = emptyList(),
    val brokers: List<BrokerEntity> = emptyList(),
    val recentEvents: List<SquareOffEventEntity> = emptyList(),
    val criticalNearUcCount: Int = 0,
    val isLiveFeedActive: Boolean = false,
    val selectedStock: StockEntity? = null,
    val selectedEvent: SquareOffEventEntity? = null
)

class DashboardViewModel(
    private val stockRepository: StockRepository,
    private val brokerRepository: BrokerRepository,
    private val squareOffRepository: SquareOffRepository,
    private val marketFeedSimulator: MarketFeedSimulator
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                stockRepository.allStocksOrderedByProximity,
                brokerRepository.allBrokers,
                squareOffRepository.allEvents,
                marketFeedSimulator.isLiveFeedActive
            ) { stocks, brokers, events, isLive ->
                val criticalCount = stocks.count { it.distanceToUpperCircuitPercent <= 3.0 }
                DashboardUiState(
                    stocks = stocks,
                    brokers = brokers,
                    recentEvents = events.take(5),
                    criticalNearUcCount = criticalCount,
                    isLiveFeedActive = isLive
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun toggleLiveFeed() {
        if (_uiState.value.isLiveFeedActive) {
            marketFeedSimulator.stopLiveFeed()
        } else {
            marketFeedSimulator.startLiveFeed()
        }
    }

    fun triggerCircuitSpike(symbol: String = "SUZLON") {
        viewModelScope.launch {
            marketFeedSimulator.simulateCircuitSpike(symbol)
        }
    }

    fun selectStock(stock: StockEntity?) {
        _uiState.update { it.copy(selectedStock = stock) }
    }

    fun selectEvent(event: SquareOffEventEntity?) {
        _uiState.update { it.copy(selectedEvent = event) }
    }
}
