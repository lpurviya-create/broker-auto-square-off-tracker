package com.indiantrading.brokersquareofftracker.data.local.dao

import androidx.room.*
import com.indiantrading.brokersquareofftracker.data.model.StockEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StockDao {
    @Query("SELECT * FROM stocks ORDER BY ((upperCircuit - ltp) / upperCircuit) ASC")
    fun getAllStocksOrderedByProximityToUc(): Flow<List<StockEntity>>

    @Query("SELECT * FROM stocks WHERE ((upperCircuit - ltp) / upperCircuit * 100.0) <= 3.0 ORDER BY ((upperCircuit - ltp) / upperCircuit) ASC")
    fun getStocksNearUpperCircuit(): Flow<List<StockEntity>>

    @Query("SELECT * FROM stocks WHERE symbol = :symbol LIMIT 1")
    suspend fun getStockBySymbol(symbol: String): StockEntity?

    @Query("SELECT * FROM stocks WHERE symbol = :symbol LIMIT 1")
    fun observeStockBySymbol(symbol: String): Flow<StockEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(stocks: List<StockEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(stock: StockEntity)

    @Update
    suspend fun update(stock: StockEntity)

    @Query("UPDATE stocks SET ltp = :newLtp, dayHigh = MAX(dayHigh, :newLtp), dayLow = MIN(dayLow, :newLtp), lastUpdatedTimestamp = :timestamp WHERE symbol = :symbol")
    suspend fun updateLtp(symbol: String, newLtp: Double, timestamp: Long = System.currentTimeMillis())
}
