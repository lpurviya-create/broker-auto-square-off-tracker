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
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.indiantrading.brokersquareofftracker.data.local.Converters;
import com.indiantrading.brokersquareofftracker.data.model.Exchange;
import com.indiantrading.brokersquareofftracker.data.model.SquareOffEventEntity;
import com.indiantrading.brokersquareofftracker.data.model.TriggerReason;
import com.indiantrading.brokersquareofftracker.data.model.VerificationStatus;
import java.lang.Class;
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
public final class SquareOffEventDao_Impl implements SquareOffEventDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SquareOffEventEntity> __insertionAdapterOfSquareOffEventEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<SquareOffEventEntity> __deletionAdapterOfSquareOffEventEntity;

  public SquareOffEventDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSquareOffEventEntity = new EntityInsertionAdapter<SquareOffEventEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `square_off_events` (`id`,`stockSymbol`,`stockName`,`brokerCode`,`brokerName`,`exchange`,`sellingPrice`,`upperCircuitPrice`,`actualSquareOffPrice`,`diffSellToSquareOffInr`,`diffSellToSquareOffPercent`,`distanceSquareOffToUcInr`,`distanceSquareOffToUcPercent`,`eventTimestamp`,`formattedDate`,`triggerReason`,`verificationStatus`,`dataSource`,`notes`,`squareOffSequenceOrder`,`auctionPenaltyAvoidedInr`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SquareOffEventEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getStockSymbol());
        statement.bindString(3, entity.getStockName());
        statement.bindString(4, entity.getBrokerCode());
        statement.bindString(5, entity.getBrokerName());
        final String _tmp = __converters.fromExchange(entity.getExchange());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        statement.bindDouble(7, entity.getSellingPrice());
        statement.bindDouble(8, entity.getUpperCircuitPrice());
        statement.bindDouble(9, entity.getActualSquareOffPrice());
        statement.bindDouble(10, entity.getDiffSellToSquareOffInr());
        statement.bindDouble(11, entity.getDiffSellToSquareOffPercent());
        statement.bindDouble(12, entity.getDistanceSquareOffToUcInr());
        statement.bindDouble(13, entity.getDistanceSquareOffToUcPercent());
        statement.bindLong(14, entity.getEventTimestamp());
        statement.bindString(15, entity.getFormattedDate());
        final String _tmp_1 = __converters.fromTriggerReason(entity.getTriggerReason());
        if (_tmp_1 == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, _tmp_1);
        }
        final String _tmp_2 = __converters.fromVerificationStatus(entity.getVerificationStatus());
        if (_tmp_2 == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, _tmp_2);
        }
        statement.bindString(18, entity.getDataSource());
        statement.bindString(19, entity.getNotes());
        statement.bindLong(20, entity.getSquareOffSequenceOrder());
        statement.bindDouble(21, entity.getAuctionPenaltyAvoidedInr());
      }
    };
    this.__deletionAdapterOfSquareOffEventEntity = new EntityDeletionOrUpdateAdapter<SquareOffEventEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `square_off_events` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SquareOffEventEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final SquareOffEventEntity event,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfSquareOffEventEntity.insertAndReturnId(event);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<SquareOffEventEntity> events,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSquareOffEventEntity.insert(events);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final SquareOffEventEntity event,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfSquareOffEventEntity.handle(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SquareOffEventEntity>> getAllEvents() {
    final String _sql = "SELECT * FROM square_off_events ORDER BY eventTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"square_off_events"}, new Callable<List<SquareOffEventEntity>>() {
      @Override
      @NonNull
      public List<SquareOffEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "actualSquareOffPrice");
          final int _cursorIndexOfDiffSellToSquareOffInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffInr");
          final int _cursorIndexOfDiffSellToSquareOffPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffPercent");
          final int _cursorIndexOfDistanceSquareOffToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcInr");
          final int _cursorIndexOfDistanceSquareOffToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcPercent");
          final int _cursorIndexOfEventTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "eventTimestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final int _cursorIndexOfTriggerReason = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerReason");
          final int _cursorIndexOfVerificationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "verificationStatus");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfSquareOffSequenceOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "squareOffSequenceOrder");
          final int _cursorIndexOfAuctionPenaltyAvoidedInr = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyAvoidedInr");
          final List<SquareOffEventEntity> _result = new ArrayList<SquareOffEventEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SquareOffEventEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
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
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final double _tmpActualSquareOffPrice;
            _tmpActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfActualSquareOffPrice);
            final double _tmpDiffSellToSquareOffInr;
            _tmpDiffSellToSquareOffInr = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffInr);
            final double _tmpDiffSellToSquareOffPercent;
            _tmpDiffSellToSquareOffPercent = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffPercent);
            final double _tmpDistanceSquareOffToUcInr;
            _tmpDistanceSquareOffToUcInr = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcInr);
            final double _tmpDistanceSquareOffToUcPercent;
            _tmpDistanceSquareOffToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcPercent);
            final long _tmpEventTimestamp;
            _tmpEventTimestamp = _cursor.getLong(_cursorIndexOfEventTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            final TriggerReason _tmpTriggerReason;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTriggerReason)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTriggerReason);
            }
            final TriggerReason _tmp_3 = __converters.toTriggerReason(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.TriggerReason', but it was NULL.");
            } else {
              _tmpTriggerReason = _tmp_3;
            }
            final VerificationStatus _tmpVerificationStatus;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfVerificationStatus)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfVerificationStatus);
            }
            final VerificationStatus _tmp_5 = __converters.toVerificationStatus(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.VerificationStatus', but it was NULL.");
            } else {
              _tmpVerificationStatus = _tmp_5;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpSquareOffSequenceOrder;
            _tmpSquareOffSequenceOrder = _cursor.getInt(_cursorIndexOfSquareOffSequenceOrder);
            final double _tmpAuctionPenaltyAvoidedInr;
            _tmpAuctionPenaltyAvoidedInr = _cursor.getDouble(_cursorIndexOfAuctionPenaltyAvoidedInr);
            _item = new SquareOffEventEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpExchange,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpActualSquareOffPrice,_tmpDiffSellToSquareOffInr,_tmpDiffSellToSquareOffPercent,_tmpDistanceSquareOffToUcInr,_tmpDistanceSquareOffToUcPercent,_tmpEventTimestamp,_tmpFormattedDate,_tmpTriggerReason,_tmpVerificationStatus,_tmpDataSource,_tmpNotes,_tmpSquareOffSequenceOrder,_tmpAuctionPenaltyAvoidedInr);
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
  public Object getEventById(final long id,
      final Continuation<? super SquareOffEventEntity> $completion) {
    final String _sql = "SELECT * FROM square_off_events WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SquareOffEventEntity>() {
      @Override
      @Nullable
      public SquareOffEventEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "actualSquareOffPrice");
          final int _cursorIndexOfDiffSellToSquareOffInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffInr");
          final int _cursorIndexOfDiffSellToSquareOffPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffPercent");
          final int _cursorIndexOfDistanceSquareOffToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcInr");
          final int _cursorIndexOfDistanceSquareOffToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcPercent");
          final int _cursorIndexOfEventTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "eventTimestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final int _cursorIndexOfTriggerReason = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerReason");
          final int _cursorIndexOfVerificationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "verificationStatus");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfSquareOffSequenceOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "squareOffSequenceOrder");
          final int _cursorIndexOfAuctionPenaltyAvoidedInr = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyAvoidedInr");
          final SquareOffEventEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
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
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final double _tmpActualSquareOffPrice;
            _tmpActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfActualSquareOffPrice);
            final double _tmpDiffSellToSquareOffInr;
            _tmpDiffSellToSquareOffInr = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffInr);
            final double _tmpDiffSellToSquareOffPercent;
            _tmpDiffSellToSquareOffPercent = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffPercent);
            final double _tmpDistanceSquareOffToUcInr;
            _tmpDistanceSquareOffToUcInr = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcInr);
            final double _tmpDistanceSquareOffToUcPercent;
            _tmpDistanceSquareOffToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcPercent);
            final long _tmpEventTimestamp;
            _tmpEventTimestamp = _cursor.getLong(_cursorIndexOfEventTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            final TriggerReason _tmpTriggerReason;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTriggerReason)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTriggerReason);
            }
            final TriggerReason _tmp_3 = __converters.toTriggerReason(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.TriggerReason', but it was NULL.");
            } else {
              _tmpTriggerReason = _tmp_3;
            }
            final VerificationStatus _tmpVerificationStatus;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfVerificationStatus)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfVerificationStatus);
            }
            final VerificationStatus _tmp_5 = __converters.toVerificationStatus(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.VerificationStatus', but it was NULL.");
            } else {
              _tmpVerificationStatus = _tmp_5;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpSquareOffSequenceOrder;
            _tmpSquareOffSequenceOrder = _cursor.getInt(_cursorIndexOfSquareOffSequenceOrder);
            final double _tmpAuctionPenaltyAvoidedInr;
            _tmpAuctionPenaltyAvoidedInr = _cursor.getDouble(_cursorIndexOfAuctionPenaltyAvoidedInr);
            _result = new SquareOffEventEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpExchange,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpActualSquareOffPrice,_tmpDiffSellToSquareOffInr,_tmpDiffSellToSquareOffPercent,_tmpDistanceSquareOffToUcInr,_tmpDistanceSquareOffToUcPercent,_tmpEventTimestamp,_tmpFormattedDate,_tmpTriggerReason,_tmpVerificationStatus,_tmpDataSource,_tmpNotes,_tmpSquareOffSequenceOrder,_tmpAuctionPenaltyAvoidedInr);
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
  public Flow<List<SquareOffEventEntity>> getEventsByStock(final String symbol) {
    final String _sql = "SELECT * FROM square_off_events WHERE stockSymbol = ? ORDER BY eventTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, symbol);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"square_off_events"}, new Callable<List<SquareOffEventEntity>>() {
      @Override
      @NonNull
      public List<SquareOffEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "actualSquareOffPrice");
          final int _cursorIndexOfDiffSellToSquareOffInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffInr");
          final int _cursorIndexOfDiffSellToSquareOffPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffPercent");
          final int _cursorIndexOfDistanceSquareOffToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcInr");
          final int _cursorIndexOfDistanceSquareOffToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcPercent");
          final int _cursorIndexOfEventTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "eventTimestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final int _cursorIndexOfTriggerReason = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerReason");
          final int _cursorIndexOfVerificationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "verificationStatus");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfSquareOffSequenceOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "squareOffSequenceOrder");
          final int _cursorIndexOfAuctionPenaltyAvoidedInr = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyAvoidedInr");
          final List<SquareOffEventEntity> _result = new ArrayList<SquareOffEventEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SquareOffEventEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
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
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final double _tmpActualSquareOffPrice;
            _tmpActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfActualSquareOffPrice);
            final double _tmpDiffSellToSquareOffInr;
            _tmpDiffSellToSquareOffInr = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffInr);
            final double _tmpDiffSellToSquareOffPercent;
            _tmpDiffSellToSquareOffPercent = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffPercent);
            final double _tmpDistanceSquareOffToUcInr;
            _tmpDistanceSquareOffToUcInr = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcInr);
            final double _tmpDistanceSquareOffToUcPercent;
            _tmpDistanceSquareOffToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcPercent);
            final long _tmpEventTimestamp;
            _tmpEventTimestamp = _cursor.getLong(_cursorIndexOfEventTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            final TriggerReason _tmpTriggerReason;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTriggerReason)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTriggerReason);
            }
            final TriggerReason _tmp_3 = __converters.toTriggerReason(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.TriggerReason', but it was NULL.");
            } else {
              _tmpTriggerReason = _tmp_3;
            }
            final VerificationStatus _tmpVerificationStatus;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfVerificationStatus)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfVerificationStatus);
            }
            final VerificationStatus _tmp_5 = __converters.toVerificationStatus(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.VerificationStatus', but it was NULL.");
            } else {
              _tmpVerificationStatus = _tmp_5;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpSquareOffSequenceOrder;
            _tmpSquareOffSequenceOrder = _cursor.getInt(_cursorIndexOfSquareOffSequenceOrder);
            final double _tmpAuctionPenaltyAvoidedInr;
            _tmpAuctionPenaltyAvoidedInr = _cursor.getDouble(_cursorIndexOfAuctionPenaltyAvoidedInr);
            _item = new SquareOffEventEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpExchange,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpActualSquareOffPrice,_tmpDiffSellToSquareOffInr,_tmpDiffSellToSquareOffPercent,_tmpDistanceSquareOffToUcInr,_tmpDistanceSquareOffToUcPercent,_tmpEventTimestamp,_tmpFormattedDate,_tmpTriggerReason,_tmpVerificationStatus,_tmpDataSource,_tmpNotes,_tmpSquareOffSequenceOrder,_tmpAuctionPenaltyAvoidedInr);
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
  public Flow<List<SquareOffEventEntity>> getEventsByBroker(final String brokerCode) {
    final String _sql = "SELECT * FROM square_off_events WHERE brokerCode = ? ORDER BY eventTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, brokerCode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"square_off_events"}, new Callable<List<SquareOffEventEntity>>() {
      @Override
      @NonNull
      public List<SquareOffEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "actualSquareOffPrice");
          final int _cursorIndexOfDiffSellToSquareOffInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffInr");
          final int _cursorIndexOfDiffSellToSquareOffPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffPercent");
          final int _cursorIndexOfDistanceSquareOffToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcInr");
          final int _cursorIndexOfDistanceSquareOffToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcPercent");
          final int _cursorIndexOfEventTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "eventTimestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final int _cursorIndexOfTriggerReason = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerReason");
          final int _cursorIndexOfVerificationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "verificationStatus");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfSquareOffSequenceOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "squareOffSequenceOrder");
          final int _cursorIndexOfAuctionPenaltyAvoidedInr = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyAvoidedInr");
          final List<SquareOffEventEntity> _result = new ArrayList<SquareOffEventEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SquareOffEventEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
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
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final double _tmpActualSquareOffPrice;
            _tmpActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfActualSquareOffPrice);
            final double _tmpDiffSellToSquareOffInr;
            _tmpDiffSellToSquareOffInr = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffInr);
            final double _tmpDiffSellToSquareOffPercent;
            _tmpDiffSellToSquareOffPercent = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffPercent);
            final double _tmpDistanceSquareOffToUcInr;
            _tmpDistanceSquareOffToUcInr = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcInr);
            final double _tmpDistanceSquareOffToUcPercent;
            _tmpDistanceSquareOffToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcPercent);
            final long _tmpEventTimestamp;
            _tmpEventTimestamp = _cursor.getLong(_cursorIndexOfEventTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            final TriggerReason _tmpTriggerReason;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTriggerReason)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTriggerReason);
            }
            final TriggerReason _tmp_3 = __converters.toTriggerReason(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.TriggerReason', but it was NULL.");
            } else {
              _tmpTriggerReason = _tmp_3;
            }
            final VerificationStatus _tmpVerificationStatus;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfVerificationStatus)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfVerificationStatus);
            }
            final VerificationStatus _tmp_5 = __converters.toVerificationStatus(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.VerificationStatus', but it was NULL.");
            } else {
              _tmpVerificationStatus = _tmp_5;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpSquareOffSequenceOrder;
            _tmpSquareOffSequenceOrder = _cursor.getInt(_cursorIndexOfSquareOffSequenceOrder);
            final double _tmpAuctionPenaltyAvoidedInr;
            _tmpAuctionPenaltyAvoidedInr = _cursor.getDouble(_cursorIndexOfAuctionPenaltyAvoidedInr);
            _item = new SquareOffEventEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpExchange,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpActualSquareOffPrice,_tmpDiffSellToSquareOffInr,_tmpDiffSellToSquareOffPercent,_tmpDistanceSquareOffToUcInr,_tmpDistanceSquareOffToUcPercent,_tmpEventTimestamp,_tmpFormattedDate,_tmpTriggerReason,_tmpVerificationStatus,_tmpDataSource,_tmpNotes,_tmpSquareOffSequenceOrder,_tmpAuctionPenaltyAvoidedInr);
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
  public Flow<List<SquareOffEventEntity>> searchHistoricalEvents(final String stockSymbol,
      final String brokerCode, final TriggerReason triggerReason,
      final VerificationStatus verificationStatus, final boolean sortBySequence,
      final boolean sortByGapDesc) {
    final String _sql = "\n"
            + "        SELECT * FROM square_off_events \n"
            + "        WHERE (? IS NULL OR stockSymbol LIKE '%' || ? || '%')\n"
            + "        AND (? IS NULL OR brokerCode = ?)\n"
            + "        AND (? IS NULL OR triggerReason = ?)\n"
            + "        AND (? IS NULL OR verificationStatus = ?)\n"
            + "        ORDER BY \n"
            + "            CASE WHEN ? = 1 THEN squareOffSequenceOrder END ASC,\n"
            + "            CASE WHEN ? = 1 THEN distanceSquareOffToUcPercent END DESC,\n"
            + "            eventTimestamp DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 10);
    int _argIndex = 1;
    if (stockSymbol == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, stockSymbol);
    }
    _argIndex = 2;
    if (stockSymbol == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, stockSymbol);
    }
    _argIndex = 3;
    if (brokerCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, brokerCode);
    }
    _argIndex = 4;
    if (brokerCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, brokerCode);
    }
    _argIndex = 5;
    final String _tmp = __converters.fromTriggerReason(triggerReason);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    _argIndex = 6;
    final String _tmp_1 = __converters.fromTriggerReason(triggerReason);
    if (_tmp_1 == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp_1);
    }
    _argIndex = 7;
    final String _tmp_2 = __converters.fromVerificationStatus(verificationStatus);
    if (_tmp_2 == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp_2);
    }
    _argIndex = 8;
    final String _tmp_3 = __converters.fromVerificationStatus(verificationStatus);
    if (_tmp_3 == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp_3);
    }
    _argIndex = 9;
    final int _tmp_4 = sortBySequence ? 1 : 0;
    _statement.bindLong(_argIndex, _tmp_4);
    _argIndex = 10;
    final int _tmp_5 = sortByGapDesc ? 1 : 0;
    _statement.bindLong(_argIndex, _tmp_5);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"square_off_events"}, new Callable<List<SquareOffEventEntity>>() {
      @Override
      @NonNull
      public List<SquareOffEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfStockSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "stockSymbol");
          final int _cursorIndexOfStockName = CursorUtil.getColumnIndexOrThrow(_cursor, "stockName");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfExchange = CursorUtil.getColumnIndexOrThrow(_cursor, "exchange");
          final int _cursorIndexOfSellingPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "sellingPrice");
          final int _cursorIndexOfUpperCircuitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "upperCircuitPrice");
          final int _cursorIndexOfActualSquareOffPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "actualSquareOffPrice");
          final int _cursorIndexOfDiffSellToSquareOffInr = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffInr");
          final int _cursorIndexOfDiffSellToSquareOffPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "diffSellToSquareOffPercent");
          final int _cursorIndexOfDistanceSquareOffToUcInr = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcInr");
          final int _cursorIndexOfDistanceSquareOffToUcPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceSquareOffToUcPercent");
          final int _cursorIndexOfEventTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "eventTimestamp");
          final int _cursorIndexOfFormattedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedDate");
          final int _cursorIndexOfTriggerReason = CursorUtil.getColumnIndexOrThrow(_cursor, "triggerReason");
          final int _cursorIndexOfVerificationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "verificationStatus");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfSquareOffSequenceOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "squareOffSequenceOrder");
          final int _cursorIndexOfAuctionPenaltyAvoidedInr = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyAvoidedInr");
          final List<SquareOffEventEntity> _result = new ArrayList<SquareOffEventEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SquareOffEventEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpStockSymbol;
            _tmpStockSymbol = _cursor.getString(_cursorIndexOfStockSymbol);
            final String _tmpStockName;
            _tmpStockName = _cursor.getString(_cursorIndexOfStockName);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            final Exchange _tmpExchange;
            final String _tmp_6;
            if (_cursor.isNull(_cursorIndexOfExchange)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getString(_cursorIndexOfExchange);
            }
            final Exchange _tmp_7 = __converters.toExchange(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.Exchange', but it was NULL.");
            } else {
              _tmpExchange = _tmp_7;
            }
            final double _tmpSellingPrice;
            _tmpSellingPrice = _cursor.getDouble(_cursorIndexOfSellingPrice);
            final double _tmpUpperCircuitPrice;
            _tmpUpperCircuitPrice = _cursor.getDouble(_cursorIndexOfUpperCircuitPrice);
            final double _tmpActualSquareOffPrice;
            _tmpActualSquareOffPrice = _cursor.getDouble(_cursorIndexOfActualSquareOffPrice);
            final double _tmpDiffSellToSquareOffInr;
            _tmpDiffSellToSquareOffInr = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffInr);
            final double _tmpDiffSellToSquareOffPercent;
            _tmpDiffSellToSquareOffPercent = _cursor.getDouble(_cursorIndexOfDiffSellToSquareOffPercent);
            final double _tmpDistanceSquareOffToUcInr;
            _tmpDistanceSquareOffToUcInr = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcInr);
            final double _tmpDistanceSquareOffToUcPercent;
            _tmpDistanceSquareOffToUcPercent = _cursor.getDouble(_cursorIndexOfDistanceSquareOffToUcPercent);
            final long _tmpEventTimestamp;
            _tmpEventTimestamp = _cursor.getLong(_cursorIndexOfEventTimestamp);
            final String _tmpFormattedDate;
            _tmpFormattedDate = _cursor.getString(_cursorIndexOfFormattedDate);
            final TriggerReason _tmpTriggerReason;
            final String _tmp_8;
            if (_cursor.isNull(_cursorIndexOfTriggerReason)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getString(_cursorIndexOfTriggerReason);
            }
            final TriggerReason _tmp_9 = __converters.toTriggerReason(_tmp_8);
            if (_tmp_9 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.TriggerReason', but it was NULL.");
            } else {
              _tmpTriggerReason = _tmp_9;
            }
            final VerificationStatus _tmpVerificationStatus;
            final String _tmp_10;
            if (_cursor.isNull(_cursorIndexOfVerificationStatus)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getString(_cursorIndexOfVerificationStatus);
            }
            final VerificationStatus _tmp_11 = __converters.toVerificationStatus(_tmp_10);
            if (_tmp_11 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.VerificationStatus', but it was NULL.");
            } else {
              _tmpVerificationStatus = _tmp_11;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpSquareOffSequenceOrder;
            _tmpSquareOffSequenceOrder = _cursor.getInt(_cursorIndexOfSquareOffSequenceOrder);
            final double _tmpAuctionPenaltyAvoidedInr;
            _tmpAuctionPenaltyAvoidedInr = _cursor.getDouble(_cursorIndexOfAuctionPenaltyAvoidedInr);
            _item = new SquareOffEventEntity(_tmpId,_tmpStockSymbol,_tmpStockName,_tmpBrokerCode,_tmpBrokerName,_tmpExchange,_tmpSellingPrice,_tmpUpperCircuitPrice,_tmpActualSquareOffPrice,_tmpDiffSellToSquareOffInr,_tmpDiffSellToSquareOffPercent,_tmpDistanceSquareOffToUcInr,_tmpDistanceSquareOffToUcPercent,_tmpEventTimestamp,_tmpFormattedDate,_tmpTriggerReason,_tmpVerificationStatus,_tmpDataSource,_tmpNotes,_tmpSquareOffSequenceOrder,_tmpAuctionPenaltyAvoidedInr);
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
  public Object getEventCountForBroker(final String brokerCode,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM square_off_events WHERE brokerCode = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, brokerCode);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
