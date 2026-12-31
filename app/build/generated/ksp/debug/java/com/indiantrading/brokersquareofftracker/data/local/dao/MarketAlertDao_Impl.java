package com.indiantrading.brokersquareofftracker.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.indiantrading.brokersquareofftracker.data.local.Converters;
import com.indiantrading.brokersquareofftracker.data.model.AlertSeverity;
import com.indiantrading.brokersquareofftracker.data.model.AlertType;
import com.indiantrading.brokersquareofftracker.data.model.MarketAlertEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.IllegalStateException;
import java.lang.Integer;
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
public final class MarketAlertDao_Impl implements MarketAlertDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MarketAlertEntity> __insertionAdapterOfMarketAlertEntity;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfMarkAsRead;

  private final SharedSQLiteStatement __preparedStmtOfMarkAllAsRead;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public MarketAlertDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMarketAlertEntity = new EntityInsertionAdapter<MarketAlertEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `market_alerts` (`id`,`alertType`,`severity`,`title`,`message`,`stockSymbol`,`stockName`,`brokerCode`,`brokerName`,`upperCircuitPrice`,`ltpAtAlert`,`distanceToUcPercent`,`timestamp`,`formattedTime`,`isRead`,`isUserCreated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MarketAlertEntity entity) {
        statement.bindLong(1, entity.getId());
        final String _tmp = __converters.fromAlertType(entity.getAlertType());
        if (_tmp == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, _tmp);
        }
        final String _tmp_1 = __converters.fromAlertSeverity(entity.getSeverity());
        if (_tmp_1 == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, _tmp_1);
        }
        statement.bindString(4, entity.getTitle());
        statement.bindString(5, entity.getMessage());
        if (entity.getStockSymbol() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getStockSymbol());
        }
        if (entity.getStockName() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getStockName());
        }
        if (entity.getBrokerCode() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBrokerCode());
        }
        if (entity.getBrokerName() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getBrokerName());
        }
        if (entity.getUpperCircuitPrice() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getUpperCircuitPrice());
        }
        if (entity.getLtpAtAlert() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getLtpAtAlert());
        }
        if (entity.getDistanceToUcPercent() == null) {
          statement.bindNull(12);
        } else {
          statement.bindDouble(12, entity.getDistanceToUcPercent());
        }
        statement.bindLong(13, entity.getTimestamp());
        statement.bindString(14, entity.getFormattedTime());
        final int _tmp_2 = entity.isRead() ? 1 : 0;
        statement.bindLong(15, _tmp_2);
        final int _tmp_3 = entity.isUserCreated() ? 1 : 0;
        statement.bindLong(16, _tmp_3);
      }
    };
    this.__preparedStmtOfMarkAsRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE market_alerts SET isRead = 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarkAllAsRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE market_alerts SET isRead = 1";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM market_alerts WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM market_alerts";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final MarketAlertEntity alert,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfMarketAlertEntity.insertAndReturnId(alert);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<MarketAlertEntity> alerts,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMarketAlertEntity.insert(alerts);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsRead(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsRead.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfMarkAsRead.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object markAllAsRead(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAllAsRead.acquire();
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
          __preparedStmtOfMarkAllAsRead.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfDeleteById.release(_stmt);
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
  public Flow<List<MarketAlertEntity>> getAllAlerts() {
    final String _sql = "SELECT * FROM market_alerts ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"market_alerts"}, new Callable<List<MarketAlertEntity>>() {
      @Override
      @NonNull
      public List<MarketAlertEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAlertType = CursorUtil.getColumnIndexOrThrow(_cursor, "alertType");
          final int _cursorIndexOfSeverity = CursorUtil.getColumnIndexOrThrow(_cursor, "severity");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfLtpAtAlert = CursorUtil.getColumnIndexOrThrow(_cursor, "ltpAtAlert");
          final int _cursorIndexOfDistanceToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceToUcPercent");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfFormattedTime = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedTime");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "isRead");
          final int _cursorIndexOfIsUserCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "isUserCreated");
          final List<MarketAlertEntity> _result = new ArrayList<MarketAlertEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MarketAlertEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final AlertType _tmpAlertType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfAlertType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfAlertType);
            }
            final AlertType _tmp_1 = __converters.toAlertType(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.AlertType', but it was NULL.");
            } else {
              _tmpAlertType = _tmp_1;
            }
            final AlertSeverity _tmpSeverity;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSeverity)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfSeverity);
            }
            final AlertSeverity _tmp_3 = __converters.toAlertSeverity(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.AlertSeverity', but it was NULL.");
            } else {
              _tmpSeverity = _tmp_3;
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final String _tmpStockSymbol;
            if (_cursor.isNull(_cursorIndexOfStockSymbol)) {
              _tmpStockSymbol = null;
            } else {
              _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            }
            final String _tmpStockName;
            if (_cursor.isNull(_cursorIndexOfStockName)) {
              _tmpStockName = null;
            } else {
              _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            }
            final String _tmpBrokerCode;
            if (_cursor.isNull(_cursorIndexOfBrokerCode)) {
              _tmpBrokerCode = null;
            } else {
              _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            }
            final String _tmpBrokerName;
            if (_cursor.isNull(_cursorIndexOfBrokerName)) {
              _tmpBrokerName = null;
            } else {
              _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            }
            final Double _tmpUpperCircuitPrice;
            if (_cursor.isNull(_cursorIndexOfUpperCircuitPrice)) {
              _tmpUpperCircuitPrice = null;
            } else {
              _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            }
            final Double _tmpLtpAtAlert;
            if (_cursor.isNull(_cursorIndexOfLtpAtAlert)) {
              _tmpLtpAtAlert = null;
            } else {
              _tmpLtpAtAlert = _cursor.getDouble(_cursorIndexOfLtpAtAlert);
            }
            final Double _tmpDistanceToUcPercent;
            if (_cursor.isNull(_cursorIndexOfDistanceToUcPercent)) {
              _tmpDistanceToUcPercent = null;
            } else {
              _tmpDistanceToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceToUcPercent);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpFormattedTime;
            _tmpFormattedTime = _cursor.getString(_cursorIndexOfFormattedTime);
            final boolean _tmpIsRead;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsRead);
            _tmpIsRead = _tmp_4 != 0;
            final boolean _tmpIsUserCreated;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsUserCreated);
            _tmpIsUserCreated = _tmp_5 != 0;
            _item = new MarketAlertEntity(_tmpId,_tmpAlertType,_tmpSeverity,_tmpTitle,_tmpMessage,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpUpperCircuitPrice,_tmpLtpAtAlert,_tmpDistanceToUcPercent,_tmpTimestamp,_tmpFormattedTime,_tmpIsRead,_tmpIsUserCreated);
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
  public Flow<List<MarketAlertEntity>> getUnreadAlerts() {
    final String _sql = "SELECT * FROM market_alerts WHERE isRead = 0 ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"market_alerts"}, new Callable<List<MarketAlertEntity>>() {
      @Override
      @NonNull
      public List<MarketAlertEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAlertType = CursorUtil.getColumnIndexOrThrow(_cursor, "alertType");
          final int _cursorIndexOfSeverity = CursorUtil.getColumnIndexOrThrow(_cursor, "severity");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfLtpAtAlert = CursorUtil.getColumnIndexOrThrow(_cursor, "ltpAtAlert");
          final int _cursorIndexOfDistanceToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceToUcPercent");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfFormattedTime = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedTime");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "isRead");
          final int _cursorIndexOfIsUserCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "isUserCreated");
          final List<MarketAlertEntity> _result = new ArrayList<MarketAlertEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MarketAlertEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final AlertType _tmpAlertType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfAlertType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfAlertType);
            }
            final AlertType _tmp_1 = __converters.toAlertType(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.AlertType', but it was NULL.");
            } else {
              _tmpAlertType = _tmp_1;
            }
            final AlertSeverity _tmpSeverity;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSeverity)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfSeverity);
            }
            final AlertSeverity _tmp_3 = __converters.toAlertSeverity(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.AlertSeverity', but it was NULL.");
            } else {
              _tmpSeverity = _tmp_3;
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final String _tmpStockSymbol;
            if (_cursor.isNull(_cursorIndexOfStockSymbol)) {
              _tmpStockSymbol = null;
            } else {
              _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            }
            final String _tmpStockName;
            if (_cursor.isNull(_cursorIndexOfStockName)) {
              _tmpStockName = null;
            } else {
              _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            }
            final String _tmpBrokerCode;
            if (_cursor.isNull(_cursorIndexOfBrokerCode)) {
              _tmpBrokerCode = null;
            } else {
              _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            }
            final String _tmpBrokerName;
            if (_cursor.isNull(_cursorIndexOfBrokerName)) {
              _tmpBrokerName = null;
            } else {
              _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            }
            final Double _tmpUpperCircuitPrice;
            if (_cursor.isNull(_cursorIndexOfUpperCircuitPrice)) {
              _tmpUpperCircuitPrice = null;
            } else {
              _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            }
            final Double _tmpLtpAtAlert;
            if (_cursor.isNull(_cursorIndexOfLtpAtAlert)) {
              _tmpLtpAtAlert = null;
            } else {
              _tmpLtpAtAlert = _cursor.getDouble(_cursorIndexOfLtpAtAlert);
            }
            final Double _tmpDistanceToUcPercent;
            if (_cursor.isNull(_cursorIndexOfDistanceToUcPercent)) {
              _tmpDistanceToUcPercent = null;
            } else {
              _tmpDistanceToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceToUcPercent);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpFormattedTime;
            _tmpFormattedTime = _cursor.getString(_cursorIndexOfFormattedTime);
            final boolean _tmpIsRead;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsRead);
            _tmpIsRead = _tmp_4 != 0;
            final boolean _tmpIsUserCreated;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsUserCreated);
            _tmpIsUserCreated = _tmp_5 != 0;
            _item = new MarketAlertEntity(_tmpId,_tmpAlertType,_tmpSeverity,_tmpTitle,_tmpMessage,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpUpperCircuitPrice,_tmpLtpAtAlert,_tmpDistanceToUcPercent,_tmpTimestamp,_tmpFormattedTime,_tmpIsRead,_tmpIsUserCreated);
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
  public Flow<Integer> getUnreadAlertCount() {
    final String _sql = "SELECT COUNT(*) FROM market_alerts WHERE isRead = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"market_alerts"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
