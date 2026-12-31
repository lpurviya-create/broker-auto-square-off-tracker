package com.indiantrading.brokersquareofftracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calculation_records")
data class CalculationRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val stockSymbol: String,
    val stockName: String,
    val sellingPrice: Double,
    val upperCircuitPrice: Double,
    val brokerCode: String,
    val brokerName: String,
    val quantity: Int = 100,
    val initialMarginPaid: Double = 0.0,
    
    // Calculated values
    val distanceToUpperCircuitInr: Double,
    val distanceToUpperCircuitPercent: Double,
    val estimatedRmsSquareOffPrice: Double, // Dynamic estimate based on broker policy
    val estimatedRmsBufferPercent: Double,  // e.g. 5.8% for m.Stock, 2.5% for Zerodha
    val estimatedLossAtRmsInr: Double,      // Loss per share if squared off at estimated price
    val totalEstimatedLossInr: Double,      // Total loss for quantity
    val lossIfLockedInUcInr: Double,        // Loss if hits UC directly
    val maxAuctionRiskExposureInr: Double,  // Potential auction penalty (up to 20% over UC)
    
    // User actual input
    val userActualSquareOffPrice: Double? = null,
    val diffActualToUcInr: Double? = null,
    val diffActualToUcPercent: Double? = null,
    val userActualLossInr: Double? = null,

    // Audit and classification
    val isEstimatedRule: Boolean = true, // ALWAYS true for calculator estimates to satisfy strict prompt constraint
    val estimateDisclaimer: String = "ESTIMATED RMS TRIGGER: Dynamic projection based on historical policy buffer. Not a guaranteed exchange execution price.",
    val timestamp: Long = System.currentTimeMillis(),
    val formattedDate: String
)
