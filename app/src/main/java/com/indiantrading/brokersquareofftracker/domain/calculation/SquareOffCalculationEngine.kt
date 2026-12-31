package com.indiantrading.brokersquareofftracker.domain.calculation

import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class CalculationResult(
    val stockSymbol: String,
    val sellingPrice: Double,
    val upperCircuitPrice: Double,
    val broker: BrokerEntity,
    val quantity: Int = 100,
    
    // Distance to Upper Circuit from selling price
    val distanceToUcInr: Double,
    val distanceToUcPercent: Double,

    // Dynamic Estimated Trigger
    val estimatedBufferPercent: Double,
    val estimatedSquareOffPrice: Double,
    val estimatedLossPerShareInr: Double,
    val estimatedTotalLossInr: Double,
    val estimatedSquareOffFeeInr: Double,
    val estimatedTotalOutflowInr: Double,

    // Circuit Lock Risk
    val lossAtUpperCircuitInr: Double,
    val totalLossAtUpperCircuitInr: Double,

    // Auction Penalty Risk (SEBI T+1 auction procurement up to 20% over UC)
    val maxAuctionEstimatedPrice: Double,
    val auctionPenaltyExposurePerShare: Double,
    val totalAuctionRiskExposureInr: Double,

    // User Actual Entered Values (if supplied)
    val userActualSquareOffPrice: Double?,
    val diffActualToUcInr: Double?,
    val diffActualToUcPercent: Double?,
    val actualLossPerShareInr: Double?,
    val actualTotalLossInr: Double?,

    // STRICT DISCLAIMER & ESTIMATE FLAG
    val isEstimatedRule: Boolean = true,
    val classificationLabel: String = "DYNAMIC RMS ESTIMATE (CALCULATED)",
    val disclaimer: String = "⚠️ IMPORTANT: This estimated square-off price is dynamically derived from typical broker risk parameters. It is NOT a guaranteed broker rule or promised order execution level. Real market executions depend on exchange queue priority, order book liquidity, and tick volatility."
)

object SquareOffCalculationEngine {

    /**
     * Calculates square-off buffer, distance to circuit, risk exposure, and auction penalty.
     */
    fun calculate(
        stockSymbol: String,
        sellingPrice: Double,
        upperCircuitPrice: Double,
        broker: BrokerEntity,
        quantity: Int = 100,
        userActualSquareOffPrice: Double? = null
    ): CalculationResult {
        require(sellingPrice > 0) { "Selling price must be greater than zero" }
        require(upperCircuitPrice > sellingPrice) { "Upper Circuit (₹$upperCircuitPrice) must be higher than selling price (₹$sellingPrice)" }
        require(quantity > 0) { "Quantity must be at least 1" }

        val distanceToUcInr = upperCircuitPrice - sellingPrice
        val distanceToUcPercent = (distanceToUcInr / upperCircuitPrice) * 100.0

        // Use broker's typical buffer percentage (e.g. 5.83% for m.Stock, 2.50% for Zerodha)
        val bufferPercent = broker.circuitBufferPercentage
        val estimatedBufferInr = upperCircuitPrice * (bufferPercent / 100.0)
        
        // Estimated square-off price is (Upper Circuit - buffer)
        var estimatedSquareOffPrice = upperCircuitPrice - estimatedBufferInr
        // Ensure estimated price is not lower than selling price
        if (estimatedSquareOffPrice < sellingPrice) {
            estimatedSquareOffPrice = (sellingPrice + upperCircuitPrice) / 2.0
        }
        // Round to valid NSE tick size (₹0.05)
        estimatedSquareOffPrice = Math.round(estimatedSquareOffPrice * 20.0) / 20.0

        val estimatedLossPerShareInr = (estimatedSquareOffPrice - sellingPrice).coerceAtLeast(0.0)
        val estimatedTotalLossInr = estimatedLossPerShareInr * quantity
        val estimatedSquareOffFeeInr = broker.totalFeeWithGst
        val estimatedTotalOutflowInr = estimatedTotalLossInr + estimatedSquareOffFeeInr

        // Loss if position hits Upper Circuit
        val lossAtUpperCircuitInr = upperCircuitPrice - sellingPrice
        val totalLossAtUpperCircuitInr = lossAtUpperCircuitInr * quantity

        // Auction Penalty Exposure: NSE allows auction offers up to 20% over UC or standard price
        val maxAuctionEstimatedPrice = Math.round((upperCircuitPrice * 1.20) * 20.0) / 20.0
        val auctionPenaltyExposurePerShare = maxAuctionEstimatedPrice - sellingPrice
        val totalAuctionRiskExposureInr = auctionPenaltyExposurePerShare * quantity

        // User actual comparison if entered
        var diffActualToUcInr: Double? = null
        var diffActualToUcPercent: Double? = null
        var actualLossPerShareInr: Double? = null
        var actualTotalLossInr: Double? = null

        if (userActualSquareOffPrice != null && userActualSquareOffPrice > 0) {
            val roundedActual = Math.round(userActualSquareOffPrice * 20.0) / 20.0
            diffActualToUcInr = (upperCircuitPrice - roundedActual).coerceAtLeast(0.0)
            diffActualToUcPercent = (diffActualToUcInr / upperCircuitPrice) * 100.0
            actualLossPerShareInr = (roundedActual - sellingPrice)
            actualTotalLossInr = actualLossPerShareInr * quantity
        }

        return CalculationResult(
            stockSymbol = stockSymbol.trim().uppercase(),
            sellingPrice = sellingPrice,
            upperCircuitPrice = upperCircuitPrice,
            broker = broker,
            quantity = quantity,
            distanceToUcInr = distanceToUcInr,
            distanceToUcPercent = distanceToUcPercent,
            estimatedBufferPercent = bufferPercent,
            estimatedSquareOffPrice = estimatedSquareOffPrice,
            estimatedLossPerShareInr = estimatedLossPerShareInr,
            estimatedTotalLossInr = estimatedTotalLossInr,
            estimatedSquareOffFeeInr = estimatedSquareOffFeeInr,
            estimatedTotalOutflowInr = estimatedTotalOutflowInr,
            lossAtUpperCircuitInr = lossAtUpperCircuitInr,
            totalLossAtUpperCircuitInr = totalLossAtUpperCircuitInr,
            maxAuctionEstimatedPrice = maxAuctionEstimatedPrice,
            auctionPenaltyExposurePerShare = auctionPenaltyExposurePerShare,
            totalAuctionRiskExposureInr = totalAuctionRiskExposureInr,
            userActualSquareOffPrice = userActualSquareOffPrice,
            diffActualToUcInr = diffActualToUcInr,
            diffActualToUcPercent = diffActualToUcPercent,
            actualLossPerShareInr = actualLossPerShareInr,
            actualTotalLossInr = actualTotalLossInr
        )
    }

    fun getCurrentDateFormatted(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        return sdf.format(Date())
    }
}
