package com.indiantrading.brokersquareofftracker.data.model

enum class Exchange(val displayName: String) {
    NSE("NSE"),
    BSE("BSE")
}

enum class VerificationStatus(
    val label: String,
    val badgeColorHex: String,
    val isOfficiallyVerified: Boolean,
    val description: String
) {
    VERIFIED_CONTRACT_NOTE(
        label = "Verified Contract Note",
        badgeColorHex = "#00E599",
        isOfficiallyVerified = true,
        description = "Validated against authentic broker contract note & trade ledger timestamp"
    ),
    VERIFIED_RMS_CIRCULAR(
        label = "RMS Circular Rule",
        badgeColorHex = "#2979FF",
        isOfficiallyVerified = true,
        description = "Formally published in broker Risk Management Policy documentation"
    ),
    EXCHANGE_AUCTION_AVOIDED(
        label = "Auction Avoidance Record",
        badgeColorHex = "#7C4DFF",
        isOfficiallyVerified = true,
        description = "Square-off triggered and logged to prevent T+1 NSE/BSE auction default"
    ),
    USER_CROWDSOURCED_VERIFIED(
        label = "Crowdsourced (2+ Proofs)",
        badgeColorHex = "#00B0FF",
        isOfficiallyVerified = true,
        description = "Cross-verified by multiple independent intraday traders with screenshots"
    ),
    UNVERIFIED_COMMUNITY(
        label = "Community Report (Unverified)",
        badgeColorHex = "#FFB300",
        isOfficiallyVerified = false,
        description = "Reported by community user, pending contract note audit"
    )
}

enum class TriggerReason(val title: String, val detailedExplanation: String) {
    CIRCUIT_BUFFER_RMS_PREVENTION(
        title = "Broker RMS Circuit Buffer (Auction Avoidance)",
        detailedExplanation = "Broker RMS bought back the short position prior to Upper Circuit freeze to prevent mandatory T+1 auction penalty (up to 20%+)."
    ),
    MTM_LOSS_BREACH_80PCT(
        title = "MTM Margin Loss Breach (80%)",
        detailedExplanation = "Trader available intraday margin fell below 20% (loss > 80%), triggering automatic liquidation per SEBI margin norms."
    ),
    CUTOFF_TIME_SQUAREOFF(
        title = "EOD Auto Square-Off (3:15–3:25 PM)",
        detailedExplanation = "Mandatory end-of-day square-off window reached for equity MIS / intraday positions."
    ),
    EXCHANGE_BAND_REVISION(
        title = "Exchange Dynamic Band Revision",
        detailedExplanation = "Stock breached initial price band; exchange revised dynamic circuit, triggering automated risk reassessment."
    ),
    ILLIQUID_FREEZE_RISK(
        title = "Illiquid Book & Freeze Risk",
        detailedExplanation = "Ask side depth vanished rapidly, causing broker risk algorithms to fire preemptive buy-back."
    )
}

enum class SurveillanceCategory(val code: String, val description: String, val allowsIntradayShort: Boolean) {
    REGULAR("Regular", "Standard surveillance; MIS short allowed on liquid stocks", true),
    ASM_STAGE_1("ASM Stage 1", "Additional Surveillance Measure Stage 1; 100% margin required, no intraday leverage", false),
    ASM_STAGE_2("ASM Stage 2", "Additional Surveillance Measure Stage 2; 100% margin, circuit filter capped", false),
    GSM_STAGE_2("GSM Stage 2", "Graded Surveillance Measure Stage 2; 50% ASD required, MIS blocked", false),
    T2T("Trade-to-Trade", "Settlement on gross basis only; Intraday (MIS/CO) strictly banned", false),
    ESM("ESM", "Enhanced Surveillance Measure for micro-caps; 100% margin, dynamic circuit", false)
}

enum class PolicyCategory(val title: String) {
    CIRCUIT_LIMIT_BUFFER("Circuit Limit Buffer"),
    CUTOFF_TIMING("Intraday Cut-off Timing"),
    MARGIN_PEAK_LEVERAGE("Peak Margin & Leverage"),
    MTM_LIQUIDATION("MTM Loss Liquidation"),
    AUCTION_AVOIDANCE("Auction Risk Prevention"),
    SURVEILLANCE_BANS("ASM/GSM Short Restrictions")
}

enum class AlertSeverity {
    CRITICAL,
    WARNING,
    INFO
}

enum class AlertType(val title: String) {
    CIRCUIT_APPROACHING("Stock Approaching Upper Circuit"),
    BROKER_RESTRICTION_CHANGE("Broker RMS Restriction Update"),
    RMS_POLICY_UPDATE("Broker Policy Change Announced"),
    CIRCUIT_HIT_FREEZE("Stock Locked in Upper Circuit")
}
