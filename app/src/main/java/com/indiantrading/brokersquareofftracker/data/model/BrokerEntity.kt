package com.indiantrading.brokersquareofftracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "brokers")
data class BrokerEntity(
    @PrimaryKey val code: String, // e.g. MSTOCK, ZERODHA, ANGEL_ONE
    val displayName: String,
    val shortName: String,
    val brandColorHex: String,
    val equityCutoffTime: String, // e.g. "03:15 PM"
    val fnoCutoffTime: String,    // e.g. "03:25 PM"
    val autoSquareOffFeeInr: Double, // ₹50
    val autoSquareOffGstPercent: Double = 18.0,
    val circuitBufferPercentage: Double, // e.g. 5.8% for m.Stock, 2.5% for Zerodha
    val bufferDescription: String,
    val mtmLossWarningPercent: Double,   // e.g. 70.0%
    val mtmLossLiquidationPercent: Double, // e.g. 80.0%
    val shortSellingRestrictedBands: String, // e.g. "2%, 5%, 10% non-F&O"
    val auctionPenaltyPolicy: String,
    val rmsAutoCallRule: String,
    val officialPolicyUrl: String,
    val verifiedIncidentsCount: Int = 0,
    val isVerifiedBroker: Boolean = true
) {
    val totalFeeWithGst: Double
        get() = autoSquareOffFeeInr * (1.0 + autoSquareOffGstPercent / 100.0)
}
