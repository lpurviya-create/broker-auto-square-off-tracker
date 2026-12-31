package com.indiantrading.brokersquareofftracker.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.indiantrading.brokersquareofftracker.data.local.Converters;
import com.indiantrading.brokersquareofftracker.data.model.Exchange;
import com.indiantrading.brokersquareofftracker.data.model.StockEntity;
import com.indiantrading.brokersquareofftracker.data.model.SurveillanceCategory;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalStateException;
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
public final class StockDao_Impl implements StockDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<StockEntity> __insertionAdapterOfStockEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<StockEntity> __updateAdapterOfStockEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLtp;

  public StockDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfStockEntity = new EntityInsertionAdapter<StockEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `stocks` (`symbol`,`companyName`,`exchange`,`ltp`,`previousClose`,`upperCircuit`,`lowerCircuit`,`circuitBandPercent`,`isFnO`,`surveillance`,`isIntradayShortAllowed`,`dayHigh`,`dayLow`,`volume`,`lastUpdatedTimestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StockEntity entity) {
        statement.bindString(1, entity.getSymbol());
        statement.bindString(2, entity.getCompanyName());
        final String _tmp = __converters.fromExchange(entity.getExchange());
        if (_tmp == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, _tmp);
        }
        statement.bindDouble(4, entity.getLtp());
        statement.bindDouble(5, entity.getPreviousClose());
        statement.bindDouble(6, entity.getUpperCircuit());
        statement.bindDouble(7, entity.getLowerCircuit());
        statement.bindDouble(8, entity.getCircuitBandPercent());
        final int _tmp_1 = entity.isFnO() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        final String _tmp_2 = __converters.fromSurveillanceCategory(entity.getSurveillance());
        if (_tmp_2 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_2);
        }
        final int _tmp_3 = entity.isIntradayShortAllowed() ? 1 : 0;
        statement.bindLong(11, _tmp_3);
        statement.bindDouble(12, entity.getDayHigh());
        statement.bindDouble(13, entity.getDayLow());
        statement.bindLong(14, entity.getVolume());
        statement.bindLong(15, entity.getLastUpdatedTimestamp());
      }
    };
    this.__updateAdapterOfStockEntity = new EntityDeletionOrUpdateAdapter<StockEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `stocks` SET `symbol` = ?,`companyName` = ?,`exchange` = ?,`ltp` = ?,`previousClose` = ?,`upperCircuit` = ?,`lowerCircuit` = ?,`circuitBandPercent` = ?,`isFnO` = ?,`surveillance` = ?,`isIntradayShortAllowed` = ?,`dayHigh` = ?,`dayLow` = ?,`volume` = ?,`lastUpdatedTimestamp` = ? WHERE `symbol` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StockEntity entity) {
        statement.bindString(1, entity.getSymbol());
        statement.bindString(2, entity.getCompanyName());
        final String _tmp = __converters.fromExchange(entity.getExchange());
        if (_tmp == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, _tmp);
        }
        statement.bindDouble(4, entity.getLtp());
        statement.bindDouble(5, entity.getPreviousClose());
        statement.bindDouble(6, entity.getUpperCircuit());
        statement.bindDouble(7, entity.getLowerCircuit());
        statement.bindDouble(8, entity.getCircuitBandPercent());
        final int _tmp_1 = entity.isFnO() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        final String _tmp_2 = __converters.fromSurveillanceCategory(entity.getSurveillance());
        if (_tmp_2 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_2);
        }
        final int _tmp_3 = entity.isIntradayShortAllowed() ? 1 : 0;
        statement.bindLong(11, _tmp_3);
        statement.bindDouble(12, entity.getDayHigh());
        statement.bindDouble(13, entity.getDayLow());
        statement.bindLong(14, entity.getVolume());
        statement.bindLong(15, entity.getLastUpdatedTimestamp());
        statement.bindString(16, entity.getSymbol());
      }
    };
    this.__preparedStmtOfUpdateLtp = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE stocks SET ltp = ?, dayHigh = MAX(dayHigh, ?), dayLow = MIN(dayLow, ?), lastUpdatedTimestamp = ? WHERE symbol = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<StockEntity> stocks,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfStockEntity.insert(stocks);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final StockEntity stock, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfStockEntity.insert(stock);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final StockEntity stock, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfStockEntity.handle(stock);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateLtp(final String symbol, final double newLtp, final long timestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLtp.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, newLtp);
        _argIndex = 2;
        _stmt.bindDouble(_argIndex, newLtp);
        _argIndex = 3;
        _stmt.bindDouble(_argIndex, newLtp);
        _argIndex = 4;
        _stmt.bindLong(_argIndex, timestamp);
        _argIndex = 5;
        _stmt.bindString(_argIndex, symbol);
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
          __preparedStmtOfUpdateLtp.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<StockEntity>> getAllStocksOrderedByProximityToUc() {
    final String _sql = "SELECT * FROM stocks ORDER BY ((upperCircuit - ltp) / upperCircuit) ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"stocks"}, new Callable<List<StockEntity>>() {
      @Override
      @NonNull
      public List<StockEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfCompanyName = CursorUtil.getColumnIndexOrThrow(_cursor, "companyName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfLtp = CursorUtil.getColumnIndexOrThrow(_cursor, "ltp");
          final int _cursorIndexOfPreviousClose = CursorUtil.getColumnIndexOrThrow(_cursor, "previousClose");
          final int _cursorIndexOfUpperCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuit");
          final int _cursorIndexOfLowerCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "lowerCircuit");
          final int _cursorIndexOfCircuitBandPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBandPercent");
          final int _cursorIndexOfIsFnO = CursorUtil.getColumnIndexOrThrow(_cursor, "isFnO");
          final int _cursorIndexOfSurveillance = CursorUtil.getColumnIndexOrThrow(_cursor, "surveillance");
          final int _cursorIndexOfIsIntradayShortAllowed = CursorUtil.getColumnIndexOrThrow(_cursor, "isIntradayShortAllowed");
          final int _cursorIndexOfDayHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "dayHigh");
          final int _cursorIndexOfDayLow = CursorUtil.getColumnIndexOrThrow(_cursor, "dayLow");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfLastUpdatedTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdatedTimestamp");
          final List<StockEntity> _result = new ArrayList<StockEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StockEntity _item;
            final String _tmpSymbol;
            _tmpSymbol = _cursor.getString(_cursorIndexOfSymbol);
            final String _tmpCompanyName;
            _tmpCompanyName = _cursor.getString(_cursorIndexOfCompanyName);
            final Exchange _tmpExchange;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfExchange)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfExchange);
            }
            final Exchange _tmp_1 = __converters.toExchange(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.Exchange', but it was NULL.");
            } else {
              _tmpExchange = _tmp_1;
            }
            final double _tmpLtp;
            _tmpLtp = _cursor.getDouble(_cursorIndexOfLtp);
            final double _tmpPreviousClose;
            _tmpPreviousClose = _cursor.getDouble(_cursorIndexOfPreviousClose);
            final double _tmpUpperCircuit;
            _tmpUpperCircuit = _cursor.getDouble(_cursorIndexOfUpperCircuit);
            final double _tmpLowerCircuit;
            _tmpLowerCircuit = _cursor.getDouble(_cursorIndexOfLowerCircuit);
            final double _tmpCircuitBandPercent;
            _tmpCircuitBandPercent = _cursor.getDouble(_cursorIndexOfCircuitBandPercent);
            final boolean _tmpIsFnO;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFnO);
            _tmpIsFnO = _tmp_2 != 0;
            final SurveillanceCategory _tmpSurveillance;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfSurveillance)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfSurveillance);
            }
            final SurveillanceCategory _tmp_4 = __converters.toSurveillanceCategory(_tmp_3);
            if (_tmp_4 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.SurveillanceCategory', but it was NULL.");
            } else {
              _tmpSurveillance = _tmp_4;
            }
            final boolean _tmpIsIntradayShortAllowed;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsIntradayShortAllowed);
            _tmpIsIntradayShortAllowed = _tmp_5 != 0;
            final double _tmpDayHigh;
            _tmpDayHigh = _cursor.getDouble(_cursorIndexOfDayHigh);
            final double _tmpDayLow;
            _tmpDayLow = _cursor.getDouble(_cursorIndexOfDayLow);
            final long _tmpVolume;
            _tmpVolume = _cursor.getLong(_cursorIndexOfVolume);
            final long _tmpLastUpdatedTimestamp;
            _tmpLastUpdatedTimestamp = _cursor.getLong(_cursorIndexOfLastUpdatedTimestamp);
            _item = new StockEntity(_tmpSymbol,_tmpCompanyName,_tmpExchange,_tmpLtp,_tmpPreviousClose,_tmpUpperCircuit,_tmpLowerCircuit,_tmpCircuitBandPercent,_tmpIsFnO,_tmpSurveillance,_tmpIsIntradayShortAllowed,_tmpDayHigh,_tmpDayLow,_tmpVolume,_tmpLastUpdatedTimestamp);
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
  public Flow<List<StockEntity>> getStocksNearUpperCircuit() {
    final String _sql = "SELECT * FROM stocks WHERE ((upperCircuit - ltp) / upperCircuit * 100.0) <= 3.0 ORDER BY ((upperCircuit - ltp) / upperCircuit) ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"stocks"}, new Callable<List<StockEntity>>() {
      @Override
      @NonNull
      public List<StockEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfCompanyName = CursorUtil.getColumnIndexOrThrow(_cursor, "companyName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfLtp = CursorUtil.getColumnIndexOrThrow(_cursor, "ltp");
          final int _cursorIndexOfPreviousClose = CursorUtil.getColumnIndexOrThrow(_cursor, "previousClose");
          final int _cursorIndexOfUpperCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuit");
          final int _cursorIndexOfLowerCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "lowerCircuit");
          final int _cursorIndexOfCircuitBandPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBandPercent");
          final int _cursorIndexOfIsFnO = CursorUtil.getColumnIndexOrThrow(_cursor, "isFnO");
          final int _cursorIndexOfSurveillance = CursorUtil.getColumnIndexOrThrow(_cursor, "surveillance");
          final int _cursorIndexOfIsIntradayShortAllowed = CursorUtil.getColumnIndexOrThrow(_cursor, "isIntradayShortAllowed");
          final int _cursorIndexOfDayHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "dayHigh");
          final int _cursorIndexOfDayLow = CursorUtil.getColumnIndexOrThrow(_cursor, "dayLow");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfLastUpdatedTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdatedTimestamp");
          final List<StockEntity> _result = new ArrayList<StockEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StockEntity _item;
            final String _tmpSymbol;
            _tmpSymbol = _cursor.getString(_cursorIndexOfSymbol);
            final String _tmpCompanyName;
            _tmpCompanyName = _cursor.getString(_cursorIndexOfCompanyName);
            final Exchange _tmpExchange;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfExchange)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfExchange);
            }
            final Exchange _tmp_1 = __converters.toExchange(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.Exchange', but it was NULL.");
            } else {
              _tmpExchange = _tmp_1;
            }
            final double _tmpLtp;
            _tmpLtp = _cursor.getDouble(_cursorIndexOfLtp);
            final double _tmpPreviousClose;
            _tmpPreviousClose = _cursor.getDouble(_cursorIndexOfPreviousClose);
            final double _tmpUpperCircuit;
            _tmpUpperCircuit = _cursor.getDouble(_cursorIndexOfUpperCircuit);
            final double _tmpLowerCircuit;
            _tmpLowerCircuit = _cursor.getDouble(_cursorIndexOfLowerCircuit);
            final double _tmpCircuitBandPercent;
            _tmpCircuitBandPercent = _cursor.getDouble(_cursorIndexOfCircuitBandPercent);
            final boolean _tmpIsFnO;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFnO);
            _tmpIsFnO = _tmp_2 != 0;
            final SurveillanceCategory _tmpSurveillance;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfSurveillance)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfSurveillance);
            }
            final SurveillanceCategory _tmp_4 = __converters.toSurveillanceCategory(_tmp_3);
            if (_tmp_4 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.SurveillanceCategory', but it was NULL.");
            } else {
              _tmpSurveillance = _tmp_4;
            }
            final boolean _tmpIsIntradayShortAllowed;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsIntradayShortAllowed);
            _tmpIsIntradayShortAllowed = _tmp_5 != 0;
            final double _tmpDayHigh;
            _tmpDayHigh = _cursor.getDouble(_cursorIndexOfDayHigh);
            final double _tmpDayLow;
            _tmpDayLow = _cursor.getDouble(_cursorIndexOfDayLow);
            final long _tmpVolume;
            _tmpVolume = _cursor.getLong(_cursorIndexOfVolume);
            final long _tmpLastUpdatedTimestamp;
            _tmpLastUpdatedTimestamp = _cursor.getLong(_cursorIndexOfLastUpdatedTimestamp);
            _item = new StockEntity(_tmpSymbol,_tmpCompanyName,_tmpExchange,_tmpLtp,_tmpPreviousClose,_tmpUpperCircuit,_tmpLowerCircuit,_tmpCircuitBandPercent,_tmpIsFnO,_tmpSurveillance,_tmpIsIntradayShortAllowed,_tmpDayHigh,_tmpDayLow,_tmpVolume,_tmpLastUpdatedTimestamp);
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
  public Object getStockBySymbol(final String symbol,
      final Continuation<? super StockEntity> $completion) {
    final String _sql = "SELECT * FROM stocks WHERE symbol = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, symbol);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<StockEntity>() {
      @Override
      @Nullable
      public StockEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfCompanyName = CursorUtil.getColumnIndexOrThrow(_cursor, "companyName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfLtp = CursorUtil.getColumnIndexOrThrow(_cursor, "ltp");
          final int _cursorIndexOfPreviousClose = CursorUtil.getColumnIndexOrThrow(_cursor, "previousClose");
          final int _cursorIndexOfUpperCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuit");
          final int _cursorIndexOfLowerCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "lowerCircuit");
          final int _cursorIndexOfCircuitBandPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBandPercent");
          final int _cursorIndexOfIsFnO = CursorUtil.getColumnIndexOrThrow(_cursor, "isFnO");
          final int _cursorIndexOfSurveillance = CursorUtil.getColumnIndexOrThrow(_cursor, "surveillance");
          final int _cursorIndexOfIsIntradayShortAllowed = CursorUtil.getColumnIndexOrThrow(_cursor, "isIntradayShortAllowed");
          final int _cursorIndexOfDayHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "dayHigh");
          final int _cursorIndexOfDayLow = CursorUtil.getColumnIndexOrThrow(_cursor, "dayLow");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfLastUpdatedTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdatedTimestamp");
          final StockEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpSymbol;
            _tmpSymbol = _cursor.getString(_cursorIndexOfSymbol);
            final String _tmpCompanyName;
            _tmpCompanyName = _cursor.getString(_cursorIndexOfCompanyName);
            final Exchange _tmpExchange;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfExchange)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfExchange);
            }
            final Exchange _tmp_1 = __converters.toExchange(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.Exchange', but it was NULL.");
            } else {
              _tmpExchange = _tmp_1;
            }
            final double _tmpLtp;
            _tmpLtp = _cursor.getDouble(_cursorIndexOfLtp);
            final double _tmpPreviousClose;
            _tmpPreviousClose = _cursor.getDouble(_cursorIndexOfPreviousClose);
            final double _tmpUpperCircuit;
            _tmpUpperCircuit = _cursor.getDouble(_cursorIndexOfUpperCircuit);
            final double _tmpLowerCircuit;
            _tmpLowerCircuit = _cursor.getDouble(_cursorIndexOfLowerCircuit);
            final double _tmpCircuitBandPercent;
            _tmpCircuitBandPercent = _cursor.getDouble(_cursorIndexOfCircuitBandPercent);
            final boolean _tmpIsFnO;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFnO);
            _tmpIsFnO = _tmp_2 != 0;
            final SurveillanceCategory _tmpSurveillance;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfSurveillance)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfSurveillance);
            }
            final SurveillanceCategory _tmp_4 = __converters.toSurveillanceCategory(_tmp_3);
            if (_tmp_4 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.SurveillanceCategory', but it was NULL.");
            } else {
              _tmpSurveillance = _tmp_4;
            }
            final boolean _tmpIsIntradayShortAllowed;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsIntradayShortAllowed);
            _tmpIsIntradayShortAllowed = _tmp_5 != 0;
            final double _tmpDayHigh;
            _tmpDayHigh = _cursor.getDouble(_cursorIndexOfDayHigh);
            final double _tmpDayLow;
            _tmpDayLow = _cursor.getDouble(_cursorIndexOfDayLow);
            final long _tmpVolume;
            _tmpVolume = _cursor.getLong(_cursorIndexOfVolume);
            final long _tmpLastUpdatedTimestamp;
            _tmpLastUpdatedTimestamp = _cursor.getLong(_cursorIndexOfLastUpdatedTimestamp);
            _result = new StockEntity(_tmpSymbol,_tmpCompanyName,_tmpExchange,_tmpLtp,_tmpPreviousClose,_tmpUpperCircuit,_tmpLowerCircuit,_tmpCircuitBandPercent,_tmpIsFnO,_tmpSurveillance,_tmpIsIntradayShortAllowed,_tmpDayHigh,_tmpDayLow,_tmpVolume,_tmpLastUpdatedTimestamp);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<StockEntity> observeStockBySymbol(final String symbol) {
    final String _sql = "SELECT * FROM stocks WHERE symbol = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, symbol);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"stocks"}, new Callable<StockEntity>() {
      @Override
      @Nullable
      public StockEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfCompanyName = CursorUtil.getColumnIndexOrThrow(_cursor, "companyName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfLtp = CursorUtil.getColumnIndexOrThrow(_cursor, "ltp");
          final int _cursorIndexOfPreviousClose = CursorUtil.getColumnIndexOrThrow(_cursor, "previousClose");
          final int _cursorIndexOfUpperCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuit");
          final int _cursorIndexOfLowerCircuit = CursorUtil.getColumnIndexOrThrow(_cursor, "lowerCircuit");
          final int _cursorIndexOfCircuitBandPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBandPercent");
          final int _cursorIndexOfIsFnO = CursorUtil.getColumnIndexOrThrow(_cursor, "isFnO");
          final int _cursorIndexOfSurveillance = CursorUtil.getColumnIndexOrThrow(_cursor, "surveillance");
          final int _cursorIndexOfIsIntradayShortAllowed = CursorUtil.getColumnIndexOrThrow(_cursor, "isIntradayShortAllowed");
          final int _cursorIndexOfDayHigh = CursorUtil.getColumnIndexOrThrow(_cursor, "dayHigh");
          final int _cursorIndexOfDayLow = CursorUtil.getColumnIndexOrThrow(_cursor, "dayLow");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfLastUpdatedTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdatedTimestamp");
          final StockEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpSymbol;
            _tmpSymbol = _cursor.getString(_cursorIndexOfSymbol);
            final String _tmpCompanyName;
            _tmpCompanyName = _cursor.getString(_cursorIndexOfCompanyName);
            final Exchange _tmpExchange;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfExchange)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfExchange);
            }
            final Exchange _tmp_1 = __converters.toExchange(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.Exchange', but it was NULL.");
            } else {
              _tmpExchange = _tmp_1;
            }
            final double _tmpLtp;
            _tmpLtp = _cursor.getDouble(_cursorIndexOfLtp);
            final double _tmpPreviousClose;
            _tmpPreviousClose = _cursor.getDouble(_cursorIndexOfPreviousClose);
            final double _tmpUpperCircuit;
            _tmpUpperCircuit = _cursor.getDouble(_cursorIndexOfUpperCircuit);
            final double _tmpLowerCircuit;
            _tmpLowerCircuit = _cursor.getDouble(_cursorIndexOfLowerCircuit);
            final double _tmpCircuitBandPercent;
            _tmpCircuitBandPercent = _cursor.getDouble(_cursorIndexOfCircuitBandPercent);
            final boolean _tmpIsFnO;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFnO);
            _tmpIsFnO = _tmp_2 != 0;
            final SurveillanceCategory _tmpSurveillance;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfSurveillance)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfSurveillance);
            }
            final SurveillanceCategory _tmp_4 = __converters.toSurveillanceCategory(_tmp_3);
            if (_tmp_4 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.SurveillanceCategory', but it was NULL.");
            } else {
              _tmpSurveillance = _tmp_4;
            }
            final boolean _tmpIsIntradayShortAllowed;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsIntradayShortAllowed);
            _tmpIsIntradayShortAllowed = _tmp_5 != 0;
            final double _tmpDayHigh;
            _tmpDayHigh = _cursor.getDouble(_cursorIndexOfDayHigh);
            final double _tmpDayLow;
            _tmpDayLow = _cursor.getDouble(_cursorIndexOfDayLow);
            final long _tmpVolume;
            _tmpVolume = _cursor.getLong(_cursorIndexOfVolume);
            final long _tmpLastUpdatedTimestamp;
            _tmpLastUpdatedTimestamp = _cursor.getLong(_cursorIndexOfLastUpdatedTimestamp);
            _result = new StockEntity(_tmpSymbol,_tmpCompanyName,_tmpExchange,_tmpLtp,_tmpPreviousClose,_tmpUpperCircuit,_tmpLowerCircuit,_tmpCircuitBandPercent,_tmpIsFnO,_tmpSurveillance,_tmpIsIntradayShortAllowed,_tmpDayHigh,_tmpDayLow,_tmpVolume,_tmpLastUpdatedTimestamp);
          } else {
            _result = null;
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
