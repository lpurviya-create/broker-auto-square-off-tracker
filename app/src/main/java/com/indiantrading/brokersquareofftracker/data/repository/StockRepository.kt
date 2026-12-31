package com.indiantrading.brokersquareofftracker.data.repository

import com.indiantrading.brokersquareofftracker.data.local.dao.StockDao
import com.indiantrading.brokersquareofftracker.data.model.StockEntity
import kotlinx.coroutines.flow.Flow

class StockRepository(private val stockDao: StockDao) {
    val allStocksOrderedByProximity: Flow<List<StockEntity>> = stockDao.getAllStocksOrderedByProximityToUc()
    val stocksNearUpperCircuit: Flow<List<StockEntity>> = stockDao.getStocksNearUpperCircuit()

    suspend fun getStockBySymbol(symbol: String): StockEntity? = stockDao.getStockBySymbol(symbol)

    fun observeStockBySymbol(symbol: String): Flow<StockEntity?> = stockDao.observeStockBySymbol(symbol)

    suspend fun insertAll(stocks: List<StockEntity>) = stockDao.insertAll(stocks)

    suspend fun update(stock: StockEntity) = stockDao.update(stock)

    suspend fun updateLtp(symbol: String, newLtp: Double) = stockDao.updateLtp(symbol, newLtp)
}
