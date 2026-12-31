package com.indiantrading.brokersquareofftracker.data.repository

import com.indiantrading.brokersquareofftracker.data.local.dao.SquareOffEventDao
import com.indiantrading.brokersquareofftracker.data.model.SquareOffEventEntity
import com.indiantrading.brokersquareofftracker.data.model.TriggerReason
import com.indiantrading.brokersquareofftracker.data.model.VerificationStatus
import kotlinx.coroutines.flow.Flow

class SquareOffRepository(private val squareOffEventDao: SquareOffEventDao) {
    val allEvents: Flow<List<SquareOffEventEntity>> = squareOffEventDao.getAllEvents()

    fun getEventsByStock(symbol: String): Flow<List<SquareOffEventEntity>> = squareOffEventDao.getEventsByStock(symbol)

    fun getEventsByBroker(brokerCode: String): Flow<List<SquareOffEventEntity>> = squareOffEventDao.getEventsByBroker(brokerCode)

    fun searchEvents(
        stockSymbol: String? = null,
        brokerCode: String? = null,
        triggerReason: TriggerReason? = null,
        verificationStatus: VerificationStatus? = null,
        sortBySequence: Boolean = false,
        sortByGapDesc: Boolean = false
    ): Flow<List<SquareOffEventEntity>> {
        val sanitizedSymbol = if (stockSymbol.isNullOrBlank()) null else stockSymbol.trim().uppercase()
        val sanitizedBroker = if (brokerCode.isNullOrBlank() || brokerCode == "ALL") null else brokerCode
        return squareOffEventDao.searchHistoricalEvents(
            stockSymbol = sanitizedSymbol,
            brokerCode = sanitizedBroker,
            triggerReason = triggerReason,
            verificationStatus = verificationStatus,
            sortBySequence = sortBySequence,
            sortByGapDesc = sortByGapDesc
        )
    }

    suspend fun insertEvent(event: SquareOffEventEntity): Long = squareOffEventDao.insert(event)

    suspend fun insertAll(events: List<SquareOffEventEntity>) = squareOffEventDao.insertAll(events)

    suspend fun getEventById(id: Long): SquareOffEventEntity? = squareOffEventDao.getEventById(id)

    suspend fun deleteEvent(event: SquareOffEventEntity) = squareOffEventDao.delete(event)
}
