package com.indiantrading.brokersquareofftracker.ui.screens.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.indiantrading.brokersquareofftracker.data.model.CalculationRecordEntity
import com.indiantrading.brokersquareofftracker.domain.calculation.CalculationResult
import com.indiantrading.brokersquareofftracker.ui.components.*
import com.indiantrading.brokersquareofftracker.ui.theme.*

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel,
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
                text = "Auto Square-Off Risk Calculator",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Text(
                text = "Calculate circuit distance, potential broker liquidation trigger, and worst-case auction penalty exposure.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        // Quick Stock Presets
        item {
            Column {
                Text(
                    text = "Quick Stock Selection:",
                    color = TextTertiary,
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(uiState.stocks) { stock ->
                        val isSelected = uiState.stockSymbol == stock.symbol
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.onStockSelected(stock) },
                            label = { Text(stock.symbol, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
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
        }

        // User Inputs Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                shape = RoundedCornerShape(14.dp),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Trade Parameters",
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    // Stock Symbol & Quantity
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = uiState.stockSymbol,
                            onValueChange = { /* read-only or manual */ },
                            label = { Text("Stock Symbol") },
                            modifier = Modifier.weight(1.2f),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = PrimaryTeal,
                                unfocusedBorderColor = DarkBorder
                            )
                        )

                        OutlinedTextField(
                            value = uiState.quantityInput,
                            onValueChange = { viewModel.updateQuantity(it) },
                            label = { Text("Quantity (Shares)") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = PrimaryTeal,
                                unfocusedBorderColor = DarkBorder
                            )
                        )
                    }

                    // Selling Price & Upper Circuit Price
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = uiState.sellingPriceInput,
                            onValueChange = { viewModel.updateSellingPrice(it) },
                            label = { Text("Selling Price (₹)") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = PrimaryTeal,
                                unfocusedBorderColor = DarkBorder
                            )
                        )

                        OutlinedTextField(
                            value = uiState.upperCircuitInput,
                            onValueChange = { viewModel.updateUpperCircuit(it) },
                            label = { Text("Upper Circuit (₹)") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedBorderColor = PrimaryTeal,
                                unfocusedBorderColor = DarkBorder
                            )
                        )
                    }

                    // Broker Selection Selector
                    Column {
                        Text(
                            text = "Select Broker to Test RMS Policy:",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(uiState.brokers) { broker ->
                                val isSelected = uiState.selectedBrokerCode == broker.code
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { viewModel.updateBroker(broker.code) },
                                    label = {
                                        Text(
                                            text = "${broker.shortName} (${broker.circuitBufferPercentage}%)",
                                            fontSize = 11.sp
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = Color(0xFF0A2540),
                                        selectedLabelColor = ElectricBlue,
                                        containerColor = DarkSurfaceVariant,
                                        labelColor = TextSecondary
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        borderColor = if (isSelected) ElectricBlue else DarkBorder,
                                        enabled = true,
                                        selected = isSelected
                                    )
                                )
                            }
                        }
                    }

                    // Optional User Actual Square-off Price Input
                    OutlinedTextField(
                        value = uiState.userActualSquareOffInput,
                        onValueChange = { viewModel.updateUserActualSquareOff(it) },
                        label = { Text("Actual Square-Off Price (₹) [Optional]") },
                        placeholder = { Text("e.g. 113.00 (to compare with UC)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedBorderColor = CircuitAmber,
                            unfocusedBorderColor = DarkBorder
                        )
                    )

                    if (uiState.errorMessage != null) {
                        Text(
                            text = uiState.errorMessage ?: "",
                            color = CircuitRed,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // STRICT REQUIREMENT: Distinct Warning Banner for Dynamic Calculated Estimates
        item {
            DynamicEstimateWarningBadge(
                customText = "⚠️ DYNAMIC RMS ESTIMATE: NOT A CONFIRMED BROKER RULE"
            )
        }

        // Calculation Results Card
        uiState.calculationResult?.let { result ->
            item {
                CalculationResultsCard(
                    result = result,
                    onSave = { viewModel.saveCurrentCalculation() }
                )
            }

            // Visual Risk Spectrum Flow
            item {
                VisualRiskSpectrumCard(result = result)
            }
        }

        // History of Calculations
        if (uiState.calculationHistory.isNotEmpty()) {
            item {
                Text(
                    text = "Recent Calculations (${uiState.calculationHistory.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
            }

            items(uiState.calculationHistory) { record ->
                HistoryCalculationItem(
                    record = record,
                    onDelete = { viewModel.deleteCalculation(record) }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun CalculationResultsCard(
    result: CalculationResult,
    onSave: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(14.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(PrimaryTeal.copy(alpha = 0.5f)))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Risk Analysis: ${result.stockSymbol}",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )

                BrokerBrandChip(
                    shortName = result.broker.shortName,
                    brandColorHex = result.broker.brandColorHex
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Distance to Upper Circuit
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkSurfaceVariant)
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Distance to Upper Circuit", color = TextSecondary, fontSize = 11.sp)
                    Text(
                        text = "₹%.2f (%.2f%% gap)".format(result.distanceToUcInr, result.distanceToUcPercent),
                        color = PrimaryTeal,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Upper Circuit Level", color = TextSecondary, fontSize = 11.sp)
                    Text(
                        text = "₹%.2f".format(result.upperCircuitPrice),
                        color = CircuitRed,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Breakdown of Risk Scenarios
            Text(
                text = "Possible Risk Scenarios Breakdown:",
                color = TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))

            // Scenario 1: Estimated Broker Auto Buy-back
            RiskScenarioRow(
                tag = "1. Broker Auto Square-Off",
                tagColor = ElectricBlue,
                projectedPrice = "₹%.2f".format(result.estimatedSquareOffPrice),
                bufferInfo = "at %.2f%% buffer".format(result.estimatedBufferPercent),
                lossPerShare = "-₹%.2f".format(result.estimatedLossPerShareInr),
                totalLoss = "-₹%.2f".format(result.estimatedTotalLossInr),
                fee = "+ ₹%.2f auto square-off fee".format(result.estimatedSquareOffFeeInr)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Scenario 2: Circuit Freeze
            RiskScenarioRow(
                tag = "2. Position Locked at UC",
                tagColor = CircuitAmber,
                projectedPrice = "₹%.2f".format(result.upperCircuitPrice),
                bufferInfo = "0% buffer remaining",
                lossPerShare = "-₹%.2f".format(result.lossAtUpperCircuitInr),
                totalLoss = "-₹%.2f".format(result.totalLossAtUpperCircuitInr),
                fee = "Positions freeze on ask side"
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Scenario 3: Worst Case Auction Penalty
            RiskScenarioRow(
                tag = "3. NSE Auction Penalty Risk",
                tagColor = CircuitRed,
                projectedPrice = "₹%.2f (Max)".format(result.maxAuctionEstimatedPrice),
                bufferInfo = "+20% SEBI auction cap",
                lossPerShare = "-₹%.2f".format(result.auctionPenaltyExposurePerShare),
                totalLoss = "-₹%.2f".format(result.totalAuctionRiskExposureInr),
                fee = "Auction default close-out"
            )

            // User Actual Square-off Comparison (if entered)
            if (result.userActualSquareOffPrice != null && result.userActualSquareOffPrice > 0) {
                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = DarkBorderSubtle)
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "User-Entered Actual Execution Comparison:",
                    color = CircuitAmber,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF281800))
                        .border(1.dp, CircuitAmber.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Actual Square-off Price:", color = TextSecondary, fontSize = 11.sp)
                        Text(
                            text = "₹%.2f".format(result.userActualSquareOffPrice),
                            color = CircuitAmber,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = "Diff to UC: ₹%.2f (%.2f%%)".format(
                                result.diffActualToUcInr ?: 0.0,
                                result.diffActualToUcPercent ?: 0.0
                            ),
                            color = PrimaryTeal,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text("Actual Realized Loss:", color = TextSecondary, fontSize = 11.sp)
                        Text(
                            text = "-₹%.2f".format(result.actualTotalLossInr ?: 0.0),
                            color = RedLoss,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = "Per Share: -₹%.2f".format(result.actualLossPerShareInr ?: 0.0),
                            color = RedLoss,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = DarkSurfaceElevated),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Bookmark, contentDescription = null, tint = PrimaryTeal, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Save Calculation to History", color = PrimaryTeal, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun RiskScenarioRow(
    tag: String,
    tagColor: Color,
    projectedPrice: String,
    bufferInfo: String,
    lossPerShare: String,
    totalLoss: String,
    fee: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(DarkSurfaceVariant)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1.2f)) {
            Text(text = tag, color = tagColor, fontWeight = FontWeight.Bold, fontSize = 11.sp)
            Text(text = "$projectedPrice ($bufferInfo)", color = TextPrimary, fontSize = 12.sp, fontFamily = FontFamily.Monospace)
            Text(text = fee, color = TextTertiary, fontSize = 10.sp)
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(text = totalLoss, color = RedLoss, fontWeight = FontWeight.Bold, fontSize = 13.sp, fontFamily = FontFamily.Monospace)
            Text(text = "$lossPerShare / share", color = TextSecondary, fontSize = 10.sp)
        }
    }
}

@Composable
fun VisualRiskSpectrumCard(result: CalculationResult) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "Intraday Short Execution Spectrum",
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Visual progression from initial short sale towards Upper Circuit and exchange auction boundary:",
                color = TextSecondary,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Progression diagram
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(6.dp))
                    .background(DarkSurfaceVariant)
                    .padding(vertical = 10.dp, horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpectrumNode(title = "Short Sell", price = "₹%.2f".format(result.sellingPrice), color = TextPrimary)
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(14.dp))
                SpectrumNode(title = "Auto S/O", price = "₹%.2f".format(result.estimatedSquareOffPrice), color = CircuitAmber)
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(14.dp))
                SpectrumNode(title = "Upper Circuit", price = "₹%.2f".format(result.upperCircuitPrice), color = CircuitRed)
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(14.dp))
                SpectrumNode(title = "Auction Max", price = "₹%.2f".format(result.maxAuctionEstimatedPrice), color = Color(0xFFFF5252))
            }
        }
    }
}

@Composable
fun SpectrumNode(title: String, price: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = title, color = TextTertiary, fontSize = 10.sp)
        Text(text = price, color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
    }
}

@Composable
fun HistoryCalculationItem(
    record: CalculationRecordEntity,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                    Text(record.stockSymbol, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(record.brokerName.split(" ").first(), color = ElectricBlue, fontSize = 11.sp)
                }
                Text(
                    text = "Sell ₹%.2f ➔ S/O ₹%.2f (UC ₹%.2f)".format(
                        record.sellingPrice,
                        record.estimatedRmsSquareOffPrice,
                        record.upperCircuitPrice
                    ),
                    color = TextSecondary,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Gap: ₹%.2f (%.2f%%) • Est Loss: ₹%.2f".format(
                        record.distanceToUpperCircuitInr,
                        record.distanceToUpperCircuitPercent,
                        record.totalEstimatedLossInr
                    ),
                    color = PrimaryTeal,
                    fontSize = 10.sp
                )
            }

            IconButton(onClick = onDelete) {
                Icon(Icons.Default.DeleteOutline, contentDescription = null, tint = TextTertiary, modifier = Modifier.size(18.dp))
            }
        }
    }
}
