package com.indiantrading.brokersquareofftracker.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.indiantrading.brokersquareofftracker.data.model.CalculationRecordEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CalculationRecordDao_Impl implements CalculationRecordDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CalculationRecordEntity> __insertionAdapterOfCalculationRecordEntity;

  private final EntityDeletionOrUpdateAdapter<CalculationRecordEntity> __deletionAdapterOfCalculationRecordEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public CalculationRecordDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCalculationRecordEntity = new EntityInsertionAdapter<CalculationRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `calculation_records` (`id`,`stockSymbol`,`stockName`,`sellingPrice`,`upperCircuitPrice`,`brokerCode`,`brokerName`,`quantity`,`initialMarginPaid`,`distanceToUpperCircuitInr`,`distanceToUpperCircuitPercent`,`estimatedRmsSquareOffPrice`,`estimatedRmsBufferPercent`,`estimatedLossAtRmsInr`,`totalEstimatedLossInr`,`lossIfLockedInUcInr`,`maxAuctionRiskExposureInr`,`userActualSquareOffPrice`,`diffActualToUcInr`,`diffActualToUcPercent`,`userActualLossInr`,`isEstimatedRule`,`estimateDisclaimer`,`timestamp`,`formattedDate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CalculationRecordEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getStockSymbol());
        statement.bindString(3, entity.getStockName());
        statement.bindDouble(4, entity.getSellingPrice());
        statement.bindDouble(5, entity.getUpperCircuitPrice());
        statement.bindString(6, entity.getBrokerCode());
        statement.bindString(7, entity.getBrokerName());
        statement.bindLong(8, entity.getQuantity());
        statement.bindDouble(9, entity.getInitialMarginPaid());
        statement.bindDouble(10, entity.getDistanceToUpperCircuitInr());
        statement.bindDouble(11, entity.getDistanceToUpperCircuitPercent());
        statement.bindDouble(12, entity.getEstimatedRmsSquareOffPrice());
        statement.bindDouble(13, entity.getEstimatedRmsBufferPercent());
        statement.bindDouble(14, entity.getEstimatedLossAtRmsInr());
        statement.bindDouble(15, entity.getTotalEstimatedLossInr());
        statement.bindDouble(16, entity.getLossIfLockedInUcInr());
        statement.bindDouble(17, entity.getMaxAuctionRiskExposureInr());
        if (entity.getUserActualSquareOffPrice() == null) {
          statement.bindNull(18);
        } else {
          statement.bindDouble(18, entity.getUserActualSquareOffPrice());
        }
        if (entity.getDiffActualToUcInr() == null) {
          statement.bindNull(19);
        } else {
          statement.bindDouble(19, entity.getDiffActualToUcInr());
        }
        if (entity.getDiffActualToUcPercent() == null) {
          statement.bindNull(20);
        } else {
          statement.bindDouble(20, entity.getDiffActualToUcPercent());
        }
        if (entity.getUserActualLossInr() == null) {
          statement.bindNull(21);
        } else {
          statement.bindDouble(21, entity.getUserActualLossInr());
        }
        final int _tmp = entity.isEstimatedRule() ? 1 : 0;
        statement.bindLong(22, _tmp);
        statement.bindString(23, entity.getEstimateDisclaimer());
        statement.bindLong(24, entity.getTimestamp());
        statement.bindString(25, entity.getFormattedDate());
      }
    };
    this.__deletionAdapterOfCalculationRecordEntity = new EntityDeletionOrUpdateAdapter<CalculationRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `calculation_records` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CalculationRecordEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM calculation_records";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final CalculationRecordEntity record,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCalculationRecordEntity.insertAndReturnId(record);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final CalculationRecordEntity record,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCalculationRecordEntity.handle(record);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CalculationRecordEntity>> getAllCalculations() {
    final String _sql = "SELECT * FROM calculation_records ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"calculation_records"}, new Callable<List<CalculationRecordEntity>>() {
      @Override
      @NonNull
      public List<CalculationRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfInitialMarginPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "initialMarginPaid");
          final int _cursorIndexOfDistanceToUpperCircuitInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceToUpperCircuitInr");
          final int _cursorIndexOfDistanceToUpperCircuitPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceToUpperCircuitPercent");
          final int _cursorIndexOfEstimatedRmsSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedRmsSquareOffPrice");
          final int _cursorIndexOfEstimatedRmsBufferPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedRmsBufferPercent");
          final int _cursorIndexOfEstimatedLossAtRmsInr = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedLossAtRmsInr");
          final int _cursorIndexOfTotalEstimatedLossInr = CursorUtil.getColumnIndexOrThrow(_cursor, "totalEstimatedLossInr");
          final int _cursorIndexOfLossIfLockedInUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "lossIfLockedInUcInr");
          final int _cursorIndexOfMaxAuctionRiskExposureInr = CursorUtil.getColumnIndexOrThrow(_cursor, "maxAuctionRiskExposureInr");
          final int _cursorIndexOfUserActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "userActualSquareOffPrice");
          final int _cursorIndexOfDiffActualToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffActualToUcInr");
          final int _cursorIndexOfDiffActualToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffActualToUcPercent");
          final int _cursorIndexOfUserActualLossInr = CursorUtil.getColumnIndexOrThrow(_cursor, "userActualLossInr");
          final int _cursorIndexOfIsEstimatedRule = CursorUtil.getColumnIndexOrThrow(_cursor, "isEstimatedRule");
          final int _cursorIndexOfEstimateDisclaimer = CursorUtil.getColumnIndexOrThrow(_cursor, "estimateDisclaimer");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final List<CalculationRecordEntity> _result = new ArrayList<CalculationRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CalculationRecordEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            final double _tmpInitialMarginPaid;
            _tmpInitialMarginPaid = _cursor.getDouble(_cursorIndexOfInitialMarginPaid);
            final double _tmpDistanceToUpperCircuitInr;
            _tmpDistanceToUpperCircuitInr = _cursor.getDouble(_cursorIndexOfDistanceToUpperCircuitInr);
            final double _tmpDistanceToUpperCircuitPercent;
            _tmpDistanceToUpperCircuitPercent = _cursor.getDouble(_cursorIndexOfDistanceToUpperCircuitPercent);
            final double _tmpEstimatedRmsSquareOffPrice;
            _tmpEstimatedRmsSquareOffPrice = _cursor.getDouble(_cursorIndexOfEstimatedRmsSquareOffPrice);
            final double _tmpEstimatedRmsBufferPercent;
            _tmpEstimatedRmsBufferPercent = _cursor.getDouble(_cursorIndexOfEstimatedRmsBufferPercent);
            final double _tmpEstimatedLossAtRmsInr;
            _tmpEstimatedLossAtRmsInr = _cursor.getDouble(_cursorIndexOfEstimatedLossAtRmsInr);
            final double _tmpTotalEstimatedLossInr;
            _tmpTotalEstimatedLossInr = _cursor.getDouble(_cursorIndexOfTotalEstimatedLossInr);
            final double _tmpLossIfLockedInUcInr;
            _tmpLossIfLockedInUcInr = _cursor.getDouble(_cursorIndexOfLossIfLockedInUcInr);
            final double _tmpMaxAuctionRiskExposureInr;
            _tmpMaxAuctionRiskExposureInr = _cursor.getDouble(_cursorIndexOfMaxAuctionRiskExposureInr);
            final Double _tmpUserActualSquareOffPrice;
            if (_cursor.isNull(_cursorIndexOfUserActualSquareOffPrice)) {
              _tmpUserActualSquareOffPrice = null;
            } else {
              _tmpUserActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfUserActualSquareOffPrice);
            }
            final Double _tmpDiffActualToUcInr;
            if (_cursor.isNull(_cursorIndexOfDiffActualToUcInr)) {
              _tmpDiffActualToUcInr = null;
            } else {
              _tmpDiffActualToUcInr = _cursor.getDouble(_cursorIndexOfDiffActualToUcInr);
            }
            final Double _tmpDiffActualToUcPercent;
            if (_cursor.isNull(_cursorIndexOfDiffActualToUcPercent)) {
              _tmpDiffActualToUcPercent = null;
            } else {
              _tmpDiffActualToUcPercent = _cursor.getDouble(_cursorIndexOfDiffActualToUcPercent);
            }
            final Double _tmpUserActualLossInr;
            if (_cursor.isNull(_cursorIndexOfUserActualLossInr)) {
              _tmpUserActualLossInr = null;
            } else {
              _tmpUserActualLossInr = _cursor.getDouble(_cursorIndexOfUserActualLossInr);
            }
            final boolean _tmpIsEstimatedRule;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEstimatedRule);
            _tmpIsEstimatedRule = _tmp != 0;
            final String _tmpEstimateDisclaimer;
            _tmpEstimateDisclaimer = _cursor.getString(_cursorIndexOfEstimateDisclaimer);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            _item = new CalculationRecordEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpBrokerCode,_tmpBrokerName,_tmpQuantity,_tmpInitialMarginPaid,_tmpDistanceToUpperCircuitInr,_tmpDistanceToUpperCircuitPercent,_tmpEstimatedRmsSquareOffPrice,_tmpEstimatedRmsBufferPercent,_tmpEstimatedLossAtRmsInr,_tmpTotalEstimatedLossInr,_tmpLossIfLockedInUcInr,_tmpMaxAuctionRiskExposureInr,_tmpUserActualSquareOffPrice,_tmpDiffActualToUcInr,_tmpDiffActualToUcPercent,_tmpUserActualLossInr,_tmpIsEstimatedRule,_tmpEstimateDisclaimer,_tmpTimestamp,_tmpFormattedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CalculationRecordEntity>> getCalculationsForStock(final String symbol) {
    final String _sql = "SELECT * FROM calculation_records WHERE stockSymbol = ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, symbol);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"calculation_records"}, new Callable<List<CalculationRecordEntity>>() {
      @Override
      @NonNull
      public List<CalculationRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfInitialMarginPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "initialMarginPaid");
          final int _cursorIndexOfDistanceToUpperCircuitInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceToUpperCircuitInr");
          final int _cursorIndexOfDistanceToUpperCircuitPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceToUpperCircuitPercent");
          final int _cursorIndexOfEstimatedRmsSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedRmsSquareOffPrice");
          final int _cursorIndexOfEstimatedRmsBufferPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedRmsBufferPercent");
          final int _cursorIndexOfEstimatedLossAtRmsInr = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedLossAtRmsInr");
          final int _cursorIndexOfTotalEstimatedLossInr = CursorUtil.getColumnIndexOrThrow(_cursor, "totalEstimatedLossInr");
          final int _cursorIndexOfLossIfLockedInUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "lossIfLockedInUcInr");
          final int _cursorIndexOfMaxAuctionRiskExposureInr = CursorUtil.getColumnIndexOrThrow(_cursor, "maxAuctionRiskExposureInr");
          final int _cursorIndexOfUserActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "userActualSquareOffPrice");
          final int _cursorIndexOfDiffActualToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffActualToUcInr");
          final int _cursorIndexOfDiffActualToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffActualToUcPercent");
          final int _cursorIndexOfUserActualLossInr = CursorUtil.getColumnIndexOrThrow(_cursor, "userActualLossInr");
          final int _cursorIndexOfIsEstimatedRule = CursorUtil.getColumnIndexOrThrow(_cursor, "isEstimatedRule");
          final int _cursorIndexOfEstimateDisclaimer = CursorUtil.getColumnIndexOrThrow(_cursor, "estimateDisclaimer");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final List<CalculationRecordEntity> _result = new ArrayList<CalculationRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CalculationRecordEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            final double _tmpInitialMarginPaid;
            _tmpInitialMarginPaid = _cursor.getDouble(_cursorIndexOfInitialMarginPaid);
            final double _tmpDistanceToUpperCircuitInr;
            _tmpDistanceToUpperCircuitInr = _cursor.getDouble(_cursorIndexOfDistanceToUpperCircuitInr);
            final double _tmpDistanceToUpperCircuitPercent;
            _tmpDistanceToUpperCircuitPercent = _cursor.getDouble(_cursorIndexOfDistanceToUpperCircuitPercent);
            final double _tmpEstimatedRmsSquareOffPrice;
            _tmpEstimatedRmsSquareOffPrice = _cursor.getDouble(_cursorIndexOfEstimatedRmsSquareOffPrice);
            final double _tmpEstimatedRmsBufferPercent;
            _tmpEstimatedRmsBufferPercent = _cursor.getDouble(_cursorIndexOfEstimatedRmsBufferPercent);
            final double _tmpEstimatedLossAtRmsInr;
            _tmpEstimatedLossAtRmsInr = _cursor.getDouble(_cursorIndexOfEstimatedLossAtRmsInr);
            final double _tmpTotalEstimatedLossInr;
            _tmpTotalEstimatedLossInr = _cursor.getDouble(_cursorIndexOfTotalEstimatedLossInr);
            final double _tmpLossIfLockedInUcInr;
            _tmpLossIfLockedInUcInr = _cursor.getDouble(_cursorIndexOfLossIfLockedInUcInr);
            final double _tmpMaxAuctionRiskExposureInr;
            _tmpMaxAuctionRiskExposureInr = _cursor.getDouble(_cursorIndexOfMaxAuctionRiskExposureInr);
            final Double _tmpUserActualSquareOffPrice;
            if (_cursor.isNull(_cursorIndexOfUserActualSquareOffPrice)) {
              _tmpUserActualSquareOffPrice = null;
            } else {
              _tmpUserActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfUserActualSquareOffPrice);
            }
            final Double _tmpDiffActualToUcInr;
            if (_cursor.isNull(_cursorIndexOfDiffActualToUcInr)) {
              _tmpDiffActualToUcInr = null;
            } else {
              _tmpDiffActualToUcInr = _cursor.getDouble(_cursorIndexOfDiffActualToUcInr);
            }
            final Double _tmpDiffActualToUcPercent;
            if (_cursor.isNull(_cursorIndexOfDiffActualToUcPercent)) {
              _tmpDiffActualToUcPercent = null;
            } else {
              _tmpDiffActualToUcPercent = _cursor.getDouble(_cursorIndexOfDiffActualToUcPercent);
            }
            final Double _tmpUserActualLossInr;
            if (_cursor.isNull(_cursorIndexOfUserActualLossInr)) {
              _tmpUserActualLossInr = null;
            } else {
              _tmpUserActualLossInr = _cursor.getDouble(_cursorIndexOfUserActualLossInr);
            }
            final boolean _tmpIsEstimatedRule;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEstimatedRule);
            _tmpIsEstimatedRule = _tmp != 0;
            final String _tmpEstimateDisclaimer;
            _tmpEstimateDisclaimer = _cursor.getString(_cursorIndexOfEstimateDisclaimer);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            _item = new CalculationRecordEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpBrokerCode,_tmpBrokerName,_tmpQuantity,_tmpInitialMarginPaid,_tmpDistanceToUpperCircuitInr,_tmpDistanceToUpperCircuitPercent,_tmpEstimatedRmsSquareOffPrice,_tmpEstimatedRmsBufferPercent,_tmpEstimatedLossAtRmsInr,_tmpTotalEstimatedLossInr,_tmpLossIfLockedInUcInr,_tmpMaxAuctionRiskExposureInr,_tmpUserActualSquareOffPrice,_tmpDiffActualToUcInr,_tmpDiffActualToUcPercent,_tmpUserActualLossInr,_tmpIsEstimatedRule,_tmpEstimateDisclaimer,_tmpTimestamp,_tmpFormattedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
