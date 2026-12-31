package com.indiantrading.brokersquareofftracker.domain.feed

import com.indiantrading.brokersquareofftracker.data.local.dao.MarketAlertDao
import com.indiantrading.brokersquareofftracker.data.local.dao.StockDao
import com.indiantrading.brokersquareofftracker.data.model.AlertSeverity
import com.indiantrading.brokersquareofftracker.data.model.AlertType
import com.indiantrading.brokersquareofftracker.data.model.MarketAlertEntity
import com.indiantrading.brokersquareofftracker.data.model.StockEntity
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

class MarketFeedSimulator(
    private val stockDao: StockDao,
    private val alertDao: MarketAlertDao,
    private val scope: CoroutineScope
) {
    private var job: Job? = null
    private val _isLiveFeedActive = MutableStateFlow(false)
    val isLiveFeedActive: StateFlow<Boolean> = _isLiveFeedActive.asStateFlow()

    private val _lastTickTime = MutableStateFlow(System.currentTimeMillis())
    val lastTickTime: StateFlow<Long> = _lastTickTime.asStateFlow()

    fun startLiveFeed() {
        if (job?.isActive == true) return
        _isLiveFeedActive.value = true
        job = scope.launch(Dispatchers.IO) {
            while (isActive) {
                delay(3000) // Update every 3 seconds to simulate realistic delayed market feed
                tickRandomStock()
            }
        }
    }

    fun stopLiveFeed() {
        job?.cancel()
        job = null
        _isLiveFeedActive.value = false
    }

    /**
     * Simulates a tick for one of the active stocks.
     */
    private suspend fun tickRandomStock() {
        val symbols = listOf("SUZLON", "IREDA", "RVNL", "IDEA", "YESBANK", "ZOMATO", "NHPC", "BHEL", "TATASTEEL")
        val randomSymbol = symbols.random()
        val stock = stockDao.getStockBySymbol(randomSymbol) ?: return

        // Generate tick variation between -0.40% and +0.60% (upward bias towards circuit)
        val deltaPercent = (Random.nextDouble(-0.35, 0.55))
        var newLtp = stock.ltp * (1.0 + deltaPercent / 100.0)
        
        // Never breach Upper Circuit or Lower Circuit
        if (newLtp > stock.upperCircuit) {
            newLtp = stock.upperCircuit
        }
        if (newLtp < stock.lowerCircuit) {
            newLtp = stock.lowerCircuit
        }
        // Round to 5 paise NSE tick
        newLtp = Math.round(newLtp * 20.0) / 20.0

        stockDao.updateLtp(randomSymbol, newLtp)
        _lastTickTime.value = System.currentTimeMillis()

        // Check if stock is critically close to Upper Circuit
        checkCircuitProximityAlert(stock, newLtp)
    }

    /**
     * Simulates a sudden circuit spike (e.g. for SUZLON or IREDA) to test live alert triggering
     */
    suspend fun simulateCircuitSpike(symbol: String = "SUZLON") {
        withContext(Dispatchers.IO) {
            val stock = stockDao.getStockBySymbol(symbol) ?: return@withContext
            // Spike to 1.5% below UC
            val spikePrice = Math.round((stock.upperCircuit * 0.985) * 20.0) / 20.0
            stockDao.updateLtp(symbol, spikePrice)
            _lastTickTime.value = System.currentTimeMillis()

            val sdf = SimpleDateFormat("hh:mm:ss a", Locale.getDefault())
            val alert = MarketAlertEntity(
                alertType = AlertType.CIRCUIT_APPROACHING,
                severity = AlertSeverity.CRITICAL,
                title = "🚨 CRITICAL: $symbol Approaching Upper Circuit!",
                message = "$symbol spiked to ₹%.2f (Upper Circuit: ₹%.2f, Gap: %.2f%%). Auto square-off will trigger across m.Stock (5.8% buffer), Zerodha (2.5% buffer), and Angel One immediately!".format(
                    spikePrice, stock.upperCircuit, (stock.upperCircuit - spikePrice) / stock.upperCircuit * 100.0
                ),
                stockSymbol = symbol,
                stockName = stock.companyName,
                upperCircuitPrice = stock.upperCircuit,
                ltpAtAlert = spikePrice,
                distanceToUcPercent = (stock.upperCircuit - spikePrice) / stock.upperCircuit * 100.0,
                timestamp = System.currentTimeMillis(),
                formattedTime = sdf.format(Date()),
                isRead = false,
                isUserCreated = false
            )
            alertDao.insert(alert)
        }
    }

    private suspend fun checkCircuitProximityAlert(stock: StockEntity, currentLtp: Double) {
        val distancePercent = (stock.upperCircuit - currentLtp) / stock.upperCircuit * 100.0
        if (distancePercent <= 2.5) {
            val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
            val alert = MarketAlertEntity(
                alertType = AlertType.CIRCUIT_APPROACHING,
                severity = AlertSeverity.CRITICAL,
                title = "⚡ ${stock.symbol} Circuit Warning: %.2f%% to UC".format(distancePercent),
                message = "${stock.symbol} is at ₹%.2f, within %.2f%% of Upper Circuit ₹%.2f. Intraday short positions will be squared off by broker RMS.".format(
                    currentLtp, distancePercent, stock.upperCircuit
                ),
                stockSymbol = stock.symbol,
                stockName = stock.companyName,
                upperCircuitPrice = stock.upperCircuit,
                ltpAtAlert = currentLtp,
                distanceToUcPercent = distancePercent,
                timestamp = System.currentTimeMillis(),
                formattedTime = sdf.format(Date()),
                isRead = false
            )
            alertDao.insert(alert)
        }
    }
}
