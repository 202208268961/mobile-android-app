package com.autodailyboard.data.local.dao;

import android.database.Cursor;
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
import com.autodailyboard.data.local.entity.PartEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class PartDao_Impl implements PartDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PartEntity> __insertionAdapterOfPartEntity;

  private final EntityDeletionOrUpdateAdapter<PartEntity> __deletionAdapterOfPartEntity;

  private final EntityDeletionOrUpdateAdapter<PartEntity> __updateAdapterOfPartEntity;

  public PartDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPartEntity = new EntityInsertionAdapter<PartEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `parts` (`id`,`carId`,`name`,`category`,`brand`,`replacementEveryKm`,`replacementEveryMonths`,`installedAtKm`,`installedAtDate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PartEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCarId());
        statement.bindString(3, entity.getName());
        statement.bindString(4, entity.getCategory());
        statement.bindString(5, entity.getBrand());
        if (entity.getReplacementEveryKm() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getReplacementEveryKm());
        }
        if (entity.getReplacementEveryMonths() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getReplacementEveryMonths());
        }
        statement.bindLong(8, entity.getInstalledAtKm());
        statement.bindLong(9, entity.getInstalledAtDate());
      }
    };
    this.__deletionAdapterOfPartEntity = new EntityDeletionOrUpdateAdapter<PartEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `parts` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PartEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPartEntity = new EntityDeletionOrUpdateAdapter<PartEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `parts` SET `id` = ?,`carId` = ?,`name` = ?,`category` = ?,`brand` = ?,`replacementEveryKm` = ?,`replacementEveryMonths` = ?,`installedAtKm` = ?,`installedAtDate` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PartEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCarId());
        statement.bindString(3, entity.getName());
        statement.bindString(4, entity.getCategory());
        statement.bindString(5, entity.getBrand());
        if (entity.getReplacementEveryKm() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getReplacementEveryKm());
        }
        if (entity.getReplacementEveryMonths() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getReplacementEveryMonths());
        }
        statement.bindLong(8, entity.getInstalledAtKm());
        statement.bindLong(9, entity.getInstalledAtDate());
        statement.bindLong(10, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final PartEntity part, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPartEntity.insertAndReturnId(part);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final PartEntity part, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPartEntity.handle(part);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final PartEntity part, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPartEntity.handle(part);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PartEntity>> observeAllParts() {
    final String _sql = "SELECT * FROM parts ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"parts"}, new Callable<List<PartEntity>>() {
      @Override
      @NonNull
      public List<PartEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCarId = CursorUtil.getColumnIndexOrThrow(_cursor, "carId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfReplacementEveryKm = CursorUtil.getColumnIndexOrThrow(_cursor, "replacementEveryKm");
          final int _cursorIndexOfReplacementEveryMonths = CursorUtil.getColumnIndexOrThrow(_cursor, "replacementEveryMonths");
          final int _cursorIndexOfInstalledAtKm = CursorUtil.getColumnIndexOrThrow(_cursor, "installedAtKm");
          final int _cursorIndexOfInstalledAtDate = CursorUtil.getColumnIndexOrThrow(_cursor, "installedAtDate");
          final List<PartEntity> _result = new ArrayList<PartEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PartEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCarId;
            _tmpCarId = _cursor.getLong(_cursorIndexOfCarId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final Integer _tmpReplacementEveryKm;
            if (_cursor.isNull(_cursorIndexOfReplacementEveryKm)) {
              _tmpReplacementEveryKm = null;
            } else {
              _tmpReplacementEveryKm = _cursor.getInt(_cursorIndexOfReplacementEveryKm);
            }
            final Integer _tmpReplacementEveryMonths;
            if (_cursor.isNull(_cursorIndexOfReplacementEveryMonths)) {
              _tmpReplacementEveryMonths = null;
            } else {
              _tmpReplacementEveryMonths = _cursor.getInt(_cursorIndexOfReplacementEveryMonths);
            }
            final int _tmpInstalledAtKm;
            _tmpInstalledAtKm = _cursor.getInt(_cursorIndexOfInstalledAtKm);
            final long _tmpInstalledAtDate;
            _tmpInstalledAtDate = _cursor.getLong(_cursorIndexOfInstalledAtDate);
            _item = new PartEntity(_tmpId,_tmpCarId,_tmpName,_tmpCategory,_tmpBrand,_tmpReplacementEveryKm,_tmpReplacementEveryMonths,_tmpInstalledAtKm,_tmpInstalledAtDate);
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
  public Flow<List<PartEntity>> observePartsByCar(final long carId) {
    final String _sql = "SELECT * FROM parts WHERE carId = ? ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, carId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"parts"}, new Callable<List<PartEntity>>() {
      @Override
      @NonNull
      public List<PartEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCarId = CursorUtil.getColumnIndexOrThrow(_cursor, "carId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfReplacementEveryKm = CursorUtil.getColumnIndexOrThrow(_cursor, "replacementEveryKm");
          final int _cursorIndexOfReplacementEveryMonths = CursorUtil.getColumnIndexOrThrow(_cursor, "replacementEveryMonths");
          final int _cursorIndexOfInstalledAtKm = CursorUtil.getColumnIndexOrThrow(_cursor, "installedAtKm");
          final int _cursorIndexOfInstalledAtDate = CursorUtil.getColumnIndexOrThrow(_cursor, "installedAtDate");
          final List<PartEntity> _result = new ArrayList<PartEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PartEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCarId;
            _tmpCarId = _cursor.getLong(_cursorIndexOfCarId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final Integer _tmpReplacementEveryKm;
            if (_cursor.isNull(_cursorIndexOfReplacementEveryKm)) {
              _tmpReplacementEveryKm = null;
            } else {
              _tmpReplacementEveryKm = _cursor.getInt(_cursorIndexOfReplacementEveryKm);
            }
            final Integer _tmpReplacementEveryMonths;
            if (_cursor.isNull(_cursorIndexOfReplacementEveryMonths)) {
              _tmpReplacementEveryMonths = null;
            } else {
              _tmpReplacementEveryMonths = _cursor.getInt(_cursorIndexOfReplacementEveryMonths);
            }
            final int _tmpInstalledAtKm;
            _tmpInstalledAtKm = _cursor.getInt(_cursorIndexOfInstalledAtKm);
            final long _tmpInstalledAtDate;
            _tmpInstalledAtDate = _cursor.getLong(_cursorIndexOfInstalledAtDate);
            _item = new PartEntity(_tmpId,_tmpCarId,_tmpName,_tmpCategory,_tmpBrand,_tmpReplacementEveryKm,_tmpReplacementEveryMonths,_tmpInstalledAtKm,_tmpInstalledAtDate);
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
  public Flow<PartEntity> observePartById(final long partId) {
    final String _sql = "SELECT * FROM parts WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, partId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"parts"}, new Callable<PartEntity>() {
      @Override
      @Nullable
      public PartEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCarId = CursorUtil.getColumnIndexOrThrow(_cursor, "carId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfReplacementEveryKm = CursorUtil.getColumnIndexOrThrow(_cursor, "replacementEveryKm");
          final int _cursorIndexOfReplacementEveryMonths = CursorUtil.getColumnIndexOrThrow(_cursor, "replacementEveryMonths");
          final int _cursorIndexOfInstalledAtKm = CursorUtil.getColumnIndexOrThrow(_cursor, "installedAtKm");
          final int _cursorIndexOfInstalledAtDate = CursorUtil.getColumnIndexOrThrow(_cursor, "installedAtDate");
          final PartEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCarId;
            _tmpCarId = _cursor.getLong(_cursorIndexOfCarId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final Integer _tmpReplacementEveryKm;
            if (_cursor.isNull(_cursorIndexOfReplacementEveryKm)) {
              _tmpReplacementEveryKm = null;
            } else {
              _tmpReplacementEveryKm = _cursor.getInt(_cursorIndexOfReplacementEveryKm);
            }
            final Integer _tmpReplacementEveryMonths;
            if (_cursor.isNull(_cursorIndexOfReplacementEveryMonths)) {
              _tmpReplacementEveryMonths = null;
            } else {
              _tmpReplacementEveryMonths = _cursor.getInt(_cursorIndexOfReplacementEveryMonths);
            }
            final int _tmpInstalledAtKm;
            _tmpInstalledAtKm = _cursor.getInt(_cursorIndexOfInstalledAtKm);
            final long _tmpInstalledAtDate;
            _tmpInstalledAtDate = _cursor.getLong(_cursorIndexOfInstalledAtDate);
            _result = new PartEntity(_tmpId,_tmpCarId,_tmpName,_tmpCategory,_tmpBrand,_tmpReplacementEveryKm,_tmpReplacementEveryMonths,_tmpInstalledAtKm,_tmpInstalledAtDate);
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
