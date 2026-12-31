package com.indiantrading.brokersquareofftracker

import android.app.Application
import com.indiantrading.brokersquareofftracker.data.local.AppDatabase
import com.indiantrading.brokersquareofftracker.data.repository.*
import com.indiantrading.brokersquareofftracker.data.seed.SeedDataProvider
import com.indiantrading.brokersquareofftracker.domain.feed.MarketFeedSimulator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class BrokerSquareOffApp : Application() {

    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    val database by lazy { AppDatabase.getInstance(this) }

    val brokerRepository by lazy { BrokerRepository(database.brokerDao()) }
    val stockRepository by lazy { StockRepository(database.stockDao()) }
    val squareOffRepository by lazy { SquareOffRepository(database.squareOffEventDao()) }
    val rmsPolicyRepository by lazy { RmsPolicyRepository(database.rmsPolicyDao()) }
    val alertRepository by lazy { AlertRepository(database.marketAlertDao()) }
    val calculatorRepository by lazy { CalculatorRepository(database.calculationRecordDao()) }

    val marketFeedSimulator by lazy {
        MarketFeedSimulator(database.stockDao(), database.marketAlertDao(), applicationScope)
    }

    override fun onCreate() {
        super.onCreate()
        seedDatabaseIfEmpty()
    }

    private fun seedDatabaseIfEmpty() {
        applicationScope.launch(Dispatchers.IO) {
            val brokerDao = database.brokerDao()
            val existingBroker = brokerDao.getBrokerByCode("MSTOCK")
            if (existingBroker == null) {
                // Preload verified Indian brokers
                brokerDao.insertAll(SeedDataProvider.getBrokers())
                // Preload monitored stocks
                database.stockDao().insertAll(SeedDataProvider.getStocks())
                // Preload verified historical square-off incidents (including SUZLON m.Stock 106->113 scenario)
                database.squareOffEventDao().insertAll(SeedDataProvider.getSquareOffEvents())
                // Preload official RMS policies
                database.rmsPolicyDao().insertAll(SeedDataProvider.getRmsPolicies())
                // Preload initial market alerts
                database.marketAlertDao().insertAll(SeedDataProvider.getMarketAlerts())
            }
        }
    }
}
