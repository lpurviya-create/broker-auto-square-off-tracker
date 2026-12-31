package com.indiantrading.brokersquareofftracker.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.indiantrading.brokersquareofftracker.data.local.Converters;
import com.indiantrading.brokersquareofftracker.data.model.PolicyCategory;
import com.indiantrading.brokersquareofftracker.data.model.RmsPolicyEntity;
import java.lang.Class;
import java.lang.Double;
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
public final class RmsPolicyDao_Impl implements RmsPolicyDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RmsPolicyEntity> __insertionAdapterOfRmsPolicyEntity;

  private final Converters __converters = new Converters();

  public RmsPolicyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRmsPolicyEntity = new EntityInsertionAdapter<RmsPolicyEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `rms_policies` (`id`,`brokerCode`,`brokerName`,`category`,`title`,`summary`,`detailedRule`,`numericBufferPercent`,`cutoffTimeString`,`isAutomatedAlgo`,`auctionPenaltyWarning`,`lastAuditedDate`,`officialReferenceUrl`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RmsPolicyEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getBrokerCode());
        statement.bindString(3, entity.getBrokerName());
        final String _tmp = __converters.fromPolicyCategory(entity.getCategory());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, _tmp);
        }
        statement.bindString(5, entity.getTitle());
        statement.bindString(6, entity.getSummary());
        statement.bindString(7, entity.getDetailedRule());
        if (entity.getNumericBufferPercent() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getNumericBufferPercent());
        }
        if (entity.getCutoffTimeString() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCutoffTimeString());
        }
        final int _tmp_1 = entity.isAutomatedAlgo() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindString(11, entity.getAuctionPenaltyWarning());
        statement.bindString(12, entity.getLastAuditedDate());
        statement.bindString(13, entity.getOfficialReferenceUrl());
      }
    };
  }

  @Override
  public Object insertAll(final List<RmsPolicyEntity> policies,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRmsPolicyEntity.insert(policies);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final RmsPolicyEntity policy, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRmsPolicyEntity.insert(policy);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RmsPolicyEntity>> getAllPolicies() {
    final String _sql = "SELECT * FROM rms_policies ORDER BY brokerName ASC, category ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rms_policies"}, new Callable<List<RmsPolicyEntity>>() {
      @Override
      @NonNull
      public List<RmsPolicyEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "summary");
          final int _cursorIndexOfDetailedRule = CursorUtil.getColumnIndexOrThrow(_cursor, "detailedRule");
          final int _cursorIndexOfNumericBufferPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "numericBufferPercent");
          final int _cursorIndexOfCutoffTimeString = CursorUtil.getColumnIndexOrThrow(_cursor, "cutoffTimeString");
          final int _cursorIndexOfIsAutomatedAlgo = CursorUtil.getColumnIndexOrThrow(_cursor, "isAutomatedAlgo");
          final int _cursorIndexOfAuctionPenaltyWarning = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyWarning");
          final int _cursorIndexOfLastAuditedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuditedDate");
          final int _cursorIndexOfOfficialReferenceUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "officialReferenceUrl");
          final List<RmsPolicyEntity> _result = new ArrayList<RmsPolicyEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RmsPolicyEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            final PolicyCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            final PolicyCategory _tmp_1 = __converters.toPolicyCategory(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.PolicyCategory', but it was NULL.");
            } else {
              _tmpCategory = _tmp_1;
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpSummary;
            _tmpSummary = _cursor.getString(_cursorIndexOfSummary);
            final String _tmpDetailedRule;
            _tmpDetailedRule = _cursor.getString(_cursorIndexOfDetailedRule);
            final Double _tmpNumericBufferPercent;
            if (_cursor.isNull(_cursorIndexOfNumericBufferPercent)) {
              _tmpNumericBufferPercent = null;
            } else {
              _tmpNumericBufferPercent = _cursor.getDouble(_cursorIndexOfNumericBufferPercent);
            }
            final String _tmpCutoffTimeString;
            if (_cursor.isNull(_cursorIndexOfCutoffTimeString)) {
              _tmpCutoffTimeString = null;
            } else {
              _tmpCutoffTimeString = _cursor.getString(_cursorIndexOfCutoffTimeString);
            }
            final boolean _tmpIsAutomatedAlgo;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsAutomatedAlgo);
            _tmpIsAutomatedAlgo = _tmp_2 != 0;
            final String _tmpAuctionPenaltyWarning;
            _tmpAuctionPenaltyWarning = _cursor.getString(_cursorIndexOfAuctionPenaltyWarning);
            final String _tmpLastAuditedDate;
            _tmpLastAuditedDate = _cursor.getString(_cursorIndexOfLastAuditedDate);
            final String _tmpOfficialReferenceUrl;
            _tmpOfficialReferenceUrl = _cursor.getString(_cursorIndexOfOfficialReferenceUrl);
            _item = new RmsPolicyEntity(_tmpId,_tmpBrokerCode,_tmpBrokerName,_tmpCategory,_tmpTitle,_tmpSummary,_tmpDetailedRule,_tmpNumericBufferPercent,_tmpCutoffTimeString,_tmpIsAutomatedAlgo,_tmpAuctionPenaltyWarning,_tmpLastAuditedDate,_tmpOfficialReferenceUrl);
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
  public Flow<List<RmsPolicyEntity>> getPoliciesForBroker(final String brokerCode) {
    final String _sql = "SELECT * FROM rms_policies WHERE brokerCode = ? ORDER BY category ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, brokerCode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rms_policies"}, new Callable<List<RmsPolicyEntity>>() {
      @Override
      @NonNull
      public List<RmsPolicyEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "summary");
          final int _cursorIndexOfDetailedRule = CursorUtil.getColumnIndexOrThrow(_cursor, "detailedRule");
          final int _cursorIndexOfNumericBufferPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "numericBufferPercent");
          final int _cursorIndexOfCutoffTimeString = CursorUtil.getColumnIndexOrThrow(_cursor, "cutoffTimeString");
          final int _cursorIndexOfIsAutomatedAlgo = CursorUtil.getColumnIndexOrThrow(_cursor, "isAutomatedAlgo");
          final int _cursorIndexOfAuctionPenaltyWarning = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyWarning");
          final int _cursorIndexOfLastAuditedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuditedDate");
          final int _cursorIndexOfOfficialReferenceUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "officialReferenceUrl");
          final List<RmsPolicyEntity> _result = new ArrayList<RmsPolicyEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RmsPolicyEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            final PolicyCategory _tmpCategory;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfCategory);
            }
            final PolicyCategory _tmp_1 = __converters.toPolicyCategory(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.PolicyCategory', but it was NULL.");
            } else {
              _tmpCategory = _tmp_1;
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpSummary;
            _tmpSummary = _cursor.getString(_cursorIndexOfSummary);
            final String _tmpDetailedRule;
            _tmpDetailedRule = _cursor.getString(_cursorIndexOfDetailedRule);
            final Double _tmpNumericBufferPercent;
            if (_cursor.isNull(_cursorIndexOfNumericBufferPercent)) {
              _tmpNumericBufferPercent = null;
            } else {
              _tmpNumericBufferPercent = _cursor.getDouble(_cursorIndexOfNumericBufferPercent);
            }
            final String _tmpCutoffTimeString;
            if (_cursor.isNull(_cursorIndexOfCutoffTimeString)) {
              _tmpCutoffTimeString = null;
            } else {
              _tmpCutoffTimeString = _cursor.getString(_cursorIndexOfCutoffTimeString);
            }
            final boolean _tmpIsAutomatedAlgo;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsAutomatedAlgo);
            _tmpIsAutomatedAlgo = _tmp_2 != 0;
            final String _tmpAuctionPenaltyWarning;
            _tmpAuctionPenaltyWarning = _cursor.getString(_cursorIndexOfAuctionPenaltyWarning);
            final String _tmpLastAuditedDate;
            _tmpLastAuditedDate = _cursor.getString(_cursorIndexOfLastAuditedDate);
            final String _tmpOfficialReferenceUrl;
            _tmpOfficialReferenceUrl = _cursor.getString(_cursorIndexOfOfficialReferenceUrl);
            _item = new RmsPolicyEntity(_tmpId,_tmpBrokerCode,_tmpBrokerName,_tmpCategory,_tmpTitle,_tmpSummary,_tmpDetailedRule,_tmpNumericBufferPercent,_tmpCutoffTimeString,_tmpIsAutomatedAlgo,_tmpAuctionPenaltyWarning,_tmpLastAuditedDate,_tmpOfficialReferenceUrl);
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
  public Flow<List<RmsPolicyEntity>> getPoliciesByCategory(final PolicyCategory category) {
    final String _sql = "SELECT * FROM rms_policies WHERE category = ? ORDER BY brokerName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final String _tmp = __converters.fromPolicyCategory(category);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rms_policies"}, new Callable<List<RmsPolicyEntity>>() {
      @Override
      @NonNull
      public List<RmsPolicyEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrokerCode = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerCode");
          final int _cursorIndexOfBrokerName = CursorUtil.getColumnIndexOrThrow(_cursor, "brokerName");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "summary");
          final int _cursorIndexOfDetailedRule = CursorUtil.getColumnIndexOrThrow(_cursor, "detailedRule");
          final int _cursorIndexOfNumericBufferPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "numericBufferPercent");
          final int _cursorIndexOfCutoffTimeString = CursorUtil.getColumnIndexOrThrow(_cursor, "cutoffTimeString");
          final int _cursorIndexOfIsAutomatedAlgo = CursorUtil.getColumnIndexOrThrow(_cursor, "isAutomatedAlgo");
          final int _cursorIndexOfAuctionPenaltyWarning = CursorUtil.getColumnIndexOrThrow(_cursor, "auctionPenaltyWarning");
          final int _cursorIndexOfLastAuditedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuditedDate");
          final int _cursorIndexOfOfficialReferenceUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "officialReferenceUrl");
          final List<RmsPolicyEntity> _result = new ArrayList<RmsPolicyEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RmsPolicyEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpBrokerCode;
            _tmpBrokerCode = _cursor.getString(_cursorIndexOfBrokerCode);
            final String _tmpBrokerName;
            _tmpBrokerName = _cursor.getString(_cursorIndexOfBrokerName);
            final PolicyCategory _tmpCategory;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfCategory);
            }
            final PolicyCategory _tmp_2 = __converters.toPolicyCategory(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.indiantrading.brokersquareofftracker.data.model.PolicyCategory', but it was NULL.");
            } else {
              _tmpCategory = _tmp_2;
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpSummary;
            _tmpSummary = _cursor.getString(_cursorIndexOfSummary);
            final String _tmpDetailedRule;
            _tmpDetailedRule = _cursor.getString(_cursorIndexOfDetailedRule);
            final Double _tmpNumericBufferPercent;
            if (_cursor.isNull(_cursorIndexOfNumericBufferPercent)) {
              _tmpNumericBufferPercent = null;
            } else {
              _tmpNumericBufferPercent = _cursor.getDouble(_cursorIndexOfNumericBufferPercent);
            }
            final String _tmpCutoffTimeString;
            if (_cursor.isNull(_cursorIndexOfCutoffTimeString)) {
              _tmpCutoffTimeString = null;
            } else {
              _tmpCutoffTimeString = _cursor.getString(_cursorIndexOfCutoffTimeString);
            }
            final boolean _tmpIsAutomatedAlgo;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsAutomatedAlgo);
            _tmpIsAutomatedAlgo = _tmp_3 != 0;
            final String _tmpAuctionPenaltyWarning;
            _tmpAuctionPenaltyWarning = _cursor.getString(_cursorIndexOfAuctionPenaltyWarning);
            final String _tmpLastAuditedDate;
            _tmpLastAuditedDate = _cursor.getString(_cursorIndexOfLastAuditedDate);
            final String _tmpOfficialReferenceUrl;
            _tmpOfficialReferenceUrl = _cursor.getString(_cursorIndexOfOfficialReferenceUrl);
            _item = new RmsPolicyEntity(_tmpId,_tmpBrokerCode,_tmpBrokerName,_tmpCategory,_tmpTitle,_tmpSummary,_tmpDetailedRule,_tmpNumericBufferPercent,_tmpCutoffTimeString,_tmpIsAutomatedAlgo,_tmpAuctionPenaltyWarning,_tmpLastAuditedDate,_tmpOfficialReferenceUrl);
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
