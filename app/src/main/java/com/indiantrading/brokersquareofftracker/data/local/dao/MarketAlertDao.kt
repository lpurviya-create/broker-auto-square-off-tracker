package com.indiantrading.brokersquareofftracker.data.local.dao

import androidx.room.*
import com.indiantrading.brokersquareofftracker.data.model.MarketAlertEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MarketAlertDao {
    @Query("SELECT * FROM market_alerts ORDER BY timestamp DESC")
    fun getAllAlerts(): Flow<List<MarketAlertEntity>>

    @Query("SELECT * FROM market_alerts WHERE isRead = 0 ORDER BY timestamp DESC")
    fun getUnreadAlerts(): Flow<List<MarketAlertEntity>>

    @Query("SELECT COUNT(*) FROM market_alerts WHERE isRead = 0")
    fun getUnreadAlertCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(alert: MarketAlertEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(alerts: List<MarketAlertEntity>)

    @Query("UPDATE market_alerts SET isRead = 1 WHERE id = :id")
    suspend fun markAsRead(id: Long)

    @Query("UPDATE market_alerts SET isRead = 1")
    suspend fun markAllAsRead()

    @Query("DELETE FROM market_alerts WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM market_alerts")
    suspend fun deleteAll()
}
