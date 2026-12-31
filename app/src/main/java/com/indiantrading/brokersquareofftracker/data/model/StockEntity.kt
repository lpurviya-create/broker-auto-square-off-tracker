package com.indiantrading.brokersquareofftracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stocks")
data class StockEntity(
    @PrimaryKey val symbol: String, // e.g. SUZLON, IREDA, RVNL
    val companyName: String,
    val exchange: Exchange = Exchange.NSE,
    val ltp: Double,
    val previousClose: Double,
    val upperCircuit: Double,
    val lowerCircuit: Double,
    val circuitBandPercent: Double, // 5.0, 10.0, 20.0
    val isFnO: Boolean,
    val surveillance: SurveillanceCategory = SurveillanceCategory.REGULAR,
    val isIntradayShortAllowed: Boolean = true,
    val dayHigh: Double = ltp,
    val dayLow: Double = ltp,
    val volume: Long = 0L,
    val lastUpdatedTimestamp: Long = System.currentTimeMillis()
) {
    val distanceToUpperCircuitInr: Double
        get() = (upperCircuit - ltp).coerceAtLeast(0.0)

    val distanceToUpperCircuitPercent: Double
        get() = if (upperCircuit > 0) ((upperCircuit - ltp) / upperCircuit * 100.0).coerceAtLeast(0.0) else 0.0

    val changePercent: Double
        get() = if (previousClose > 0) ((ltp - previousClose) / previousClose * 100.0) else 0.0

    val isNearUpperCircuit: Boolean
        get() = distanceToUpperCircuitPercent <= 3.0 // Within 3% of UC
}
