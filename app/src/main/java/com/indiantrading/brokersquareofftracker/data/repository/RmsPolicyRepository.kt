package com.indiantrading.brokersquareofftracker.data.repository

import com.indiantrading.brokersquareofftracker.data.local.dao.RmsPolicyDao
import com.indiantrading.brokersquareofftracker.data.model.PolicyCategory
import com.indiantrading.brokersquareofftracker.data.model.RmsPolicyEntity
import kotlinx.coroutines.flow.Flow

class RmsPolicyRepository(private val rmsPolicyDao: RmsPolicyDao) {
    val allPolicies: Flow<List<RmsPolicyEntity>> = rmsPolicyDao.getAllPolicies()

    fun getPoliciesForBroker(brokerCode: String): Flow<List<RmsPolicyEntity>> = rmsPolicyDao.getPoliciesForBroker(brokerCode)

    fun getPoliciesByCategory(category: PolicyCategory): Flow<List<RmsPolicyEntity>> = rmsPolicyDao.getPoliciesByCategory(category)

    suspend fun insertAll(policies: List<RmsPolicyEntity>) = rmsPolicyDao.insertAll(policies)

    suspend fun insert(policy: RmsPolicyEntity) = rmsPolicyDao.insert(policy)
}
