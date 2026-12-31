package com.indiantrading.brokersquareofftracker.data.repository

import com.indiantrading.brokersquareofftracker.data.local.dao.CalculationRecordDao
import com.indiantrading.brokersquareofftracker.data.model.CalculationRecordEntity
import kotlinx.coroutines.flow.Flow

class CalculatorRepository(private val calculationRecordDao: CalculationRecordDao) {
    val allCalculations: Flow<List<CalculationRecordEntity>> = calculationRecordDao.getAllCalculations()

    fun getCalculationsForStock(symbol: String): Flow<List<CalculationRecordEntity>> =
        calculationRecordDao.getCalculationsForStock(symbol)

    suspend fun saveCalculation(record: CalculationRecordEntity): Long =
        calculationRecordDao.insert(record)

    suspend fun deleteCalculation(record: CalculationRecordEntity) =
        calculationRecordDao.delete(record)

    suspend fun clearHistory() = calculationRecordDao.deleteAll()
}
