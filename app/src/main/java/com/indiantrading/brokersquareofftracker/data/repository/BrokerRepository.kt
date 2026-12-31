package com.indiantrading.brokersquareofftracker.data.repository

import com.indiantrading.brokersquareofftracker.data.local.dao.BrokerDao
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import kotlinx.coroutines.flow.Flow

class BrokerRepository(private val brokerDao: BrokerDao) {
    val allBrokers: Flow<List<BrokerEntity>> = brokerDao.getAllBrokers()

    suspend fun getBrokerByCode(code: String): BrokerEntity? = brokerDao.getBrokerByCode(code)

    fun observeBrokerByCode(code: String): Flow<BrokerEntity?> = brokerDao.observeBrokerByCode(code)

    suspend fun insertAll(brokers: List<BrokerEntity>) = brokerDao.insertAll(brokers)

    suspend fun update(broker: BrokerEntity) = brokerDao.update(broker)

    suspend fun updateIncidentCount(code: String, count: Int) = brokerDao.updateIncidentCount(code, count)
}
