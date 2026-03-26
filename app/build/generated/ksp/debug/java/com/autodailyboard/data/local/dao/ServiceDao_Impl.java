package com.autodailyboard.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.autodailyboard.data.local.entity.ServiceEntity;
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
public final class ServiceDao_Impl implements ServiceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ServiceEntity> __insertionAdapterOfServiceEntity;

  private final EntityDeletionOrUpdateAdapter<ServiceEntity> __deletionAdapterOfServiceEntity;

  private final EntityDeletionOrUpdateAdapter<ServiceEntity> __updateAdapterOfServiceEntity;

  public ServiceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfServiceEntity = new EntityInsertionAdapter<ServiceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `services` (`id`,`carId`,`partId`,`serviceType`,`notes`,`odometerKm`,`serviceDate`,`cost`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ServiceEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCarId());
        if (entity.getPartId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getPartId());
        }
        statement.bindString(4, entity.getServiceType());
        statement.bindString(5, entity.getNotes());
        statement.bindLong(6, entity.getOdometerKm());
        statement.bindLong(7, entity.getServiceDate());
        if (entity.getCost() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getCost());
        }
      }
    };
    this.__deletionAdapterOfServiceEntity = new EntityDeletionOrUpdateAdapter<ServiceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `services` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ServiceEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfServiceEntity = new EntityDeletionOrUpdateAdapter<ServiceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `services` SET `id` = ?,`carId` = ?,`partId` = ?,`serviceType` = ?,`notes` = ?,`odometerKm` = ?,`serviceDate` = ?,`cost` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ServiceEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCarId());
        if (entity.getPartId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getPartId());
        }
        statement.bindString(4, entity.getServiceType());
        statement.bindString(5, entity.getNotes());
        statement.bindLong(6, entity.getOdometerKm());
        statement.bindLong(7, entity.getServiceDate());
        if (entity.getCost() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getCost());
        }
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final ServiceEntity service, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfServiceEntity.insertAndReturnId(service);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final ServiceEntity service, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfServiceEntity.handle(service);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final ServiceEntity service, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfServiceEntity.handle(service);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ServiceEntity>> observeAllServices() {
    final String _sql = "SELECT * FROM services ORDER BY serviceDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"services"}, new Callable<List<ServiceEntity>>() {
      @Override
      @NonNull
      public List<ServiceEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCarId = CursorUtil.getColumnIndexOrThrow(_cursor, "carId");
          final int _cursorIndexOfPartId = CursorUtil.getColumnIndexOrThrow(_cursor, "partId");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfOdometerKm = CursorUtil.getColumnIndexOrThrow(_cursor, "odometerKm");
          final int _cursorIndexOfServiceDate = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceDate");
          final int _cursorIndexOfCost = CursorUtil.getColumnIndexOrThrow(_cursor, "cost");
          final List<ServiceEntity> _result = new ArrayList<ServiceEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCarId;
            _tmpCarId = _cursor.getLong(_cursorIndexOfCarId);
            final Long _tmpPartId;
            if (_cursor.isNull(_cursorIndexOfPartId)) {
              _tmpPartId = null;
            } else {
              _tmpPartId = _cursor.getLong(_cursorIndexOfPartId);
            }
            final String _tmpServiceType;
            _tmpServiceType = _cursor.getString(_cursorIndexOfServiceType);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpOdometerKm;
            _tmpOdometerKm = _cursor.getInt(_cursorIndexOfOdometerKm);
            final long _tmpServiceDate;
            _tmpServiceDate = _cursor.getLong(_cursorIndexOfServiceDate);
            final Double _tmpCost;
            if (_cursor.isNull(_cursorIndexOfCost)) {
              _tmpCost = null;
            } else {
              _tmpCost = _cursor.getDouble(_cursorIndexOfCost);
            }
            _item = new ServiceEntity(_tmpId,_tmpCarId,_tmpPartId,_tmpServiceType,_tmpNotes,_tmpOdometerKm,_tmpServiceDate,_tmpCost);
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
  public Flow<List<ServiceEntity>> observeServicesByCar(final long carId) {
    final String _sql = "SELECT * FROM services WHERE carId = ? ORDER BY serviceDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, carId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"services"}, new Callable<List<ServiceEntity>>() {
      @Override
      @NonNull
      public List<ServiceEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCarId = CursorUtil.getColumnIndexOrThrow(_cursor, "carId");
          final int _cursorIndexOfPartId = CursorUtil.getColumnIndexOrThrow(_cursor, "partId");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfOdometerKm = CursorUtil.getColumnIndexOrThrow(_cursor, "odometerKm");
          final int _cursorIndexOfServiceDate = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceDate");
          final int _cursorIndexOfCost = CursorUtil.getColumnIndexOrThrow(_cursor, "cost");
          final List<ServiceEntity> _result = new ArrayList<ServiceEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCarId;
            _tmpCarId = _cursor.getLong(_cursorIndexOfCarId);
            final Long _tmpPartId;
            if (_cursor.isNull(_cursorIndexOfPartId)) {
              _tmpPartId = null;
            } else {
              _tmpPartId = _cursor.getLong(_cursorIndexOfPartId);
            }
            final String _tmpServiceType;
            _tmpServiceType = _cursor.getString(_cursorIndexOfServiceType);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpOdometerKm;
            _tmpOdometerKm = _cursor.getInt(_cursorIndexOfOdometerKm);
            final long _tmpServiceDate;
            _tmpServiceDate = _cursor.getLong(_cursorIndexOfServiceDate);
            final Double _tmpCost;
            if (_cursor.isNull(_cursorIndexOfCost)) {
              _tmpCost = null;
            } else {
              _tmpCost = _cursor.getDouble(_cursorIndexOfCost);
            }
            _item = new ServiceEntity(_tmpId,_tmpCarId,_tmpPartId,_tmpServiceType,_tmpNotes,_tmpOdometerKm,_tmpServiceDate,_tmpCost);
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
  public Flow<List<ServiceEntity>> observeServicesByPart(final long partId) {
    final String _sql = "SELECT * FROM services WHERE partId = ? ORDER BY serviceDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, partId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"services"}, new Callable<List<ServiceEntity>>() {
      @Override
      @NonNull
      public List<ServiceEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCarId = CursorUtil.getColumnIndexOrThrow(_cursor, "carId");
          final int _cursorIndexOfPartId = CursorUtil.getColumnIndexOrThrow(_cursor, "partId");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfOdometerKm = CursorUtil.getColumnIndexOrThrow(_cursor, "odometerKm");
          final int _cursorIndexOfServiceDate = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceDate");
          final int _cursorIndexOfCost = CursorUtil.getColumnIndexOrThrow(_cursor, "cost");
          final List<ServiceEntity> _result = new ArrayList<ServiceEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCarId;
            _tmpCarId = _cursor.getLong(_cursorIndexOfCarId);
            final Long _tmpPartId;
            if (_cursor.isNull(_cursorIndexOfPartId)) {
              _tmpPartId = null;
            } else {
              _tmpPartId = _cursor.getLong(_cursorIndexOfPartId);
            }
            final String _tmpServiceType;
            _tmpServiceType = _cursor.getString(_cursorIndexOfServiceType);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final int _tmpOdometerKm;
            _tmpOdometerKm = _cursor.getInt(_cursorIndexOfOdometerKm);
            final long _tmpServiceDate;
            _tmpServiceDate = _cursor.getLong(_cursorIndexOfServiceDate);
            final Double _tmpCost;
            if (_cursor.isNull(_cursorIndexOfCost)) {
              _tmpCost = null;
            } else {
              _tmpCost = _cursor.getDouble(_cursorIndexOfCost);
            }
            _item = new ServiceEntity(_tmpId,_tmpCarId,_tmpPartId,_tmpServiceType,_tmpNotes,_tmpOdometerKm,_tmpServiceDate,_tmpCost);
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
