package com.indiantrading.brokersquareofftracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.indiantrading.brokersquareofftracker.data.model.VerificationStatus
import com.indiantrading.brokersquareofftracker.ui.theme.*

@Composable
fun VerificationBadge(status: VerificationStatus, modifier: Modifier = Modifier) {
    val (bgColor, textColor, icon) = when (status) {
        VerificationStatus.VERIFIED_CONTRACT_NOTE -> Triple(
            Color(0xFF003822),
            Color(0xFF00E599),
            Icons.Default.Verified
        )
        VerificationStatus.VERIFIED_RMS_CIRCULAR -> Triple(
            Color(0xFF0A2540),
            Color(0xFF40C4FF),
            Icons.Default.Description
        )
        VerificationStatus.EXCHANGE_AUCTION_AVOIDED -> Triple(
            Color(0xFF281845),
            Color(0xFFB388FF),
            Icons.Default.Shield
        )
        VerificationStatus.USER_CROWDSOURCED_VERIFIED -> Triple(
            Color(0xFF003049),
            Color(0xFF80D8FF),
            Icons.Default.Groups
        )
        VerificationStatus.UNVERIFIED_COMMUNITY -> Triple(
            Color(0xFF3E2723),
            Color(0xFFFFB300),
            Icons.Default.Warning
        )
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .border(1.dp, textColor.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = textColor,
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = status.label,
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
fun DynamicEstimateWarningBadge(
    modifier: Modifier = Modifier,
    customText: String = "DYNAMIC RMS ESTIMATE (NOT CONFIRMED RULE)"
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF332000))
            .border(1.dp, CircuitAmber.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = CircuitAmber,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = customText,
            color = CircuitAmber,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
fun CircuitProximityProgressBar(
    ltp: Double,
    upperCircuit: Double,
    lowerCircuit: Double,
    modifier: Modifier = Modifier
) {
    val range = (upperCircuit - lowerCircuit).coerceAtLeast(1.0)
    val progress = ((ltp - lowerCircuit) / range).coerceIn(0.0, 1.0).toFloat()
    val distancePercent = if (upperCircuit > 0) ((upperCircuit - ltp) / upperCircuit * 100.0) else 0.0

    val barColor = when {
        distancePercent <= 2.0 -> CircuitRed
        distancePercent <= 5.0 -> CircuitAmber
        else -> PrimaryTeal
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "LC: ₹%.2f".format(lowerCircuit),
                color = TextTertiary,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = "Gap to UC: ₹%.2f (%.2f%%)".format(upperCircuit - ltp, distancePercent),
                color = barColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = "UC: ₹%.2f".format(upperCircuit),
                color = CircuitRed,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(DarkSurfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(4.dp))
                    .background(barColor)
            )
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    subtitle: String? = null,
    valueColor: Color = TextPrimary,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(DarkBorder))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = valueColor.copy(alpha = 0.8f),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                color = valueColor,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    color = TextTertiary,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun BrokerBrandChip(
    shortName: String,
    brandColorHex: String,
    modifier: Modifier = Modifier
) {
    val brandColor = try {
        Color(android.graphics.Color.parseColor(brandColorHex))
    } catch (e: Exception) {
        PrimaryTeal
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(brandColor.copy(alpha = 0.18f))
            .border(1.dp, brandColor.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(brandColor)
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = shortName,
            color = TextPrimary,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
