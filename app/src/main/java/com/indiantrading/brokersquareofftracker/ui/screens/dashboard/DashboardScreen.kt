package com.indiantrading.brokersquareofftracker.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import com.indiantrading.brokersquareofftracker.data.model.SquareOffEventEntity
import com.indiantrading.brokersquareofftracker.data.model.StockEntity
import com.indiantrading.brokersquareofftracker.ui.components.*
import com.indiantrading.brokersquareofftracker.ui.theme.*

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onNavigateToCalculatorWithStock: (String, Double, Double) -> Unit,
    onNavigateToDatabase: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            DashboardHeader(
                isLiveFeedActive = uiState.isLiveFeedActive,
                onToggleLiveFeed = { viewModel.toggleLiveFeed() },
                onTriggerSpike = { viewModel.triggerCircuitSpike("SUZLON") }
            )
        }

        // Summary KPI Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    title = "Stocks Near UC",
                    value = "${uiState.criticalNearUcCount}",
                    subtitle = "Within 3% limit",
                    valueColor = if (uiState.criticalNearUcCount > 0) CircuitRed else PrimaryTeal,
                    icon = Icons.Default.Warning,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Verified Events",
                    value = "${uiState.recentEvents.size}+",
                    subtitle = "Contract notes",
                    valueColor = ElectricBlue,
                    icon = Icons.Default.Verified,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "EOD Cutoff",
                    value = "03:15 PM",
                    subtitle = "m.Stock / Angel",
                    valueColor = CircuitAmber,
                    icon = Icons.Default.AccessTime,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Example Scenario Spotlight Card
        item {
            SpotlightScenarioCard(
                onOpenInCalculator = {
                    onNavigateToCalculatorWithStock("SUZLON", 106.00, 120.00)
                }
            )
        }

        // Section Title: Real-time Circuit Radar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (uiState.isLiveFeedActive) PrimaryTeal else TextTertiary)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Real-Time Circuit Proximity Radar",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                }
                Text(
                    text = "${uiState.stocks.size} Monitored Scrips",
                    color = TextTertiary,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        // List of stocks ordered by Upper Circuit Proximity
        items(uiState.stocks) { stock ->
            StockCircuitProximityCard(
                stock = stock,
                onCalculateClick = {
                    onNavigateToCalculatorWithStock(stock.symbol, stock.ltp * 0.94, stock.upperCircuit)
                }
            )
        }

        // Section Title: Recent Verified Square-off Incidents
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Verified Auto Square-Offs",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                TextButton(onClick = onNavigateToDatabase) {
                    Text("View All", color = PrimaryTeal, fontSize = 12.sp)
                }
            }
        }

        items(uiState.recentEvents) { event ->
            RecentEventMiniCard(
                event = event,
                onClick = { viewModel.selectEvent(event) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Event Detail Bottom Sheet / Dialog
    uiState.selectedEvent?.let { event ->
        EventDetailDialog(
            event = event,
            onDismiss = { viewModel.selectEvent(null) }
        )
    }
}

@Composable
fun DashboardHeader(
    isLiveFeedActive: Boolean,
    onToggleLiveFeed: () -> Unit,
    onTriggerSpike: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
        shape = RoundedCornerShape(14.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "NSE / BSE Circuit Guard",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Intraday Short Selling & Auto Buy-Back Tracker",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }

                // Live Feed Switch
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isLiveFeedActive) Color(0xFF003822) else DarkSurface)
                        .border(1.dp, if (isLiveFeedActive) PrimaryTeal else DarkBorder, RoundedCornerShape(20.dp))
                        .clickable { onToggleLiveFeed() }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (isLiveFeedActive) PrimaryTeal else TextTertiary)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isLiveFeedActive) "LIVE TICKS ON" else "TICKS PAUSED",
                        color = if (isLiveFeedActive) PrimaryTeal else TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Divider(color = DarkBorderSubtle, thickness = 1.dp)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Test instant RMS circuit alert:",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
                OutlinedButton(
                    onClick = onTriggerSpike,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = CircuitRed),
                    border = ButtonDefaults.outlinedButtonBorder.copy(brush = androidx.compose.ui.graphics.SolidColor(CircuitRed.copy(alpha = 0.6f))),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(imageVector = Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Simulate SUZLON Spike", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SpotlightScenarioCard(onOpenInCalculator: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF141E2D)),
        shape = RoundedCornerShape(14.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(ElectricBlue.copy(alpha = 0.5f)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Science,
                        contentDescription = null,
                        tint = ElectricBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Benchmark Trader Scenario",
                        color = ElectricBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                VerificationBadge(status = com.indiantrading.brokersquareofftracker.data.model.VerificationStatus.VERIFIED_CONTRACT_NOTE)
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "SUZLON Intraday Short: ₹106 ➔ Auto Buy-Back at ₹113",
                color = TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Trader sold at ₹106 with Upper Circuit at ₹120. m.Stock RMS automatically bought back at ₹113 (5.83% before Upper Circuit), avoiding severe T+1 auction penalties.",
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkSurface)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Sell Price", color = TextTertiary, fontSize = 10.sp)
                    Text("₹106.00", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("m.Stock Auto Buy", color = CircuitAmber, fontSize = 10.sp)
                    Text("₹113.00", color = CircuitAmber, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Upper Circuit", color = CircuitRed, fontSize = 10.sp)
                    Text("₹120.00", color = CircuitRed, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Gap to UC", color = PrimaryTeal, fontSize = 10.sp)
                    Text("₹7.00 (5.8%)", color = PrimaryTeal, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = onOpenInCalculator,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                Icon(imageVector = Icons.Default.Calculate, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "Open in Square-Off Calculator", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun StockCircuitProximityCard(
    stock: StockEntity,
    onCalculateClick: () -> Unit
) {
    val distancePercent = stock.distanceToUpperCircuitPercent
    val isCritical = distancePercent <= 3.0

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(
                if (isCritical) CircuitRed.copy(alpha = 0.7f) else DarkBorder
            )
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = stock.symbol,
                            color = TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stock.exchange.name,
                            color = TextTertiary,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                        if (stock.isFnO) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "F&O",
                                color = ElectricBlue,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Text(
                        text = stock.companyName,
                        color = TextSecondary,
                        fontSize = 11.sp,
                        maxLines = 1
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "₹%.2f".format(stock.ltp),
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                    val changeColor = if (stock.changePercent >= 0) PrimaryTeal else CircuitRed
                    Text(
                        text = "%+.2f%%".format(stock.changePercent),
                        color = changeColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Proximity Visual Bar
            CircuitProximityProgressBar(
                ltp = stock.ltp,
                upperCircuit = stock.upperCircuit,
                lowerCircuit = stock.lowerCircuit
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Broker trigger status
                val breachedBrokers = when {
                    distancePercent <= 2.0 -> "m.Stock, Zerodha, Dhan, Angel breached!"
                    distancePercent <= 3.0 -> "m.Stock, Upstox, Angel breached!"
                    distancePercent <= 5.8 -> "m.Stock 5.8% buffer breached!"
                    else -> "Safe buffer across all brokers"
                }

                Text(
                    text = breachedBrokers,
                    color = if (isCritical) CircuitRed else TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = if (isCritical) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier.weight(1f)
                )

                OutlinedButton(
                    onClick = onCalculateClick,
                    shape = RoundedCornerShape(6.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryTeal),
                    border = ButtonDefaults.outlinedButtonBorder.copy(brush = androidx.compose.ui.graphics.SolidColor(PrimaryTeal.copy(alpha = 0.5f)))
                ) {
                    Text(text = "Calculate Risk", fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun RecentEventMiniCard(
    event: SquareOffEventEntity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(10.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = event.stockSymbol,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    BrokerBrandChip(
                        shortName = event.brokerName.split(" ").first(),
                        brandColorHex = "#387ED1"
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Sold at ₹%.2f ➔ Squared off at ₹%.2f".format(event.sellingPrice, event.actualSquareOffPrice),
                    color = TextSecondary,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "UC: ₹%.2f • Gap: ₹%.2f (%.2f%%)".format(
                        event.upperCircuitPrice,
                        event.distanceSquareOffToUcInr,
                        event.distanceSquareOffToUcPercent
                    ),
                    color = TextTertiary,
                    fontSize = 11.sp
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                VerificationBadge(status = event.verificationStatus)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = event.formattedDate.split(",").first(),
                    color = TextTertiary,
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Composable
fun EventDetailDialog(
    event: SquareOffEventEntity,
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
                    text = "${event.stockSymbol} Square-Off Event",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                VerificationBadge(status = event.verificationStatus)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Broker: ${event.brokerName}",
                    color = TextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Divider(color = DarkBorderSubtle)

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Selling Price:", color = TextSecondary, fontSize = 12.sp)
                    Text("₹%.2f".format(event.sellingPrice), color = TextPrimary, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Square-Off Price:", color = TextSecondary, fontSize = 12.sp)
                    Text("₹%.2f".format(event.actualSquareOffPrice), color = CircuitAmber, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Upper Circuit:", color = TextSecondary, fontSize = 12.sp)
                    Text("₹%.2f".format(event.upperCircuitPrice), color = CircuitRed, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Difference (Loss):", color = TextSecondary, fontSize = 12.sp)
                    Text(event.netLossPerShareText, color = RedLoss, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Gap to Upper Circuit:", color = TextSecondary, fontSize = 12.sp)
                    Text("₹%.2f (%.2f%%)".format(event.distanceSquareOffToUcInr, event.distanceSquareOffToUcPercent), color = PrimaryTeal, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Trigger Reason:", color = TextSecondary, fontSize = 12.sp)
                    Text(event.triggerReason.title, color = ElectricBlue, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }

                Divider(color = DarkBorderSubtle)
                Text(
                    text = "Data Source & Proof:",
                    color = TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = event.dataSource,
                    color = TextPrimary,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace
                )

                if (event.notes.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Notes: ${event.notes}",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )
                }
            }
        }
    )
}
