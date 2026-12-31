package com.indiantrading.brokersquareofftracker.data.local.dao

import androidx.room.*
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BrokerDao {
    @Query("SELECT * FROM brokers ORDER BY displayName ASC")
    fun getAllBrokers(): Flow<List<BrokerEntity>>

    @Query("SELECT * FROM brokers WHERE code = :code LIMIT 1")
    suspend fun getBrokerByCode(code: String): BrokerEntity?

    @Query("SELECT * FROM brokers WHERE code = :code LIMIT 1")
    fun observeBrokerByCode(code: String): Flow<BrokerEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(brokers: List<BrokerEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(broker: BrokerEntity)

    @Update
    suspend fun update(broker: BrokerEntity)

    @Query("UPDATE brokers SET verifiedIncidentsCount = :count WHERE code = :code")
    suspend fun updateIncidentCount(code: String, count: Int)
}
