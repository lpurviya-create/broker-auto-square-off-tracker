package com.indiantrading.brokersquareofftracker.data.local

import androidx.room.TypeConverter
import com.indiantrading.brokersquareofftracker.data.model.*

class Converters {
    @TypeConverter
    fun fromExchange(value: Exchange?): String? = value?.name

    @TypeConverter
    fun toExchange(value: String?): Exchange? = value?.let { enumValueOf<Exchange>(it) }

    @TypeConverter
    fun fromVerificationStatus(value: VerificationStatus?): String? = value?.name

    @TypeConverter
    fun toVerificationStatus(value: String?): VerificationStatus? = value?.let { enumValueOf<VerificationStatus>(it) }

    @TypeConverter
    fun fromTriggerReason(value: TriggerReason?): String? = value?.name

    @TypeConverter
    fun toTriggerReason(value: String?): TriggerReason? = value?.let { enumValueOf<TriggerReason>(it) }

    @TypeConverter
    fun fromSurveillanceCategory(value: SurveillanceCategory?): String? = value?.name

    @TypeConverter
    fun toSurveillanceCategory(value: String?): SurveillanceCategory? = value?.let { enumValueOf<SurveillanceCategory>(it) }

    @TypeConverter
    fun fromPolicyCategory(value: PolicyCategory?): String? = value?.name

    @TypeConverter
    fun toPolicyCategory(value: String?): PolicyCategory? = value?.let { enumValueOf<PolicyCategory>(it) }

    @TypeConverter
    fun fromAlertSeverity(value: AlertSeverity?): String? = value?.name

    @TypeConverter
    fun toAlertSeverity(value: String?): AlertSeverity? = value?.let { enumValueOf<AlertSeverity>(it) }

    @TypeConverter
    fun fromAlertType(value: AlertType?): String? = value?.name

    @TypeConverter
    fun toAlertType(value: String?): AlertType? = value?.let { enumValueOf<AlertType>(it) }
}
