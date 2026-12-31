package com.indiantrading.brokersquareofftracker.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.indiantrading.brokersquareofftracker.data.local.dao.*
import com.indiantrading.brokersquareofftracker.data.model.*

@Database(
    entities = [
        BrokerEntity::class,
        StockEntity::class,
        SquareOffEventEntity::class,
        RmsPolicyEntity::class,
        MarketAlertEntity::class,
        CalculationRecordEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun brokerDao(): BrokerDao
    abstract fun stockDao(): StockDao
    abstract fun squareOffEventDao(): SquareOffEventDao
    abstract fun rmsPolicyDao(): RmsPolicyDao
    abstract fun marketAlertDao(): MarketAlertDao
    abstract fun calculationRecordDao(): CalculationRecordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "broker_square_off_tracker.db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
