package com.indiantrading.brokersquareofftracker.ui.screens.comparison

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import com.indiantrading.brokersquareofftracker.data.model.RmsPolicyEntity
import com.indiantrading.brokersquareofftracker.data.repository.BrokerRepository
import com.indiantrading.brokersquareofftracker.data.repository.RmsPolicyRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BrokerComparisonUiState(
    val brokers: List<BrokerEntity> = emptyList(),
    val policies: List<RmsPolicyEntity> = emptyList(),
    val searchQuery: String = "",
    val selectedBrokerForDetail: BrokerEntity? = null,
    val sortByBuffer: Boolean = false // If true, sort from tightest buffer to most aggressive
)

class BrokerComparisonViewModel(
    private val brokerRepository: BrokerRepository,
    private val rmsPolicyRepository: RmsPolicyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(BrokerComparisonUiState())
    val uiState: StateFlow<BrokerComparisonUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                brokerRepository.allBrokers,
                rmsPolicyRepository.allPolicies
            ) { brokers, policies ->
                _uiState.update { it.copy(brokers = brokers, policies = policies) }
            }.collect()
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectBrokerForDetail(broker: BrokerEntity?) {
        _uiState.update { it.copy(selectedBrokerForDetail = broker) }
    }

    fun toggleSortByBuffer() {
        _uiState.update { it.copy(sortByBuffer = !it.sortByBuffer) }
    }
}
