package com.indiantrading.brokersquareofftracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "square_off_events")
data class SquareOffEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val stockSymbol: String,               // e.g. "SUZLON"
    val stockName: String,                 // e.g. "Suzlon Energy Ltd"
    val brokerCode: String,                // e.g. "MSTOCK"
    val brokerName: String,                // e.g. "m.Stock by Mirae Asset"
    val exchange: Exchange,                // NSE / BSE
    val sellingPrice: Double,              // ₹106.00
    val upperCircuitPrice: Double,         // ₹120.00
    val actualSquareOffPrice: Double,      // ₹113.00
    val diffSellToSquareOffInr: Double,    // actualSquareOffPrice - sellingPrice (e.g. ₹7.00 loss)
    val diffSellToSquareOffPercent: Double,// (actualSquareOffPrice - sellingPrice) / sellingPrice * 100
    val distanceSquareOffToUcInr: Double,  // upperCircuitPrice - actualSquareOffPrice (e.g. ₹7.00)
    val distanceSquareOffToUcPercent: Double, // (upperCircuit - actualSquareOffPrice) / upperCircuit * 100
    val eventTimestamp: Long,              // Epoch ms
    val formattedDate: String,             // "14 Aug 2024, 01:42 PM"
    val triggerReason: TriggerReason,      // Broker RMS Circuit Buffer, MTM Loss, etc.
    val verificationStatus: VerificationStatus, // VERIFIED_CONTRACT_NOTE, etc.
    val dataSource: String,                // e.g. "Contract Note #CN-2024-88421 + Trade Ledger"
    val notes: String = "",
    val squareOffSequenceOrder: Int = 1,   // 1 = First broker to square off on this stock day
    val auctionPenaltyAvoidedInr: Double = 0.0 // Estimated penalty avoided (approx 20% of UC)
) {
    val isLoss: Boolean
        get() = diffSellToSquareOffInr > 0 // In short selling, buying back at higher price is a loss

    val netLossPerShareText: String
        get() = if (isLoss) "-₹%.2f (-%.2f%%)".format(diffSellToSquareOffInr, diffSellToSquareOffPercent)
                else "+₹%.2f (+%.2f%%)".format(-diffSellToSquareOffInr, -diffSellToSquareOffPercent)

    val gapToUcText: String
        get() = "₹%.2f (%.2f%% before UC)".format(distanceSquareOffToUcInr, distanceSquareOffToUcPercent)
}
