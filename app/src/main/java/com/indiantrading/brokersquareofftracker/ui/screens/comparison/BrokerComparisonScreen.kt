package com.indiantrading.brokersquareofftracker.ui.screens.comparison

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity
import com.indiantrading.brokersquareofftracker.data.model.RmsPolicyEntity
import com.indiantrading.brokersquareofftracker.ui.components.*
import com.indiantrading.brokersquareofftracker.ui.theme.*

@Composable
fun BrokerComparisonScreen(
    viewModel: BrokerComparisonViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    val filteredBrokers = remember(uiState.brokers, uiState.searchQuery, uiState.sortByBuffer) {
        val list = if (uiState.searchQuery.isBlank()) {
            uiState.brokers
        } else {
            uiState.brokers.filter {
                it.displayName.contains(uiState.searchQuery, ignoreCase = true) ||
                it.shortName.contains(uiState.searchQuery, ignoreCase = true)
            }
        }
        if (uiState.sortByBuffer) {
            list.sortedBy { it.circuitBufferPercentage }
        } else {
            list.sortedBy { it.displayName }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Broker Auto Square-Off Comparison",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Text(
                text = "Compare circuit buffer triggers, intraday cutoffs, and RMS auction risk policies across Indian brokers.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // Search & Filter Bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = { viewModel.onSearchQueryChanged(it) },
                    placeholder = { Text("Search broker (m.Stock, Zerodha, Dhan...)", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextTertiary) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = DarkSurface,
                        unfocusedContainerColor = DarkSurface,
                        focusedBorderColor = PrimaryTeal,
                        unfocusedBorderColor = DarkBorder,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    shape = RoundedCornerShape(10.dp)
                )

                FilterChip(
                    selected = uiState.sortByBuffer,
                    onClick = { viewModel.toggleSortByBuffer() },
                    label = {
                        Text(
                            text = if (uiState.sortByBuffer) "Sorted by Buffer" else "Sort: Buffer %",
                            fontSize = 11.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = DarkSurfaceVariant,
                        selectedLabelColor = PrimaryTeal,
                        containerColor = DarkSurface,
                        labelColor = TextSecondary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        borderColor = if (uiState.sortByBuffer) PrimaryTeal else DarkBorder,
                        enabled = true,
                        selected = uiState.sortByBuffer
                    )
                )
            }
        }

        // High Level Comparison Matrix Info Card
        item {
            ComparisonSummaryCard()
        }

        // List of Broker Cards
        items(filteredBrokers) { broker ->
            val brokerPolicies = uiState.policies.filter { it.brokerCode == broker.code }
            BrokerComparisonCard(
                broker = broker,
                policies = brokerPolicies,
                onClick = { viewModel.selectBrokerForDetail(broker) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Detail Bottom Sheet
    uiState.selectedBrokerForDetail?.let { broker ->
        val brokerPolicies = uiState.policies.filter { it.brokerCode == broker.code }
        BrokerDetailSheet(
            broker = broker,
            policies = brokerPolicies,
            onDismiss = { viewModel.selectBrokerForDetail(null) }
        )
    }
}

@Composable
fun ComparisonSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CompareArrows, contentDescription = null, tint = PrimaryTeal, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Key RMS Circuit Difference Explained",
                    color = PrimaryTeal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "• m.Stock triggers earliest (~5.83% before Upper Circuit) to aggressively prevent any auction delivery exposure in cash equities.\n" +
                       "• Zerodha Kite triggers at 2% to 3% buffer and blocks fresh short orders on stocks with 2%, 5%, 10% circuit limits.\n" +
                       "• Dhan provides real-time sound warnings at 70% loss with tightest 2.05% circuit room.\n" +
                       "• Standard auto square-off call & trade fee across brokers: ₹50 + 18% GST = ₹59.00.",
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 17.sp
            )
        }
    }
}

@Composable
fun BrokerComparisonCard(
    broker: BrokerEntity,
    policies: List<RmsPolicyEntity>,
    onClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(
                if (expanded) PrimaryTeal.copy(alpha = 0.5f) else DarkBorder
            )
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row: Brand & Verification
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BrokerBrandChip(
                        shortName = broker.shortName,
                        brandColorHex = broker.brandColorHex
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = broker.displayName,
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${broker.verifiedIncidentsCount} Incidents",
                        color = ElectricBlue,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = TextTertiary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Metrics Grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkSurfaceVariant)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text("Circuit Buffer", color = TextTertiary, fontSize = 10.sp)
                    Text(
                        text = "%.2f%%".format(broker.circuitBufferPercentage),
                        color = if (broker.circuitBufferPercentage >= 5.0) CircuitAmber else PrimaryTeal,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Equity Cutoff", color = TextTertiary, fontSize = 10.sp)
                    Text(
                        text = broker.equityCutoffTime,
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Auto S/O Fee", color = TextTertiary, fontSize = 10.sp)
                    Text(
                        text = "₹%.2f".format(broker.totalFeeWithGst),
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("MTM Trigger", color = TextTertiary, fontSize = 10.sp)
                    Text(
                        text = "%.0f%%".format(broker.mtmLossLiquidationPercent),
                        color = CircuitRed,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = broker.bufferDescription,
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 16.sp
            )

            // Expanded Details
            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Divider(color = DarkBorderSubtle, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Short Restriction Rules:",
                        color = CircuitAmber,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = broker.shortSellingRestrictedBands,
                        color = TextPrimary,
                        fontSize = 11.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Auction Penalty Protection:",
                        color = ElectricBlue,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = broker.auctionPenaltyPolicy,
                        color = TextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = onClick,
                        colors = ButtonDefaults.buttonColors(containerColor = DarkSurfaceElevated),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(14.dp), tint = PrimaryTeal)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("View Full RMS Circular Policies", color = PrimaryTeal, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun BrokerDetailSheet(
    broker: BrokerEntity,
    policies: List<RmsPolicyEntity>,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", color = PrimaryTeal)
            }
        },
        containerColor = DarkSurfaceVariant,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = broker.displayName,
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                BrokerBrandChip(shortName = broker.shortName, brandColorHex = broker.brandColorHex)
            }
        },
        text = {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Text(
                        text = "Official RMS Policy Rules & Circulars",
                        color = PrimaryTeal,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(policies) { policy ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        shape = RoundedCornerShape(8.dp),
                        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = policy.title,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = policy.detailedRule,
                                color = TextSecondary,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                            if (policy.auctionPenaltyWarning.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "⚠️ ${policy.auctionPenaltyWarning}",
                                    color = CircuitAmber,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Official Portal: ${broker.officialPolicyUrl}",
                        color = TextTertiary,
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    )
}
