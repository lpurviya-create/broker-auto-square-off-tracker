package com.indiantrading.brokersquareofftracker.ui.screens.policies

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.indiantrading.brokersquareofftracker.data.model.*
import com.indiantrading.brokersquareofftracker.ui.components.*
import com.indiantrading.brokersquareofftracker.ui.theme.*

@Composable
fun AlertsAndPoliciesScreen(
    viewModel: AlertsAndPoliciesViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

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
                text = "RMS Policies & Real-time Alerts",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Text(
                text = "Broker risk guidelines, short delivery auction mechanics, and live circuit proximity alerts.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // Segmented Tabs: 0 = Live Alerts, 1 = RMS Knowledge Base
        item {
            TabRow(
                selectedTabIndex = uiState.selectedTab,
                containerColor = DarkSurface,
                contentColor = PrimaryTeal,
                divider = { Divider(color = DarkBorderSubtle) },
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, DarkBorder, RoundedCornerShape(10.dp))
            ) {
                Tab(
                    selected = uiState.selectedTab == 0,
                    onClick = { viewModel.setSelectedTab(0) },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Market Alerts", fontWeight = FontWeight.Bold)
                            if (uiState.unreadAlertsCount > 0) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(CircuitRed)
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        "${uiState.unreadAlertsCount}",
                                        color = TextPrimary,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                )
                Tab(
                    selected = uiState.selectedTab == 1,
                    onClick = { viewModel.setSelectedTab(1) },
                    text = { Text("Broker RMS Rules", fontWeight = FontWeight.Bold) }
                )
            }
        }

        if (uiState.selectedTab == 0) {
            // TAB 0: LIVE ALERTS
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { viewModel.toggleCreateAlert(true) }) {
                        Icon(Icons.Default.AddAlert, contentDescription = null, tint = PrimaryTeal, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Add Circuit Watch", color = PrimaryTeal, fontSize = 12.sp)
                    }

                    if (uiState.unreadAlertsCount > 0) {
                        TextButton(onClick = { viewModel.markAllAsRead() }) {
                            Text("Mark All Read", color = TextSecondary, fontSize = 12.sp)
                        }
                    }
                }
            }

            if (uiState.alerts.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                        Text("No active alerts at the moment.", color = TextSecondary)
                    }
                }
            } else {
                items(uiState.alerts) { alert ->
                    AlertNotificationCard(
                        alert = alert,
                        onMarkRead = { viewModel.markAlertAsRead(alert.id) },
                        onDelete = { viewModel.deleteAlert(alert.id) }
                    )
                }
            }
        } else {
            // TAB 1: RMS POLICIES & SEBI MECHANICS
            item {
                AuctionMechanismExplainerCard()
            }

            item {
                Text(
                    text = "Filter by RMS Category:",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = uiState.selectedCategory == null,
                            onClick = { viewModel.setSelectedCategory(null) },
                            label = { Text("All Rules (${uiState.policies.size})", fontSize = 11.sp) }
                        )
                    }
                    items(PolicyCategory.values()) { category ->
                        FilterChip(
                            selected = uiState.selectedCategory == category,
                            onClick = { viewModel.setSelectedCategory(category) },
                            label = { Text(category.title, fontSize = 11.sp) }
                        )
                    }
                }
            }

            val filteredPolicies = if (uiState.selectedCategory == null) {
                uiState.policies
            } else {
                uiState.policies.filter { it.category == uiState.selectedCategory }
            }

            items(filteredPolicies) { policy ->
                RmsPolicyItemCard(policy = policy)
            }
        }

        item {
            Spacer(modifier = Modifier.height(30.dp))
        }
    }

    if (uiState.showCreateAlertSheet) {
        CreateAlertSheet(
            stocks = uiState.stocks,
            brokers = uiState.brokers,
            onDismiss = { viewModel.toggleCreateAlert(false) },
            onCreate = { symbol, threshold, broker ->
                viewModel.createCustomAlert(symbol, threshold, broker)
            }
        )
    }
}

@Composable
fun AlertNotificationCard(
    alert: MarketAlertEntity,
    onMarkRead: () -> Unit,
    onDelete: () -> Unit
) {
    val borderColor = when (alert.severity) {
        AlertSeverity.CRITICAL -> CircuitRed
        AlertSeverity.WARNING -> CircuitAmber
        AlertSeverity.INFO -> ElectricBlue
    }

    val icon = when (alert.alertType) {
        AlertType.CIRCUIT_APPROACHING -> Icons.Default.Warning
        AlertType.BROKER_RESTRICTION_CHANGE -> Icons.Default.Block
        AlertType.RMS_POLICY_UPDATE -> Icons.Default.Policy
        AlertType.CIRCUIT_HIT_FREEZE -> Icons.Default.Lock
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onMarkRead() },
        colors = CardDefaults.cardColors(
            containerColor = if (alert.isRead) DarkSurface else Color(0xFF181E2B)
        ),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(
                if (!alert.isRead) borderColor.copy(alpha = 0.8f) else DarkBorder
            )
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(imageVector = icon, contentDescription = null, tint = borderColor, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = alert.title,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = alert.formattedTime, color = TextTertiary, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    Spacer(modifier = Modifier.width(4.dp))
                    IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(14.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = alert.message,
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 16.sp
            )

            if (alert.upperCircuitPrice != null && alert.ltpAtAlert != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(DarkSurfaceVariant)
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("LTP: ₹%.2f".format(alert.ltpAtAlert), color = TextPrimary, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                    Text("Upper Circuit: ₹%.2f".format(alert.upperCircuitPrice), color = CircuitRed, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                    Text("Gap: %.2f%%".format(alert.distanceToUcPercent ?: 0.0), color = PrimaryTeal, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
            }
        }
    }
}

@Composable
fun AuctionMechanismExplainerCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E)),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(PurpleAccent.copy(alpha = 0.5f)))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Gavel, contentDescription = null, tint = PurpleAccent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "SEBI Auction Penalty: Why Brokers Square Off Before UC",
                    color = PurpleAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "When an intraday trader sells short (MIS) and the stock locks into Upper Circuit, the order book has ONLY BUYERS and ZERO SELLERS. The trader CANNOT buy back.\n\n" +
                       "• Short Delivery Default: The trader fails to deliver shares on T+1 settlement.\n" +
                       "• Exchange Auction Market: The exchange procures shares in the auction market, where offers can be up to 20% higher than the day's high.\n" +
                       "• Penalty & Close-Out: If shares are unavailable in auction, the exchange closes out the trade at the highest price since the trade date + 20% penalty!\n\n" +
                       "To protect clients and the brokerage from catastrophic negative ledger balances, brokers enforce automated circuit buffers (m.Stock ~5.8%, Zerodha ~2.5%, Angel ~2.65%) to buy back positions before the freeze.",
                color = TextSecondary,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
fun RmsPolicyItemCard(policy: RmsPolicyEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(10.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = policy.brokerName,
                    color = ElectricBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = policy.category.title,
                    color = TextTertiary,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = policy.title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = policy.detailedRule,
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 16.sp
            )

            if (policy.numericBufferPercent != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = PrimaryTeal, modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Enforced Buffer: %.2f%% below Upper Circuit".format(policy.numericBufferPercent),
                        color = PrimaryTeal,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun CreateAlertSheet(
    stocks: List<StockEntity>,
    brokers: List<BrokerEntity>,
    onDismiss: () -> Unit,
    onCreate: (String, Double, String) -> Unit
) {
    var selectedSymbol by remember { mutableStateOf(stocks.firstOrNull()?.symbol ?: "SUZLON") }
    var selectedBroker by remember { mutableStateOf(brokers.firstOrNull()?.code ?: "MSTOCK") }
    var thresholdPercentStr by remember { mutableStateOf("2.5") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = {
                    val threshold = thresholdPercentStr.toDoubleOrNull() ?: 2.5
                    onCreate(selectedSymbol, threshold, selectedBroker)
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryTeal)
            ) {
                Text("Create Alert", color = DarkBackground, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = TextSecondary) }
        },
        containerColor = DarkSurfaceVariant,
        title = { Text("Set Custom Circuit Proximity Alert", color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Select Stock to Monitor:", color = TextSecondary, fontSize = 12.sp)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(stocks) { s ->
                        FilterChip(
                            selected = selectedSymbol == s.symbol,
                            onClick = { selectedSymbol = s.symbol },
                            label = { Text(s.symbol, fontSize = 11.sp) }
                        )
                    }
                }

                Text("Select Broker RMS Policy:", color = TextSecondary, fontSize = 12.sp)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(brokers) { b ->
                        FilterChip(
                            selected = selectedBroker == b.code,
                            onClick = { selectedBroker = b.code },
                            label = { Text(b.shortName, fontSize = 11.sp) }
                        )
                    }
                }

                OutlinedTextField(
                    value = thresholdPercentStr,
                    onValueChange = { thresholdPercentStr = it },
                    label = { Text("Alert Threshold (% before Upper Circuit)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }
    )
}
