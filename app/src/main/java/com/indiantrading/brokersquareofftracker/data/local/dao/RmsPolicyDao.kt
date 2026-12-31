package com.indiantrading.brokersquareofftracker.data.local.dao

import androidx.room.*
import com.indiantrading.brokersquareofftracker.data.model.PolicyCategory
import com.indiantrading.brokersquareofftracker.data.model.RmsPolicyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RmsPolicyDao {
    @Query("SELECT * FROM rms_policies ORDER BY brokerName ASC, category ASC")
    fun getAllPolicies(): Flow<List<RmsPolicyEntity>>

    @Query("SELECT * FROM rms_policies WHERE brokerCode = :brokerCode ORDER BY category ASC")
    fun getPoliciesForBroker(brokerCode: String): Flow<List<RmsPolicyEntity>>

    @Query("SELECT * FROM rms_policies WHERE category = :category ORDER BY brokerName ASC")
    fun getPoliciesByCategory(category: PolicyCategory): Flow<List<RmsPolicyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(policies: List<RmsPolicyEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(policy: RmsPolicyEntity)
}
