package com.indiantrading.brokersquareofftracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rms_policies")
data class RmsPolicyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val brokerCode: String,            // e.g. "MSTOCK", "ZERODHA", "ANGEL_ONE"
    val brokerName: String,            // e.g. "Zerodha Kite"
    val category: PolicyCategory,      // CIRCUIT_LIMIT_BUFFER, CUTOFF_TIMING, etc.
    val title: String,                 // e.g. "Intraday Short Circuit Buffer & Auction Shield"
    val summary: String,               // Brief summary
    val detailedRule: String,          // Complete official wording / RMS procedure
    val numericBufferPercent: Double? = null, // e.g. 2.5
    val cutoffTimeString: String? = null,     // e.g. "03:20 PM"
    val isAutomatedAlgo: Boolean = true,      // Automated algorithmic trigger vs manual RMS desk
    val auctionPenaltyWarning: String = "",   // e.g. "Auction penalty up to 20% + 0.05% exchange fees"
    val lastAuditedDate: String = "2024-10-15",
    val officialReferenceUrl: String = ""
)
