package com.indiantrading.brokersquareofftracker.ui.screens.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import com.indiantrading.brokersquareofftracker.data.model.CalculationRecordEntity
import com.indiantrading.brokersquareofftracker.data.model.StockEntity
import com.indiantrading.brokersquareofftracker.data.repository.BrokerRepository
import com.indiantrading.brokersquareofftracker.data.repository.CalculatorRepository
import com.indiantrading.brokersquareofftracker.data.repository.StockRepository
import com.indiantrading.brokersquareofftracker.domain.calculation.CalculationResult
import com.indiantrading.brokersquareofftracker.domain.calculation.SquareOffCalculationEngine
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CalculatorUiState(
    val stockSymbol: String = "SUZLON",
    val stockName: String = "Suzlon Energy Ltd",
    val sellingPriceInput: String = "106.00",
    val upperCircuitInput: String = "120.00",
    val selectedBrokerCode: String = "MSTOCK",
    val quantityInput: String = "100",
    val userActualSquareOffInput: String = "113.00", // User can test actual execution vs estimate
    
    val brokers: List<BrokerEntity> = emptyList(),
    val stocks: List<StockEntity> = emptyList(),
    
    val calculationResult: CalculationResult? = null,
    val calculationHistory: List<CalculationRecordEntity> = emptyList(),
    val errorMessage: String? = null
)

class CalculatorViewModel(
    private val brokerRepository: BrokerRepository,
    private val stockRepository: StockRepository,
    private val calculatorRepository: CalculatorRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                brokerRepository.allBrokers,
                stockRepository.allStocksOrderedByProximity,
                calculatorRepository.allCalculations
            ) { brokers, stocks, history ->
                Triple(brokers, stocks, history)
            }.collect { (brokers, stocks, history) ->
                _uiState.update { current ->
                    current.copy(
                        brokers = brokers,
                        stocks = stocks,
                        calculationHistory = history
                    )
                }
                // Run initial calculation with default benchmark scenario
                if (_uiState.value.calculationResult == null && brokers.isNotEmpty()) {
                    executeCalculation()
                }
            }
        }
    }

    fun onStockSelected(stock: StockEntity) {
        _uiState.update {
            it.copy(
                stockSymbol = stock.symbol,
                stockName = stock.companyName,
                sellingPriceInput = "%.2f".format(stock.ltp * 0.92),
                upperCircuitInput = "%.2f".format(stock.upperCircuit)
            )
        }
        executeCalculation()
    }

    fun setInputs(symbol: String, sellPrice: Double, ucPrice: Double) {
        _uiState.update {
            it.copy(
                stockSymbol = symbol,
                sellingPriceInput = "%.2f".format(sellPrice),
                upperCircuitInput = "%.2f".format(ucPrice)
            )
        }
        executeCalculation()
    }

    fun updateSellingPrice(priceStr: String) {
        _uiState.update { it.copy(sellingPriceInput = priceStr, errorMessage = null) }
        executeCalculation()
    }

    fun updateUpperCircuit(ucStr: String) {
        _uiState.update { it.copy(upperCircuitInput = ucStr, errorMessage = null) }
        executeCalculation()
    }

    fun updateBroker(code: String) {
        _uiState.update { it.copy(selectedBrokerCode = code, errorMessage = null) }
        executeCalculation()
    }

    fun updateQuantity(qtyStr: String) {
        _uiState.update { it.copy(quantityInput = qtyStr, errorMessage = null) }
        executeCalculation()
    }

    fun updateUserActualSquareOff(actualStr: String) {
        _uiState.update { it.copy(userActualSquareOffInput = actualStr, errorMessage = null) }
        executeCalculation()
    }

    fun executeCalculation() {
        val state = _uiState.value
        val sellPrice = state.sellingPriceInput.toDoubleOrNull()
        val ucPrice = state.upperCircuitInput.toDoubleOrNull()
        val qty = state.quantityInput.toIntOrNull() ?: 100
        val actualPrice = state.userActualSquareOffInput.toDoubleOrNull()
        val broker = state.brokers.find { it.code == state.selectedBrokerCode }

        if (sellPrice == null || sellPrice <= 0) {
            _uiState.update { it.copy(errorMessage = "Please enter a valid positive Selling Price") }
            return
        }
        if (ucPrice == null || ucPrice <= sellPrice) {
            _uiState.update { it.copy(errorMessage = "Upper Circuit must be strictly greater than Selling Price") }
            return
        }
        if (broker == null) {
            return
        }

        try {
            val result = SquareOffCalculationEngine.calculate(
                stockSymbol = state.stockSymbol,
                sellingPrice = sellPrice,
                upperCircuitPrice = ucPrice,
                broker = broker,
                quantity = qty,
                userActualSquareOffPrice = actualPrice
            )
            _uiState.update { it.copy(calculationResult = result, errorMessage = null) }
        } catch (e: Exception) {
            _uiState.update { it.copy(errorMessage = e.message) }
        }
    }

    fun saveCurrentCalculation() {
        val result = _uiState.value.calculationResult ?: return
        viewModelScope.launch {
            val record = CalculationRecordEntity(
                stockSymbol = result.stockSymbol,
                stockName = _uiState.value.stockName,
                sellingPrice = result.sellingPrice,
                upperCircuitPrice = result.upperCircuitPrice,
                brokerCode = result.broker.code,
                brokerName = result.broker.displayName,
                quantity = result.quantity,
                distanceToUpperCircuitInr = result.distanceToUcInr,
                distanceToUpperCircuitPercent = result.distanceToUcPercent,
                estimatedRmsSquareOffPrice = result.estimatedSquareOffPrice,
                estimatedRmsBufferPercent = result.estimatedBufferPercent,
                estimatedLossAtRmsInr = result.estimatedLossPerShareInr,
                totalEstimatedLossInr = result.estimatedTotalLossInr,
                lossIfLockedInUcInr = result.totalLossAtUpperCircuitInr,
                maxAuctionRiskExposureInr = result.totalAuctionRiskExposureInr,
                userActualSquareOffPrice = result.userActualSquareOffPrice,
                diffActualToUcInr = result.diffActualToUcInr,
                diffActualToUcPercent = result.diffActualToUcPercent,
                userActualLossInr = result.actualTotalLossInr,
                isEstimatedRule = true,
                formattedDate = SquareOffCalculationEngine.getCurrentDateFormatted()
            )
            calculatorRepository.saveCalculation(record)
        }
    }

    fun deleteCalculation(record: CalculationRecordEntity) {
        viewModelScope.launch {
            calculatorRepository.deleteCalculation(record)
        }
    }
}
