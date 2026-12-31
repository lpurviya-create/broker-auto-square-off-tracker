package com.indiantrading.brokersquareofftracker.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.indiantrading.brokersquareofftracker.data.local.dao.BrokerDao;
import com.indiantrading.brokersquareofftracker.data.local.dao.BrokerDao_Impl;
import com.indiantrading.brokersquareofftracker.data.local.dao.CalculationRecordDao;
import com.indiantrading.brokersquareofftracker.data.local.dao.CalculationRecordDao_Impl;
import com.indiantrading.brokersquareofftracker.data.local.dao.MarketAlertDao;
import com.indiantrading.brokersquareofftracker.data.local.dao.MarketAlertDao_Impl;
import com.indiantrading.brokersquareofftracker.data.local.dao.RmsPolicyDao;
import com.indiantrading.brokersquareofftracker.data.local.dao.RmsPolicyDao_Impl;
import com.indiantrading.brokersquareofftracker.data.local.dao.SquareOffEventDao;
import com.indiantrading.brokersquareofftracker.data.local.dao.SquareOffEventDao_Impl;
import com.indiantrading.brokersquareofftracker.data.local.dao.StockDao;
import com.indiantrading.brokersquareofftracker.data.local.dao.StockDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile BrokerDao _brokerDao;

  private volatile StockDao _stockDao;

  private volatile SquareOffEventDao _squareOffEventDao;

  private volatile RmsPolicyDao _rmsPolicyDao;

  private volatile MarketAlertDao _marketAlertDao;

  private volatile CalculationRecordDao _calculationRecordDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `brokers` (`code` TEXT NOT NULL, `displayName` TEXT NOT NULL, `shortName` TEXT NOT NULL, `brandColorHex` TEXT NOT NULL, `equityCutoffTime` TEXT NOT NULL, `fnoCutoffTime` TEXT NOT NULL, `autoSquareOffFeeInr` REAL NOT NULL, `autoSquareOffGstPercent` REAL NOT NULL, `circuitBufferPercentage` REAL NOT NULL, `bufferDescription` TEXT NOT NULL, `mtmLossWarningPercent` REAL NOT NULL, `mtmLossLiquidationPercent` REAL NOT NULL, `shortSellingRestrictedBands` TEXT NOT NULL, `auctionPenaltyPolicy` TEXT NOT NULL, `rmsAutoCallRule` TEXT NOT NULL, `officialPolicyUrl` TEXT NOT NULL, `verifiedIncidentsCount` INTEGER NOT NULL, `isVerifiedBroker` INTEGER NOT NULL, PRIMARY KEY(`code`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `stocks` (`symbol` TEXT NOT NULL, `companyName` TEXT NOT NULL, `exchange` TEXT NOT NULL, `ltp` REAL NOT NULL, `previousClose` REAL NOT NULL, `upperCircuit` REAL NOT NULL, `lowerCircuit` REAL NOT NULL, `circuitBandPercent` REAL NOT NULL, `isFnO` INTEGER NOT NULL, `surveillance` TEXT NOT NULL, `isIntradayShortAllowed` INTEGER NOT NULL, `dayHigh` REAL NOT NULL, `dayLow` REAL NOT NULL, `volume` INTEGER NOT NULL, `lastUpdatedTimestamp` INTEGER NOT NULL, PRIMARY KEY(`symbol`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `square_off_events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `stockSymbol` TEXT NOT NULL, `stockName` TEXT NOT NULL, `brokerCode` TEXT NOT NULL, `brokerName` TEXT NOT NULL, `exchange` TEXT NOT NULL, `sellingPrice` REAL NOT NULL, `upperCircuitPrice` REAL NOT NULL, `actualSquareOffPrice` REAL NOT NULL, `diffSellToSquareOffInr` REAL NOT NULL, `diffSellToSquareOffPercent` REAL NOT NULL, `distanceSquareOffToUcInr` REAL NOT NULL, `distanceSquareOffToUcPercent` REAL NOT NULL, `eventTimestamp` INTEGER NOT NULL, `formattedDate` TEXT NOT NULL, `triggerReason` TEXT NOT NULL, `verificationStatus` TEXT NOT NULL, `dataSource` TEXT NOT NULL, `notes` TEXT NOT NULL, `squareOffSequenceOrder` INTEGER NOT NULL, `auctionPenaltyAvoidedInr` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `rms_policies` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `brokerCode` TEXT NOT NULL, `brokerName` TEXT NOT NULL, `category` TEXT NOT NULL, `title` TEXT NOT NULL, `summary` TEXT NOT NULL, `detailedRule` TEXT NOT NULL, `numericBufferPercent` REAL, `cutoffTimeString` TEXT, `isAutomatedAlgo` INTEGER NOT NULL, `auctionPenaltyWarning` TEXT NOT NULL, `lastAuditedDate` TEXT NOT NULL, `officialReferenceUrl` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `market_alerts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `alertType` TEXT NOT NULL, `severity` TEXT NOT NULL, `title` TEXT NOT NULL, `message` TEXT NOT NULL, `stockSymbol` TEXT, `stockName` TEXT, `brokerCode` TEXT, `brokerName` TEXT, `upperCircuitPrice` REAL, `ltpAtAlert` REAL, `distanceToUcPercent` REAL, `timestamp` INTEGER NOT NULL, `formattedTime` TEXT NOT NULL, `isRead` INTEGER NOT NULL, `isUserCreated` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `calculation_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `stockSymbol` TEXT NOT NULL, `stockName` TEXT NOT NULL, `sellingPrice` REAL NOT NULL, `upperCircuitPrice` REAL NOT NULL, `brokerCode` TEXT NOT NULL, `brokerName` TEXT NOT NULL, `quantity` INTEGER NOT NULL, `initialMarginPaid` REAL NOT NULL, `distanceToUpperCircuitInr` REAL NOT NULL, `distanceToUpperCircuitPercent` REAL NOT NULL, `estimatedRmsSquareOffPrice` REAL NOT NULL, `estimatedRmsBufferPercent` REAL NOT NULL, `estimatedLossAtRmsInr` REAL NOT NULL, `totalEstimatedLossInr` REAL NOT NULL, `lossIfLockedInUcInr` REAL NOT NULL, `maxAuctionRiskExposureInr` REAL NOT NULL, `userActualSquareOffPrice` REAL, `diffActualToUcInr` REAL, `diffActualToUcPercent` REAL, `userActualLossInr` REAL, `isEstimatedRule` INTEGER NOT NULL, `estimateDisclaimer` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `formattedDate` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8fd5c4f6656700901e9f7d319451173c')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `brokers`");
        db.execSQL("DROP TABLE IF EXISTS `stocks`");
        db.execSQL("DROP TABLE IF EXISTS `square_off_events`");
        db.execSQL("DROP TABLE IF EXISTS `rms_policies`");
        db.execSQL("DROP TABLE IF EXISTS `market_alerts`");
        db.execSQL("DROP TABLE IF EXISTS `calculation_records`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsBrokers = new HashMap<String, TableInfo.Column>(18);
        _columnsBrokers.put("code", new TableInfo.Column("code", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("displayName", new TableInfo.Column("displayName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("shortName", new TableInfo.Column("shortName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("brandColorHex", new TableInfo.Column("brandColorHex", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("equityCutoffTime", new TableInfo.Column("equityCutoffTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("fnoCutoffTime", new TableInfo.Column("fnoCutoffTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("autoSquareOffFeeInr", new TableInfo.Column("autoSquareOffFeeInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("autoSquareOffGstPercent", new TableInfo.Column("autoSquareOffGstPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("circuitBufferPercentage", new TableInfo.Column("circuitBufferPercentage", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("bufferDescription", new TableInfo.Column("bufferDescription", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("mtmLossWarningPercent", new TableInfo.Column("mtmLossWarningPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("mtmLossLiquidationPercent", new TableInfo.Column("mtmLossLiquidationPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("shortSellingRestrictedBands", new TableInfo.Column("shortSellingRestrictedBands", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("auctionPenaltyPolicy", new TableInfo.Column("auctionPenaltyPolicy", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("rmsAutoCallRule", new TableInfo.Column("rmsAutoCallRule", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("officialPolicyUrl", new TableInfo.Column("officialPolicyUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("verifiedIncidentsCount", new TableInfo.Column("verifiedIncidentsCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBrokers.put("isVerifiedBroker", new TableInfo.Column("isVerifiedBroker", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBrokers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBrokers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBrokers = new TableInfo("brokers", _columnsBrokers, _foreignKeysBrokers, _indicesBrokers);
        final TableInfo _existingBrokers = TableInfo.read(db, "brokers");
        if (!_infoBrokers.equals(_existingBrokers)) {
          return new RoomOpenHelper.ValidationResult(false, "brokers(com.indiantrading.brokersquareofftracker.data.model.BrokerEntity).\n"
                  + " Expected:\n" + _infoBrokers + "\n"
                  + " Found:\n" + _existingBrokers);
        }
        final HashMap<String, TableInfo.Column> _columnsStocks = new HashMap<String, TableInfo.Column>(15);
        _columnsStocks.put("symbol", new TableInfo.Column("symbol", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("companyName", new TableInfo.Column("companyName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("exchange", new TableInfo.Column("exchange", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("ltp", new TableInfo.Column("ltp", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("previousClose", new TableInfo.Column("previousClose", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("upperCircuit", new TableInfo.Column("upperCircuit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("lowerCircuit", new TableInfo.Column("lowerCircuit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("circuitBandPercent", new TableInfo.Column("circuitBandPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("isFnO", new TableInfo.Column("isFnO", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("surveillance", new TableInfo.Column("surveillance", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("isIntradayShortAllowed", new TableInfo.Column("isIntradayShortAllowed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("dayHigh", new TableInfo.Column("dayHigh", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("dayLow", new TableInfo.Column("dayLow", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("volume", new TableInfo.Column("volume", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsStocks.put("lastUpdatedTimestamp", new TableInfo.Column("lastUpdatedTimestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysStocks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesStocks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoStocks = new TableInfo("stocks", _columnsStocks, _foreignKeysStocks, _indicesStocks);
        final TableInfo _existingStocks = TableInfo.read(db, "stocks");
        if (!_infoStocks.equals(_existingStocks)) {
          return new RoomOpenHelper.ValidationResult(false, "stocks(com.indiantrading.brokersquareofftracker.data.model.StockEntity).\n"
                  + " Expected:\n" + _infoStocks + "\n"
                  + " Found:\n" + _existingStocks);
        }
        final HashMap<String, TableInfo.Column> _columnsSquareOffEvents = new HashMap<String, TableInfo.Column>(21);
        _columnsSquareOffEvents.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("stockSymbol", new TableInfo.Column("stockSymbol", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("stockName", new TableInfo.Column("stockName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("brokerCode", new TableInfo.Column("brokerCode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("brokerName", new TableInfo.Column("brokerName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("exchange", new TableInfo.Column("exchange", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("sellingPrice", new TableInfo.Column("sellingPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("upperCircuitPrice", new TableInfo.Column("upperCircuitPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("actualSquareOffPrice", new TableInfo.Column("actualSquareOffPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("diffSellToSquareOffInr", new TableInfo.Column("diffSellToSquareOffInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("diffSellToSquareOffPercent", new TableInfo.Column("diffSellToSquareOffPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("distanceSquareOffToUcInr", new TableInfo.Column("distanceSquareOffToUcInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("distanceSquareOffToUcPercent", new TableInfo.Column("distanceSquareOffToUcPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("eventTimestamp", new TableInfo.Column("eventTimestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("formattedDate", new TableInfo.Column("formattedDate", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("triggerReason", new TableInfo.Column("triggerReason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("verificationStatus", new TableInfo.Column("verificationStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("dataSource", new TableInfo.Column("dataSource", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("squareOffSequenceOrder", new TableInfo.Column("squareOffSequenceOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSquareOffEvents.put("auctionPenaltyAvoidedInr", new TableInfo.Column("auctionPenaltyAvoidedInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSquareOffEvents = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSquareOffEvents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSquareOffEvents = new TableInfo("square_off_events", _columnsSquareOffEvents, _foreignKeysSquareOffEvents, _indicesSquareOffEvents);
        final TableInfo _existingSquareOffEvents = TableInfo.read(db, "square_off_events");
        if (!_infoSquareOffEvents.equals(_existingSquareOffEvents)) {
          return new RoomOpenHelper.ValidationResult(false, "square_off_events(com.indiantrading.brokersquareofftracker.data.model.SquareOffEventEntity).\n"
                  + " Expected:\n" + _infoSquareOffEvents + "\n"
                  + " Found:\n" + _existingSquareOffEvents);
        }
        final HashMap<String, TableInfo.Column> _columnsRmsPolicies = new HashMap<String, TableInfo.Column>(13);
        _columnsRmsPolicies.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("brokerCode", new TableInfo.Column("brokerCode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("brokerName", new TableInfo.Column("brokerName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("summary", new TableInfo.Column("summary", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("detailedRule", new TableInfo.Column("detailedRule", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("numericBufferPercent", new TableInfo.Column("numericBufferPercent", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("cutoffTimeString", new TableInfo.Column("cutoffTimeString", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("isAutomatedAlgo", new TableInfo.Column("isAutomatedAlgo", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("auctionPenaltyWarning", new TableInfo.Column("auctionPenaltyWarning", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("lastAuditedDate", new TableInfo.Column("lastAuditedDate", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRmsPolicies.put("officialReferenceUrl", new TableInfo.Column("officialReferenceUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRmsPolicies = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRmsPolicies = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRmsPolicies = new TableInfo("rms_policies", _columnsRmsPolicies, _foreignKeysRmsPolicies, _indicesRmsPolicies);
        final TableInfo _existingRmsPolicies = TableInfo.read(db, "rms_policies");
        if (!_infoRmsPolicies.equals(_existingRmsPolicies)) {
          return new RoomOpenHelper.ValidationResult(false, "rms_policies(com.indiantrading.brokersquareofftracker.data.model.RmsPolicyEntity).\n"
                  + " Expected:\n" + _infoRmsPolicies + "\n"
                  + " Found:\n" + _existingRmsPolicies);
        }
        final HashMap<String, TableInfo.Column> _columnsMarketAlerts = new HashMap<String, TableInfo.Column>(16);
        _columnsMarketAlerts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("alertType", new TableInfo.Column("alertType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("severity", new TableInfo.Column("severity", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("stockSymbol", new TableInfo.Column("stockSymbol", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("stockName", new TableInfo.Column("stockName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("brokerCode", new TableInfo.Column("brokerCode", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("brokerName", new TableInfo.Column("brokerName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("upperCircuitPrice", new TableInfo.Column("upperCircuitPrice", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("ltpAtAlert", new TableInfo.Column("ltpAtAlert", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("distanceToUcPercent", new TableInfo.Column("distanceToUcPercent", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("formattedTime", new TableInfo.Column("formattedTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("isRead", new TableInfo.Column("isRead", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketAlerts.put("isUserCreated", new TableInfo.Column("isUserCreated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMarketAlerts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMarketAlerts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMarketAlerts = new TableInfo("market_alerts", _columnsMarketAlerts, _foreignKeysMarketAlerts, _indicesMarketAlerts);
        final TableInfo _existingMarketAlerts = TableInfo.read(db, "market_alerts");
        if (!_infoMarketAlerts.equals(_existingMarketAlerts)) {
          return new RoomOpenHelper.ValidationResult(false, "market_alerts(com.indiantrading.brokersquareofftracker.data.model.MarketAlertEntity).\n"
                  + " Expected:\n" + _infoMarketAlerts + "\n"
                  + " Found:\n" + _existingMarketAlerts);
        }
        final HashMap<String, TableInfo.Column> _columnsCalculationRecords = new HashMap<String, TableInfo.Column>(25);
        _columnsCalculationRecords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("stockSymbol", new TableInfo.Column("stockSymbol", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("stockName", new TableInfo.Column("stockName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("sellingPrice", new TableInfo.Column("sellingPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("upperCircuitPrice", new TableInfo.Column("upperCircuitPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("brokerCode", new TableInfo.Column("brokerCode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("brokerName", new TableInfo.Column("brokerName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("quantity", new TableInfo.Column("quantity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("initialMarginPaid", new TableInfo.Column("initialMarginPaid", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("distanceToUpperCircuitInr", new TableInfo.Column("distanceToUpperCircuitInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("distanceToUpperCircuitPercent", new TableInfo.Column("distanceToUpperCircuitPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("estimatedRmsSquareOffPrice", new TableInfo.Column("estimatedRmsSquareOffPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("estimatedRmsBufferPercent", new TableInfo.Column("estimatedRmsBufferPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("estimatedLossAtRmsInr", new TableInfo.Column("estimatedLossAtRmsInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("totalEstimatedLossInr", new TableInfo.Column("totalEstimatedLossInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("lossIfLockedInUcInr", new TableInfo.Column("lossIfLockedInUcInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("maxAuctionRiskExposureInr", new TableInfo.Column("maxAuctionRiskExposureInr", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("userActualSquareOffPrice", new TableInfo.Column("userActualSquareOffPrice", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("diffActualToUcInr", new TableInfo.Column("diffActualToUcInr", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("diffActualToUcPercent", new TableInfo.Column("diffActualToUcPercent", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("userActualLossInr", new TableInfo.Column("userActualLossInr", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("isEstimatedRule", new TableInfo.Column("isEstimatedRule", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("estimateDisclaimer", new TableInfo.Column("estimateDisclaimer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationRecords.put("formattedDate", new TableInfo.Column("formattedDate", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCalculationRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCalculationRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCalculationRecords = new TableInfo("calculation_records", _columnsCalculationRecords, _foreignKeysCalculationRecords, _indicesCalculationRecords);
        final TableInfo _existingCalculationRecords = TableInfo.read(db, "calculation_records");
        if (!_infoCalculationRecords.equals(_existingCalculationRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "calculation_records(com.indiantrading.brokersquareofftracker.data.model.CalculationRecordEntity).\n"
                  + " Expected:\n" + _infoCalculationRecords + "\n"
                  + " Found:\n" + _existingCalculationRecords);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "8fd5c4f6656700901e9f7d319451173c", "d31c0a035e10fe2d925e6420e408299e");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "brokers","stocks","square_off_events","rms_policies","market_alerts","calculation_records");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `brokers`");
      _db.execSQL("DELETE FROM `stocks`");
      _db.execSQL("DELETE FROM `square_off_events`");
      _db.execSQL("DELETE FROM `rms_policies`");
      _db.execSQL("DELETE FROM `market_alerts`");
      _db.execSQL("DELETE FROM `calculation_records`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(BrokerDao.class, BrokerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(StockDao.class, StockDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SquareOffEventDao.class, SquareOffEventDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(RmsPolicyDao.class, RmsPolicyDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MarketAlertDao.class, MarketAlertDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CalculationRecordDao.class, CalculationRecordDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public BrokerDao brokerDao() {
    if (_brokerDao != null) {
      return _brokerDao;
    } else {
      synchronized(this) {
        if(_brokerDao == null) {
          _brokerDao = new BrokerDao_Impl(this);
        }
        return _brokerDao;
      }
    }
  }

  @Override
  public StockDao stockDao() {
    if (_stockDao != null) {
      return _stockDao;
    } else {
      synchronized(this) {
        if(_stockDao == null) {
          _stockDao = new StockDao_Impl(this);
        }
        return _stockDao;
      }
    }
  }

  @Override
  public SquareOffEventDao squareOffEventDao() {
    if (_squareOffEventDao != null) {
      return _squareOffEventDao;
    } else {
      synchronized(this) {
        if(_squareOffEventDao == null) {
          _squareOffEventDao = new SquareOffEventDao_Impl(this);
        }
        return _squareOffEventDao;
      }
    }
  }

  @Override
  public RmsPolicyDao rmsPolicyDao() {
    if (_rmsPolicyDao != null) {
      return _rmsPolicyDao;
    } else {
      synchronized(this) {
        if(_rmsPolicyDao == null) {
          _rmsPolicyDao = new RmsPolicyDao_Impl(this);
        }
        return _rmsPolicyDao;
      }
    }
  }

  @Override
  public MarketAlertDao marketAlertDao() {
    if (_marketAlertDao != null) {
      return _marketAlertDao;
    } else {
      synchronized(this) {
        if(_marketAlertDao == null) {
          _marketAlertDao = new MarketAlertDao_Impl(this);
        }
        return _marketAlertDao;
      }
    }
  }

  @Override
  public CalculationRecordDao calculationRecordDao() {
    if (_calculationRecordDao != null) {
      return _calculationRecordDao;
    } else {
      synchronized(this) {
        if(_calculationRecordDao == null) {
          _calculationRecordDao = new CalculationRecordDao_Impl(this);
        }
        return _calculationRecordDao;
      }
    }
  }
}
