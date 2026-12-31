package com.indiantrading.brokersquareofftracker.ui.screens.database

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indiantrading.brokersquareofftracker.data.model.*
import com.indiantrading.brokersquareofftracker.data.repository.BrokerRepository
import com.indiantrading.brokersquareofftracker.data.repository.SquareOffRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DatabaseUiState(
    val events: List<SquareOffEventEntity> = emptyList(),
    val brokers: List<BrokerEntity> = emptyList(),
    val searchStockQuery: String = "",
    val selectedBrokerFilter: String = "ALL", // "ALL", "MSTOCK", "ZERODHA", etc.
    val selectedTriggerReason: TriggerReason? = null,
    val selectedVerificationFilter: VerificationStatus? = null,
    val sortBySequence: Boolean = false, // Which broker squared off first
    val sortByGapDesc: Boolean = false,  // Highest gap to UC
    val selectedEventForDetail: SquareOffEventEntity? = null,
    val showAddEventDialog: Boolean = false
)

class SquareOffDatabaseViewModel(
    private val squareOffRepository: SquareOffRepository,
    private val brokerRepository: BrokerRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _brokerFilter = MutableStateFlow("ALL")
    private val _triggerFilter = MutableStateFlow<TriggerReason?>(null)
    private val _verificationFilter = MutableStateFlow<VerificationStatus?>(null)
    private val _sortBySequence = MutableStateFlow(false)
    private val _sortByGap = MutableStateFlow(false)
    private val _selectedEvent = MutableStateFlow<SquareOffEventEntity?>(null)
    private val _showAddDialog = MutableStateFlow(false)

    private val _uiState = MutableStateFlow(DatabaseUiState())
    val uiState: StateFlow<DatabaseUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            brokerRepository.allBrokers.collect { brokers ->
                _uiState.update { it.copy(brokers = brokers) }
            }
        }

        val searchFiltersFlow = combine(
            _searchQuery,
            _brokerFilter,
            _triggerFilter,
            _verificationFilter
        ) { query, broker, trigger, verification ->
            FilterQuadruple(query, broker, trigger, verification)
        }

        val sortFiltersFlow = combine(
            _sortBySequence,
            _sortByGap
        ) { sortSeq, sortGap ->
            Pair(sortSeq, sortGap)
        }

        viewModelScope.launch {
            combine(searchFiltersFlow, sortFiltersFlow) { filters, sort ->
                Params(
                    filters.query,
                    filters.broker,
                    filters.trigger,
                    filters.verification,
                    sort.first,
                    sort.second
                )
            }.flatMapLatest { p ->
                squareOffRepository.searchEvents(
                    stockSymbol = p.query,
                    brokerCode = p.broker,
                    triggerReason = p.trigger,
                    verificationStatus = p.verification,
                    sortBySequence = p.sortSeq,
                    sortByGapDesc = p.sortGap
                )
            }.collect { events ->
                _uiState.update {
                    it.copy(
                        events = events,
                        searchStockQuery = _searchQuery.value,
                        selectedBrokerFilter = _brokerFilter.value,
                        selectedTriggerReason = _triggerFilter.value,
                        selectedVerificationFilter = _verificationFilter.value,
                        sortBySequence = _sortBySequence.value,
                        sortByGapDesc = _sortByGap.value
                    )
                }
            }
        }
    }

    private data class FilterQuadruple(
        val query: String,
        val broker: String,
        val trigger: TriggerReason?,
        val verification: VerificationStatus?
    )

    private data class Params(
        val query: String,
        val broker: String,
        val trigger: TriggerReason?,
        val verification: VerificationStatus?,
        val sortSeq: Boolean,
        val sortGap: Boolean
    )

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onBrokerFilterChanged(brokerCode: String) {
        _brokerFilter.value = brokerCode
    }

    fun onTriggerFilterChanged(trigger: TriggerReason?) {
        _triggerFilter.value = trigger
    }

    fun onVerificationFilterChanged(status: VerificationStatus?) {
        _verificationFilter.value = status
    }

    fun toggleSortBySequence() {
        val newVal = !_sortBySequence.value
        _sortBySequence.value = newVal
        if (newVal) _sortByGap.value = false
    }

    fun toggleSortByGap() {
        val newVal = !_sortByGap.value
        _sortByGap.value = newVal
        if (newVal) _sortBySequence.value = false
    }

    fun selectEvent(event: SquareOffEventEntity?) {
        _selectedEvent.value = event
        _uiState.update { it.copy(selectedEventForDetail = event) }
    }

    fun toggleAddDialog(show: Boolean) {
        _showAddDialog.value = show
        _uiState.update { it.copy(showAddEventDialog = show) }
    }

    fun addNewEvent(
        symbol: String,
        stockName: String,
        brokerCode: String,
        sellingPrice: Double,
        upperCircuit: Double,
        squareOffPrice: Double,
        triggerReason: TriggerReason,
        verificationStatus: VerificationStatus,
        dataSource: String,
        notes: String
    ) {
        viewModelScope.launch {
            val broker = _uiState.value.brokers.find { it.code == brokerCode }
            val brokerName = broker?.displayName ?: brokerCode
            val diffInr = squareOffPrice - sellingPrice
            val diffPercent = (diffInr / sellingPrice) * 100.0
            val gapToUcInr = upperCircuit - squareOffPrice
            val gapToUcPercent = (gapToUcInr / upperCircuit) * 100.0
            val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())

            val event = SquareOffEventEntity(
                stockSymbol = symbol.trim().uppercase(),
                stockName = stockName.trim(),
                brokerCode = brokerCode,
                brokerName = brokerName,
                exchange = Exchange.NSE,
                sellingPrice = sellingPrice,
                upperCircuitPrice = upperCircuit,
                actualSquareOffPrice = squareOffPrice,
                diffSellToSquareOffInr = diffInr,
                diffSellToSquareOffPercent = diffPercent,
                distanceSquareOffToUcInr = gapToUcInr,
                distanceSquareOffToUcPercent = gapToUcPercent,
                eventTimestamp = System.currentTimeMillis(),
                formattedDate = sdf.format(Date()),
                triggerReason = triggerReason,
                verificationStatus = verificationStatus,
                dataSource = dataSource,
                notes = notes,
                squareOffSequenceOrder = 1,
                auctionPenaltyAvoidedInr = upperCircuit * 0.20
            )
            squareOffRepository.insertEvent(event)
            _showAddDialog.value = false
            _uiState.update { it.copy(showAddEventDialog = false) }
        }
    }
}
