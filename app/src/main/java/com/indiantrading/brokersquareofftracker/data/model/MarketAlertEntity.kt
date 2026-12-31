package com.indiantrading.brokersquareofftracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "market_alerts")
data class MarketAlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val alertType: AlertType,
    val severity: AlertSeverity,
    val title: String,
    val message: String,
    val stockSymbol: String? = null,
    val stockName: String? = null,
    val brokerCode: String? = null,
    val brokerName: String? = null,
    val upperCircuitPrice: Double? = null,
    val ltpAtAlert: Double? = null,
    val distanceToUcPercent: Double? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val formattedTime: String,
    val isRead: Boolean = false,
    val isUserCreated: Boolean = false
)
