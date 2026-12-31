package com.indiantrading.brokersquareofftracker.ui.screens.database

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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
import com.indiantrading.brokersquareofftracker.ui.screens.dashboard.EventDetailDialog
import com.indiantrading.brokersquareofftracker.ui.theme.*

@Composable
fun SquareOffDatabaseScreen(
    viewModel: SquareOffDatabaseViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { viewModel.toggleAddDialog(true) },
                containerColor = PrimaryTeal,
                contentColor = DarkBackground,
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Log Incident", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(DarkBackground)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Auto Square-Off Price Database",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
                Text(
                    text = "Verified historical intraday square-off prices before Upper Circuit across Indian brokers.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = uiState.searchStockQuery,
                    onValueChange = { viewModel.onSearchQueryChanged(it) },
                    placeholder = { Text("Search by stock (e.g. SUZLON, IREDA...)", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextTertiary) },
                    modifier = Modifier.fillMaxWidth(),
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
            }

            // Broker Filter Chips
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        FilterChip(
                            selected = uiState.selectedBrokerFilter == "ALL",
                            onClick = { viewModel.onBrokerFilterChanged("ALL") },
                            label = { Text("All Brokers (${uiState.events.size})", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DarkSurfaceVariant,
                                selectedLabelColor = PrimaryTeal,
                                containerColor = DarkSurface,
                                labelColor = TextSecondary
                            )
                        )
                    }

                    items(uiState.brokers) { broker ->
                        FilterChip(
                            selected = uiState.selectedBrokerFilter == broker.code,
                            onClick = { viewModel.onBrokerFilterChanged(broker.code) },
                            label = { Text(broker.shortName, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DarkSurfaceVariant,
                                selectedLabelColor = PrimaryTeal,
                                containerColor = DarkSurface,
                                labelColor = TextSecondary
                            )
                        )
                    }
                }
            }

            // Historical Search Questions & Sort Switches
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = uiState.sortBySequence,
                        onClick = { viewModel.toggleSortBySequence() },
                        label = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(13.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Who squared off first?", fontSize = 11.sp)
                            }
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF0A2540),
                            selectedLabelColor = ElectricBlue,
                            containerColor = DarkSurface,
                            labelColor = TextSecondary
                        )
                    )

                    FilterChip(
                        selected = uiState.sortByGapDesc,
                        onClick = { viewModel.toggleSortByGap() },
                        label = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Straighten, contentDescription = null, modifier = Modifier.size(13.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Largest Gap to UC", fontSize = 11.sp)
                            }
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF281845),
                            selectedLabelColor = PurpleAccent,
                            containerColor = DarkSurface,
                            labelColor = TextSecondary
                        )
                    )
                }
            }

            // Database Events Count Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Verified Historical Records (${uiState.events.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "Tap row for audit proof",
                        color = TextTertiary,
                        fontSize = 11.sp
                    )
                }
            }

            // List of Database Records
            if (uiState.events.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.SearchOff, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(40.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("No matching verified square-off events found.", color = TextSecondary)
                        }
                    }
                }
            } else {
                items(uiState.events) { event ->
                    SquareOffDatabaseCard(
                        event = event,
                        onClick = { viewModel.selectEvent(event) }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }

    // Detail Dialog
    uiState.selectedEventForDetail?.let { event ->
        EventDetailDialog(
            event = event,
            onDismiss = { viewModel.selectEvent(null) }
        )
    }

    // Add Incident Dialog
    if (uiState.showAddEventDialog) {
        AddIncidentDialog(
            brokers = uiState.brokers,
            onDismiss = { viewModel.toggleAddDialog(false) },
            onSubmit = { symbol, name, broker, sellPrice, ucPrice, soPrice, trigger, verification, proof, notes ->
                viewModel.addNewEvent(symbol, name, broker, sellPrice, ucPrice, soPrice, trigger, verification, proof, notes)
            }
        )
    }
}

@Composable
fun SquareOffDatabaseCard(
    event: SquareOffEventEntity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row: Stock, Exchange, Broker, Order Sequence
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = event.stockSymbol,
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "• ${event.exchange.name}",
                        color = TextTertiary,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    BrokerBrandChip(
                        shortName = event.brokerName.split(" ").first(),
                        brandColorHex = "#387ED1"
                    )
                }

                if (event.squareOffSequenceOrder == 1) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF332000))
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Bolt, contentDescription = null, tint = CircuitAmber, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text("1st Squared-Off", color = CircuitAmber, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = event.stockName,
                color = TextSecondary,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 4 Column Financial Data Matrix
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkSurfaceVariant)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text("Sell Price", color = TextTertiary, fontSize = 10.sp)
                    Text("₹%.2f".format(event.sellingPrice), color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Auto Square-Off", color = CircuitAmber, fontSize = 10.sp)
                    Text("₹%.2f".format(event.actualSquareOffPrice), color = CircuitAmber, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Upper Circuit", color = CircuitRed, fontSize = 10.sp)
                    Text("₹%.2f".format(event.upperCircuitPrice), color = CircuitRed, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Diff / Loss", color = RedLoss, fontSize = 10.sp)
                    Text(event.netLossPerShareText, color = RedLoss, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Buffer Gap to Upper Circuit & Trigger Reason
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.SpaceBar, contentDescription = null, tint = PrimaryTeal, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Gap before UC: ₹%.2f (%.2f%%)".format(
                            event.distanceSquareOffToUcInr,
                            event.distanceSquareOffToUcPercent
                        ),
                        color = PrimaryTeal,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Text(
                    text = event.formattedDate,
                    color = TextTertiary,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = DarkBorderSubtle, thickness = 1.dp)
            Spacer(modifier = Modifier.height(8.dp))

            // Verification & Reason
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = event.triggerReason.title,
                    color = TextSecondary,
                    fontSize = 11.sp,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )
                VerificationBadge(status = event.verificationStatus)
            }
        }
    }
}

@Composable
fun AddIncidentDialog(
    brokers: List<BrokerEntity>,
    onDismiss: () -> Unit,
    onSubmit: (
        symbol: String,
        name: String,
        brokerCode: String,
        sellPrice: Double,
        ucPrice: Double,
        soPrice: Double,
        trigger: TriggerReason,
        verification: VerificationStatus,
        proof: String,
        notes: String
    ) -> Unit
) {
    var symbol by remember { mutableStateOf("SUZLON") }
    var stockName by remember { mutableStateOf("Suzlon Energy Ltd") }
    var selectedBrokerCode by remember { mutableStateOf(brokers.firstOrNull()?.code ?: "MSTOCK") }
    var sellPriceStr by remember { mutableStateOf("106.00") }
    var ucPriceStr by remember { mutableStateOf("120.00") }
    var soPriceStr by remember { mutableStateOf("113.00") }
    var proofStr by remember { mutableStateOf("Contract Note #2024-XXXX") }
    var notesStr by remember { mutableStateOf("Auto squared off before Upper Circuit") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = {
                    val sell = sellPriceStr.toDoubleOrNull() ?: 100.0
                    val uc = ucPriceStr.toDoubleOrNull() ?: 120.0
                    val so = soPriceStr.toDoubleOrNull() ?: 113.0
                    onSubmit(
                        symbol, stockName, selectedBrokerCode, sell, uc, so,
                        TriggerReason.CIRCUIT_BUFFER_RMS_PREVENTION,
                        VerificationStatus.USER_CROWDSOURCED_VERIFIED,
                        proofStr, notesStr
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryTeal)
            ) {
                Text("Save Event", color = DarkBackground, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = TextSecondary) }
        },
        containerColor = DarkSurfaceVariant,
        title = { Text("Log Verified Square-Off Event", color = TextPrimary, fontWeight = FontWeight.Bold) },
        text = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    OutlinedTextField(
                        value = symbol,
                        onValueChange = { symbol = it },
                        label = { Text("Stock Symbol") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
                item {
                    OutlinedTextField(
                        value = stockName,
                        onValueChange = { stockName = it },
                        label = { Text("Company Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
                item {
                    Text("Select Broker:", color = TextSecondary, fontSize = 12.sp)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(brokers) { b ->
                            FilterChip(
                                selected = selectedBrokerCode == b.code,
                                onClick = { selectedBrokerCode = b.code },
                                label = { Text(b.shortName, fontSize = 11.sp) }
                            )
                        }
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = sellPriceStr,
                            onValueChange = { sellPriceStr = it },
                            label = { Text("Sell Price (₹)") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = ucPriceStr,
                            onValueChange = { ucPriceStr = it },
                            label = { Text("UC Price (₹)") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                }
                item {
                    OutlinedTextField(
                        value = soPriceStr,
                        onValueChange = { soPriceStr = it },
                        label = { Text("Actual Auto Square-Off Price (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
                item {
                    OutlinedTextField(
                        value = proofStr,
                        onValueChange = { proofStr = it },
                        label = { Text("Contract Note / Trade Book Proof") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
                item {
                    OutlinedTextField(
                        value = notesStr,
                        onValueChange = { notesStr = it },
                        label = { Text("Notes & Trigger Context") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }
        }
    )
}
