package com.indiantrading.brokersquareofftracker.data.local.dao

import androidx.room.*
import com.indiantrading.brokersquareofftracker.data.model.CalculationRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CalculationRecordDao {
    @Query("SELECT * FROM calculation_records ORDER BY timestamp DESC")
    fun getAllCalculations(): Flow<List<CalculationRecordEntity>>

    @Query("SELECT * FROM calculation_records WHERE stockSymbol = :symbol ORDER BY timestamp DESC")
    fun getCalculationsForStock(symbol: String): Flow<List<CalculationRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: CalculationRecordEntity): Long

    @Delete
    suspend fun delete(record: CalculationRecordEntity)

    @Query("DELETE FROM calculation_records")
    suspend fun deleteAll()
}
