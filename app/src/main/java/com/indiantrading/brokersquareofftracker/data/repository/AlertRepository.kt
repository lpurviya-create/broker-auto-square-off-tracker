package com.indiantrading.brokersquareofftracker.data.repository

import com.indiantrading.brokersquareofftracker.data.local.dao.MarketAlertDao
import com.indiantrading.brokersquareofftracker.data.model.MarketAlertEntity
import kotlinx.coroutines.flow.Flow

class AlertRepository(private val marketAlertDao: MarketAlertDao) {
    val allAlerts: Flow<List<MarketAlertEntity>> = marketAlertDao.getAllAlerts()
    val unreadAlerts: Flow<List<MarketAlertEntity>> = marketAlertDao.getUnreadAlerts()
    val unreadCount: Flow<Int> = marketAlertDao.getUnreadAlertCount()

    suspend fun insertAlert(alert: MarketAlertEntity): Long = marketAlertDao.insert(alert)

    suspend fun insertAll(alerts: List<MarketAlertEntity>) = marketAlertDao.insertAll(alerts)

    suspend fun markAsRead(id: Long) = marketAlertDao.markAsRead(id)

    suspend fun markAllAsRead() = marketAlertDao.markAllAsRead()

    suspend fun deleteAlert(id: Long) = marketAlertDao.deleteById(id)

    suspend fun clearAll() = marketAlertDao.deleteAll()
}
