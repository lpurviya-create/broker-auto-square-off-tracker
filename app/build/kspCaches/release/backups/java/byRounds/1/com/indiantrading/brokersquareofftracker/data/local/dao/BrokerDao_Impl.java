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
import com.indiantrading.brokersquareofftracker.data.model.BrokerEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class BrokerDao_Impl implements BrokerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BrokerEntity> __insertionAdapterOfBrokerEntity;

  private final EntityDeletionOrUpdateAdapter<BrokerEntity> __updateAdapterOfBrokerEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateIncidentCount;

  public BrokerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBrokerEntity = new EntityInsertionAdapter<BrokerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `brokers` (`code`,`displayName`,`shortName`,`brandColorHex`,`equityCutoffTime`,`fnoCutoffTime`,`autoSquareOffFeeInr`,`autoSquareOffGstPercent`,`circuitBufferPercentage`,`bufferDescription`,`mtmLossWarningPercent`,`mtmLossLiquidationPercent`,`shortSellingRestrictedBands`,`auctionPenaltyPolicy`,`rmsAutoCallRule`,`officialPolicyUrl`,`verifiedIncidentsCount`,`isVerifiedBroker`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BrokerEntity entity) {
        statement.bindString(1, entity.getCode());
        statement.bindString(2, entity.getDisplayName());
        statement.bindString(3, entity.getShortName());
        statement.bindString(4, entity.getBrandColorHex());
        statement.bindString(5, entity.getEquityCutoffTime());
        statement.bindString(6, entity.getFnoCutoffTime());
        statement.bindDouble(7, entity.getAutoSquareOffFeeInr());
        statement.bindDouble(8, entity.getAutoSquareOffGstPercent());
        statement.bindDouble(9, entity.getCircuitBufferPercentage());
        statement.bindString(10, entity.getBufferDescription());
        statement.bindDouble(11, entity.getMtmLossWarningPercent());
        statement.bindDouble(12, entity.getMtmLossLiquidationPercent());
        statement.bindString(13, entity.getShortSellingRestrictedBands());
        statement.bindString(14, entity.getAuctionPenaltyPolicy());
        statement.bindString(15, entity.getRmsAutoCallRule());
        statement.bindString(16, entity.getOfficialPolicyUrl());
        statement.bindLong(17, entity.getVerifiedIncidentsCount());
        final int _tmp = entity.isVerifiedBroker() ? 1 : 0;
        statement.bindLong(18, _tmp);
      }
    };
    this.__updateAdapterOfBrokerEntity = new EntityDeletionOrUpdateAdapter<BrokerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `brokers` SET `code` = ?,`displayName` = ?,`shortName` = ?,`brandColorHex` = ?,`equityCutoffTime` = ?,`fnoCutoffTime` = ?,`autoSquareOffFeeInr` = ?,`autoSquareOffGstPercent` = ?,`circuitBufferPercentage` = ?,`bufferDescription` = ?,`mtmLossWarningPercent` = ?,`mtmLossLiquidationPercent` = ?,`shortSellingRestrictedBands` = ?,`auctionPenaltyPolicy` = ?,`rmsAutoCallRule` = ?,`officialPolicyUrl` = ?,`verifiedIncidentsCount` = ?,`isVerifiedBroker` = ? WHERE `code` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BrokerEntity entity) {
        statement.bindString(1, entity.getCode());
        statement.bindString(2, entity.getDisplayName());
        statement.bindString(3, entity.getShortName());
        statement.bindString(4, entity.getBrandColorHex());
        statement.bindString(5, entity.getEquityCutoffTime());
        statement.bindString(6, entity.getFnoCutoffTime());
        statement.bindDouble(7, entity.getAutoSquareOffFeeInr());
        statement.bindDouble(8, entity.getAutoSquareOffGstPercent());
        statement.bindDouble(9, entity.getCircuitBufferPercentage());
        statement.bindString(10, entity.getBufferDescription());
        statement.bindDouble(11, entity.getMtmLossWarningPercent());
        statement.bindDouble(12, entity.getMtmLossLiquidationPercent());
        statement.bindString(13, entity.getShortSellingRestrictedBands());
        statement.bindString(14, entity.getAuctionPenaltyPolicy());
        statement.bindString(15, entity.getRmsAutoCallRule());
        statement.bindString(16, entity.getOfficialPolicyUrl());
        statement.bindLong(17, entity.getVerifiedIncidentsCount());
        final int _tmp = entity.isVerifiedBroker() ? 1 : 0;
        statement.bindLong(18, _tmp);
        statement.bindString(19, entity.getCode());
      }
    };
    this.__preparedStmtOfUpdateIncidentCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE brokers SET verifiedIncidentsCount = ? WHERE code = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<BrokerEntity> brokers,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBrokerEntity.insert(brokers);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final BrokerEntity broker, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBrokerEntity.insert(broker);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final BrokerEntity broker, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfBrokerEntity.handle(broker);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateIncidentCount(final String code, final int count,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateIncidentCount.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, count);
        _argIndex = 2;
        _stmt.bindString(_argIndex, code);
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
          __preparedStmtOfUpdateIncidentCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<BrokerEntity>> getAllBrokers() {
    final String _sql = "SELECT * FROM brokers ORDER BY displayName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"brokers"}, new Callable<List<BrokerEntity>>() {
      @Override
      @NonNull
      public List<BrokerEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfShortName = CursorUtil.getColumnIndexOrThrow(_cursor, "shortName");
          final int _cursorIndexOfBrandColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "brandColorHex");
          final int _cursorIndexOfEquityCutoffTime = CursorUtil.getColumnIndexOrThrow(_cursor, "equityCutoffTime");
          final int _cursorIndexOfFnoCutoffTime = CursorUtil.getColumnIndexOrThrow(_cursor, "fnoCutoffTime");
          final int _cursorIndexOfAutoSquareOffFeeInr = CursorUtil.getColumnIndexOrThrow(_cursor, "autoSquareOffFeeInr");
          final int _cursorIndexOfAutoSquareOffGstPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "autoSquareOffGstPercent");
          final int _cursorIndexOfCircuitBufferPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBufferPercentage");
          final int _cursorIndexOfBufferDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "bufferDescription");
          final int _cursorIndexOfMtmLossWarningPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "mtmLossWarningPercent");
          final int _cursorIndexOfMtmLossLiquidationPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "mtmLossLiquidationPercent");
          final int _cursorIndexOfShortSellingRestrictedBands = CursorUtil.getColumnIndexOrThrow(_cursor, "shortSellingRestrictedBands");
          final int _cursorIndexOfAuctionPenaltyPolicy = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyPolicy");
          final int _cursorIndexOfRmsAutoCallRule = CursorUtil.getColumnIndexOrThrow(_cursor, "rmsAutoCallRule");
          final int _cursorIndexOfOfficialPolicyUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "officialPolicyUrl");
          final int _cursorIndexOfVerifiedIncidentsCount = CursorUtil.getColumnIndexOrThrow(_cursor, "verifiedIncidentsCount");
          final int _cursorIndexOfIsVerifiedBroker = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerifiedBroker");
          final List<BrokerEntity> _result = new ArrayList<BrokerEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BrokerEntity _item;
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpDisplayName;
            _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            final String _tmpShortName;
            _tmpShortName = _cursor.getString(_cursorIndexOfShortName);
            final String _tmpBrandColorHex;
            _tmpBrandColorHex = _cursor.getString(_cursorIndexOfBrandColorHex);
            final String _tmpEquityCutoffTime;
            _tmpEquityCutoffTime = _cursor.getString(_cursorIndexOfEquityCutoffTime);
            final String _tmpFnoCutoffTime;
            _tmpFnoCutoffTime = _cursor.getString(_cursorIndexOfFnoCutoffTime);
            final double _tmpAutoSquareOffFeeInr;
            _tmpAutoSquareOffFeeInr = _cursor.getDouble(_cursorIndexOfAutoSquareOffFeeInr);
            final double _tmpAutoSquareOffGstPercent;
            _tmpAutoSquareOffGstPercent = _cursor.getDouble(_cursorIndexOfAutoSquareOffGstPercent);
            final double _tmpCircuitBufferPercentage;
            _tmpCircuitBufferPercentage = _cursor.getDouble(_cursorIndexOfCircuitBufferPercentage);
            final String _tmpBufferDescription;
            _tmpBufferDescription = _cursor.getString(_cursorIndexOfBufferDescription);
            final double _tmpMtmLossWarningPercent;
            _tmpMtmLossWarningPercent = _cursor.getDouble(_cursorIndexOfMtmLossWarningPercent);
            final double _tmpMtmLossLiquidationPercent;
            _tmpMtmLossLiquidationPercent = _cursor.getDouble(_cursorIndexOfMtmLossLiquidationPercent);
            final String _tmpShortSellingRestrictedBands;
            _tmpShortSellingRestrictedBands = _cursor.getString(_cursorIndexOfShortSellingRestrictedBands);
            final String _tmpAuctionPenaltyPolicy;
            _tmpAuctionPenaltyPolicy = _cursor.getString(_cursorIndexOfAuctionPenaltyPolicy);
            final String _tmpRmsAutoCallRule;
            _tmpRmsAutoCallRule = _cursor.getString(_cursorIndexOfRmsAutoCallRule);
            final String _tmpOfficialPolicyUrl;
            _tmpOfficialPolicyUrl = _cursor.getString(_cursorIndexOfOfficialPolicyUrl);
            final int _tmpVerifiedIncidentsCount;
            _tmpVerifiedIncidentsCount = _cursor.getInt(_cursorIndexOfVerifiedIncidentsCount);
            final boolean _tmpIsVerifiedBroker;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerifiedBroker);
            _tmpIsVerifiedBroker = _tmp != 0;
            _item = new BrokerEntity(_tmpCode,_tmpDisplayName,_tmpShortName,_tmpBrandColorHex,_tmpEquityCutoffTime,_tmpFnoCutoffTime,_tmpAutoSquareOffFeeInr,_tmpAutoSquareOffGstPercent,_tmpCircuitBufferPercentage,_tmpBufferDescription,_tmpMtmLossWarningPercent,_tmpMtmLossLiquidationPercent,_tmpShortSellingRestrictedBands,_tmpAuctionPenaltyPolicy,_tmpRmsAutoCallRule,_tmpOfficialPolicyUrl,_tmpVerifiedIncidentsCount,_tmpIsVerifiedBroker);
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
  public Object getBrokerByCode(final String code,
      final Continuation<? super BrokerEntity> $completion) {
    final String _sql = "SELECT * FROM brokers WHERE code = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, code);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<BrokerEntity>() {
      @Override
      @Nullable
      public BrokerEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfShortName = CursorUtil.getColumnIndexOrThrow(_cursor, "shortName");
          final int _cursorIndexOfBrandColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "brandColorHex");
          final int _cursorIndexOfEquityCutoffTime = CursorUtil.getColumnIndexOrThrow(_cursor, "equityCutoffTime");
          final int _cursorIndexOfFnoCutoffTime = CursorUtil.getColumnIndexOrThrow(_cursor, "fnoCutoffTime");
          final int _cursorIndexOfAutoSquareOffFeeInr = CursorUtil.getColumnIndexOrThrow(_cursor, "autoSquareOffFeeInr");
          final int _cursorIndexOfAutoSquareOffGstPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "autoSquareOffGstPercent");
          final int _cursorIndexOfCircuitBufferPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBufferPercentage");
          final int _cursorIndexOfBufferDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "bufferDescription");
          final int _cursorIndexOfMtmLossWarningPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "mtmLossWarningPercent");
          final int _cursorIndexOfMtmLossLiquidationPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "mtmLossLiquidationPercent");
          final int _cursorIndexOfShortSellingRestrictedBands = CursorUtil.getColumnIndexOrThrow(_cursor, "shortSellingRestrictedBands");
          final int _cursorIndexOfAuctionPenaltyPolicy = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyPolicy");
          final int _cursorIndexOfRmsAutoCallRule = CursorUtil.getColumnIndexOrThrow(_cursor, "rmsAutoCallRule");
          final int _cursorIndexOfOfficialPolicyUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "officialPolicyUrl");
          final int _cursorIndexOfVerifiedIncidentsCount = CursorUtil.getColumnIndexOrThrow(_cursor, "verifiedIncidentsCount");
          final int _cursorIndexOfIsVerifiedBroker = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerifiedBroker");
          final BrokerEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpDisplayName;
            _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            final String _tmpShortName;
            _tmpShortName = _cursor.getString(_cursorIndexOfShortName);
            final String _tmpBrandColorHex;
            _tmpBrandColorHex = _cursor.getString(_cursorIndexOfBrandColorHex);
            final String _tmpEquityCutoffTime;
            _tmpEquityCutoffTime = _cursor.getString(_cursorIndexOfEquityCutoffTime);
            final String _tmpFnoCutoffTime;
            _tmpFnoCutoffTime = _cursor.getString(_cursorIndexOfFnoCutoffTime);
            final double _tmpAutoSquareOffFeeInr;
            _tmpAutoSquareOffFeeInr = _cursor.getDouble(_cursorIndexOfAutoSquareOffFeeInr);
            final double _tmpAutoSquareOffGstPercent;
            _tmpAutoSquareOffGstPercent = _cursor.getDouble(_cursorIndexOfAutoSquareOffGstPercent);
            final double _tmpCircuitBufferPercentage;
            _tmpCircuitBufferPercentage = _cursor.getDouble(_cursorIndexOfCircuitBufferPercentage);
            final String _tmpBufferDescription;
            _tmpBufferDescription = _cursor.getString(_cursorIndexOfBufferDescription);
            final double _tmpMtmLossWarningPercent;
            _tmpMtmLossWarningPercent = _cursor.getDouble(_cursorIndexOfMtmLossWarningPercent);
            final double _tmpMtmLossLiquidationPercent;
            _tmpMtmLossLiquidationPercent = _cursor.getDouble(_cursorIndexOfMtmLossLiquidationPercent);
            final String _tmpShortSellingRestrictedBands;
            _tmpShortSellingRestrictedBands = _cursor.getString(_cursorIndexOfShortSellingRestrictedBands);
            final String _tmpAuctionPenaltyPolicy;
            _tmpAuctionPenaltyPolicy = _cursor.getString(_cursorIndexOfAuctionPenaltyPolicy);
            final String _tmpRmsAutoCallRule;
            _tmpRmsAutoCallRule = _cursor.getString(_cursorIndexOfRmsAutoCallRule);
            final String _tmpOfficialPolicyUrl;
            _tmpOfficialPolicyUrl = _cursor.getString(_cursorIndexOfOfficialPolicyUrl);
            final int _tmpVerifiedIncidentsCount;
            _tmpVerifiedIncidentsCount = _cursor.getInt(_cursorIndexOfVerifiedIncidentsCount);
            final boolean _tmpIsVerifiedBroker;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerifiedBroker);
            _tmpIsVerifiedBroker = _tmp != 0;
            _result = new BrokerEntity(_tmpCode,_tmpDisplayName,_tmpShortName,_tmpBrandColorHex,_tmpEquityCutoffTime,_tmpFnoCutoffTime,_tmpAutoSquareOffFeeInr,_tmpAutoSquareOffGstPercent,_tmpCircuitBufferPercentage,_tmpBufferDescription,_tmpMtmLossWarningPercent,_tmpMtmLossLiquidationPercent,_tmpShortSellingRestrictedBands,_tmpAuctionPenaltyPolicy,_tmpRmsAutoCallRule,_tmpOfficialPolicyUrl,_tmpVerifiedIncidentsCount,_tmpIsVerifiedBroker);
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
  public Flow<BrokerEntity> observeBrokerByCode(final String code) {
    final String _sql = "SELECT * FROM brokers WHERE code = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, code);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"brokers"}, new Callable<BrokerEntity>() {
      @Override
      @Nullable
      public BrokerEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfShortName = CursorUtil.getColumnIndexOrThrow(_cursor, "shortName");
          final int _cursorIndexOfBrandColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "brandColorHex");
          final int _cursorIndexOfEquityCutoffTime = CursorUtil.getColumnIndexOrThrow(_cursor, "equityCutoffTime");
          final int _cursorIndexOfFnoCutoffTime = CursorUtil.getColumnIndexOrThrow(_cursor, "fnoCutoffTime");
          final int _cursorIndexOfAutoSquareOffFeeInr = CursorUtil.getColumnIndexOrThrow(_cursor, "autoSquareOffFeeInr");
          final int _cursorIndexOfAutoSquareOffGstPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "autoSquareOffGstPercent");
          final int _cursorIndexOfCircuitBufferPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "circuitBufferPercentage");
          final int _cursorIndexOfBufferDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "bufferDescription");
          final int _cursorIndexOfMtmLossWarningPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "mtmLossWarningPercent");
          final int _cursorIndexOfMtmLossLiquidationPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "mtmLossLiquidationPercent");
          final int _cursorIndexOfShortSellingRestrictedBands = CursorUtil.getColumnIndexOrThrow(_cursor, "shortSellingRestrictedBands");
          final int _cursorIndexOfAuctionPenaltyPolicy = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyPolicy");
          final int _cursorIndexOfRmsAutoCallRule = CursorUtil.getColumnIndexOrThrow(_cursor, "rmsAutoCallRule");
          final int _cursorIndexOfOfficialPolicyUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "officialPolicyUrl");
          final int _cursorIndexOfVerifiedIncidentsCount = CursorUtil.getColumnIndexOrThrow(_cursor, "verifiedIncidentsCount");
          final int _cursorIndexOfIsVerifiedBroker = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerifiedBroker");
          final BrokerEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpDisplayName;
            _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            final String _tmpShortName;
            _tmpShortName = _cursor.getString(_cursorIndexOfShortName);
            final String _tmpBrandColorHex;
            _tmpBrandColorHex = _cursor.getString(_cursorIndexOfBrandColorHex);
            final String _tmpEquityCutoffTime;
            _tmpEquityCutoffTime = _cursor.getString(_cursorIndexOfEquityCutoffTime);
            final String _tmpFnoCutoffTime;
            _tmpFnoCutoffTime = _cursor.getString(_cursorIndexOfFnoCutoffTime);
            final double _tmpAutoSquareOffFeeInr;
            _tmpAutoSquareOffFeeInr = _cursor.getDouble(_cursorIndexOfAutoSquareOffFeeInr);
            final double _tmpAutoSquareOffGstPercent;
            _tmpAutoSquareOffGstPercent = _cursor.getDouble(_cursorIndexOfAutoSquareOffGstPercent);
            final double _tmpCircuitBufferPercentage;
            _tmpCircuitBufferPercentage = _cursor.getDouble(_cursorIndexOfCircuitBufferPercentage);
            final String _tmpBufferDescription;
            _tmpBufferDescription = _cursor.getString(_cursorIndexOfBufferDescription);
            final double _tmpMtmLossWarningPercent;
            _tmpMtmLossWarningPercent = _cursor.getDouble(_cursorIndexOfMtmLossWarningPercent);
            final double _tmpMtmLossLiquidationPercent;
            _tmpMtmLossLiquidationPercent = _cursor.getDouble(_cursorIndexOfMtmLossLiquidationPercent);
            final String _tmpShortSellingRestrictedBands;
            _tmpShortSellingRestrictedBands = _cursor.getString(_cursorIndexOfShortSellingRestrictedBands);
            final String _tmpAuctionPenaltyPolicy;
            _tmpAuctionPenaltyPolicy = _cursor.getString(_cursorIndexOfAuctionPenaltyPolicy);
            final String _tmpRmsAutoCallRule;
            _tmpRmsAutoCallRule = _cursor.getString(_cursorIndexOfRmsAutoCallRule);
            final String _tmpOfficialPolicyUrl;
            _tmpOfficialPolicyUrl = _cursor.getString(_cursorIndexOfOfficialPolicyUrl);
            final int _tmpVerifiedIncidentsCount;
            _tmpVerifiedIncidentsCount = _cursor.getInt(_cursorIndexOfVerifiedIncidentsCount);
            final boolean _tmpIsVerifiedBroker;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerifiedBroker);
            _tmpIsVerifiedBroker = _tmp != 0;
            _result = new BrokerEntity(_tmpCode,_tmpDisplayName,_tmpShortName,_tmpBrandColorHex,_tmpEquityCutoffTime,_tmpFnoCutoffTime,_tmpAutoSquareOffFeeInr,_tmpAutoSquareOffGstPercent,_tmpCircuitBufferPercentage,_tmpBufferDescription,_tmpMtmLossWarningPercent,_tmpMtmLossLiquidationPercent,_tmpShortSellingRestrictedBands,_tmpAuctionPenaltyPolicy,_tmpRmsAutoCallRule,_tmpOfficialPolicyUrl,_tmpVerifiedIncidentsCount,_tmpIsVerifiedBroker);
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
