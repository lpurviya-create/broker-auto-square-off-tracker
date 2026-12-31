package com.indiantrading.brokersquareofftracker.data.local.dao

import androidx.room.*
import com.indiantrading.brokersquareofftracker.data.model.SquareOffEventEntity
import com.indiantrading.brokersquareofftracker.data.model.TriggerReason
import com.indiantrading.brokersquareofftracker.data.model.VerificationStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface SquareOffEventDao {
    @Query("SELECT * FROM square_off_events ORDER BY eventTimestamp DESC")
    fun getAllEvents(): Flow<List<SquareOffEventEntity>>

    @Query("SELECT * FROM square_off_events WHERE id = :id LIMIT 1")
    suspend fun getEventById(id: Long): SquareOffEventEntity?

    @Query("SELECT * FROM square_off_events WHERE stockSymbol = :symbol ORDER BY eventTimestamp DESC")
    fun getEventsByStock(symbol: String): Flow<List<SquareOffEventEntity>>

    @Query("SELECT * FROM square_off_events WHERE brokerCode = :brokerCode ORDER BY eventTimestamp DESC")
    fun getEventsByBroker(brokerCode: String): Flow<List<SquareOffEventEntity>>

    @Query("""
        SELECT * FROM square_off_events 
        WHERE (:stockSymbol IS NULL OR stockSymbol LIKE '%' || :stockSymbol || '%')
        AND (:brokerCode IS NULL OR brokerCode = :brokerCode)
        AND (:triggerReason IS NULL OR triggerReason = :triggerReason)
        AND (:verificationStatus IS NULL OR verificationStatus = :verificationStatus)
        ORDER BY 
            CASE WHEN :sortBySequence = 1 THEN squareOffSequenceOrder END ASC,
            CASE WHEN :sortByGapDesc = 1 THEN distanceSquareOffToUcPercent END DESC,
            eventTimestamp DESC
    """)
    fun searchHistoricalEvents(
        stockSymbol: String? = null,
        brokerCode: String? = null,
        triggerReason: TriggerReason? = null,
        verificationStatus: VerificationStatus? = null,
        sortBySequence: Boolean = false,
        sortByGapDesc: Boolean = false
    ): Flow<List<SquareOffEventEntity>>

    @Query("SELECT COUNT(*) FROM square_off_events WHERE brokerCode = :brokerCode")
    suspend fun getEventCountForBroker(brokerCode: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: SquareOffEventEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<SquareOffEventEntity>)

    @Delete
    suspend fun delete(event: SquareOffEventEntity)
}
