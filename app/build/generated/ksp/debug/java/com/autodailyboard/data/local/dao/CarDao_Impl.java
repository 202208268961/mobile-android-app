package com.autodailyboard.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.autodailyboard.data.local.entity.CarEntity;
import com.autodailyboard.data.local.entity.PartEntity;
import com.autodailyboard.data.local.entity.ServiceEntity;
import com.autodailyboard.data.local.relation.CarWithDetails;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class CarDao_Impl implements CarDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CarEntity> __insertionAdapterOfCarEntity;

  private final EntityDeletionOrUpdateAdapter<CarEntity> __deletionAdapterOfCarEntity;

  private final EntityDeletionOrUpdateAdapter<CarEntity> __updateAdapterOfCarEntity;

  public CarDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCarEntity = new EntityInsertionAdapter<CarEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `cars` (`id`,`nickname`,`brand`,`model`,`plate`,`year`,`currentKm`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNickname());
        statement.bindString(3, entity.getBrand());
        statement.bindString(4, entity.getModel());
        statement.bindString(5, entity.getPlate());
        statement.bindLong(6, entity.getYear());
        statement.bindLong(7, entity.getCurrentKm());
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfCarEntity = new EntityDeletionOrUpdateAdapter<CarEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `cars` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCarEntity = new EntityDeletionOrUpdateAdapter<CarEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cars` SET `id` = ?,`nickname` = ?,`brand` = ?,`model` = ?,`plate` = ?,`year` = ?,`currentKm` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNickname());
        statement.bindString(3, entity.getBrand());
        statement.bindString(4, entity.getModel());
        statement.bindString(5, entity.getPlate());
        statement.bindLong(6, entity.getYear());
        statement.bindLong(7, entity.getCurrentKm());
        statement.bindLong(8, entity.getCreatedAt());
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final CarEntity car, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCarEntity.insertAndReturnId(car);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final CarEntity car, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCarEntity.handle(car);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final CarEntity car, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCarEntity.handle(car);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CarEntity>> observeCars() {
    final String _sql = "SELECT * FROM cars ORDER BY nickname ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cars"}, new Callable<List<CarEntity>>() {
      @Override
      @NonNull
      public List<CarEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNickname = CursorUtil.getColumnIndexOrThrow(_cursor, "nickname");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfModel = CursorUtil.getColumnIndexOrThrow(_cursor, "model");
          final int _cursorIndexOfPlate = CursorUtil.getColumnIndexOrThrow(_cursor, "plate");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfCurrentKm = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKm");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<CarEntity> _result = new ArrayList<CarEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CarEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNickname;
            _tmpNickname = _cursor.getString(_cursorIndexOfNickname);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final String _tmpModel;
            _tmpModel = _cursor.getString(_cursorIndexOfModel);
            final String _tmpPlate;
            _tmpPlate = _cursor.getString(_cursorIndexOfPlate);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final int _tmpCurrentKm;
            _tmpCurrentKm = _cursor.getInt(_cursorIndexOfCurrentKm);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new CarEntity(_tmpId,_tmpNickname,_tmpBrand,_tmpModel,_tmpPlate,_tmpYear,_tmpCurrentKm,_tmpCreatedAt);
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
  public Flow<CarEntity> observeCarById(final long carId) {
    final String _sql = "SELECT * FROM cars WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, carId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cars"}, new Callable<CarEntity>() {
      @Override
      @Nullable
      public CarEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNickname = CursorUtil.getColumnIndexOrThrow(_cursor, "nickname");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfModel = CursorUtil.getColumnIndexOrThrow(_cursor, "model");
          final int _cursorIndexOfPlate = CursorUtil.getColumnIndexOrThrow(_cursor, "plate");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfCurrentKm = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKm");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final CarEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNickname;
            _tmpNickname = _cursor.getString(_cursorIndexOfNickname);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final String _tmpModel;
            _tmpModel = _cursor.getString(_cursorIndexOfModel);
            final String _tmpPlate;
            _tmpPlate = _cursor.getString(_cursorIndexOfPlate);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final int _tmpCurrentKm;
            _tmpCurrentKm = _cursor.getInt(_cursorIndexOfCurrentKm);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CarEntity(_tmpId,_tmpNickname,_tmpBrand,_tmpModel,_tmpPlate,_tmpYear,_tmpCurrentKm,_tmpCreatedAt);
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

  @Override
  public Flow<CarWithDetails> observeCarWithDetails(final long carId) {
    final String _sql = "SELECT * FROM cars WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, carId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"parts", "services",
        "cars"}, new Callable<CarWithDetails>() {
      @Override
      @Nullable
      public CarWithDetails call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfNickname = CursorUtil.getColumnIndexOrThrow(_cursor, "nickname");
            final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
            final int _cursorIndexOfModel = CursorUtil.getColumnIndexOrThrow(_cursor, "model");
            final int _cursorIndexOfPlate = CursorUtil.getColumnIndexOrThrow(_cursor, "plate");
            final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
            final int _cursorIndexOfCurrentKm = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKm");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final LongSparseArray<ArrayList<PartEntity>> _collectionParts = new LongSparseArray<ArrayList<PartEntity>>();
            final LongSparseArray<ArrayList<ServiceEntity>> _collectionServices = new LongSparseArray<ArrayList<ServiceEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionParts.containsKey(_tmpKey)) {
                _collectionParts.put(_tmpKey, new ArrayList<PartEntity>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionServices.containsKey(_tmpKey_1)) {
                _collectionServices.put(_tmpKey_1, new ArrayList<ServiceEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippartsAscomAutodailyboardDataLocalEntityPartEntity(_collectionParts);
            __fetchRelationshipservicesAscomAutodailyboardDataLocalEntityServiceEntity(_collectionServices);
            final CarWithDetails _result;
            if (_cursor.moveToFirst()) {
              final CarEntity _tmpCar;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpNickname;
              _tmpNickname = _cursor.getString(_cursorIndexOfNickname);
              final String _tmpBrand;
              _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
              final String _tmpModel;
              _tmpModel = _cursor.getString(_cursorIndexOfModel);
              final String _tmpPlate;
              _tmpPlate = _cursor.getString(_cursorIndexOfPlate);
              final int _tmpYear;
              _tmpYear = _cursor.getInt(_cursorIndexOfYear);
              final int _tmpCurrentKm;
              _tmpCurrentKm = _cursor.getInt(_cursorIndexOfCurrentKm);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              _tmpCar = new CarEntity(_tmpId,_tmpNickname,_tmpBrand,_tmpModel,_tmpPlate,_tmpYear,_tmpCurrentKm,_tmpCreatedAt);
              final ArrayList<PartEntity> _tmpPartsCollection;
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              _tmpPartsCollection = _collectionParts.get(_tmpKey_2);
              final ArrayList<ServiceEntity> _tmpServicesCollection;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfId);
              _tmpServicesCollection = _collectionServices.get(_tmpKey_3);
              _result = new CarWithDetails(_tmpCar,_tmpPartsCollection,_tmpServicesCollection);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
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

  private void __fetchRelationshippartsAscomAutodailyboardDataLocalEntityPartEntity(
      @NonNull final LongSparseArray<ArrayList<PartEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshippartsAscomAutodailyboardDataLocalEntityPartEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`carId`,`name`,`category`,`brand`,`replacementEveryKm`,`replacementEveryMonths`,`installedAtKm`,`installedAtDate` FROM `parts` WHERE `carId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "carId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfCarId = 1;
      final int _cursorIndexOfName = 2;
      final int _cursorIndexOfCategory = 3;
      final int _cursorIndexOfBrand = 4;
      final int _cursorIndexOfReplacementEveryKm = 5;
      final int _cursorIndexOfReplacementEveryMonths = 6;
      final int _cursorIndexOfInstalledAtKm = 7;
      final int _cursorIndexOfInstalledAtDate = 8;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<PartEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final PartEntity _item_1;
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
          _item_1 = new PartEntity(_tmpId,_tmpCarId,_tmpName,_tmpCategory,_tmpBrand,_tmpReplacementEveryKm,_tmpReplacementEveryMonths,_tmpInstalledAtKm,_tmpInstalledAtDate);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshipservicesAscomAutodailyboardDataLocalEntityServiceEntity(
      @NonNull final LongSparseArray<ArrayList<ServiceEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipservicesAscomAutodailyboardDataLocalEntityServiceEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`carId`,`partId`,`serviceType`,`notes`,`odometerKm`,`serviceDate`,`cost` FROM `services` WHERE `carId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "carId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfCarId = 1;
      final int _cursorIndexOfPartId = 2;
      final int _cursorIndexOfServiceType = 3;
      final int _cursorIndexOfNotes = 4;
      final int _cursorIndexOfOdometerKm = 5;
      final int _cursorIndexOfServiceDate = 6;
      final int _cursorIndexOfCost = 7;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<ServiceEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final ServiceEntity _item_1;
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
          _item_1 = new ServiceEntity(_tmpId,_tmpCarId,_tmpPartId,_tmpServiceType,_tmpNotes,_tmpOdometerKm,_tmpServiceDate,_tmpCost);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
