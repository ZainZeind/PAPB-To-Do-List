package com.zain.todolist.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.zain.todolist.data.entity.TaskGroup;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class TaskGroupDao_Impl implements TaskGroupDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TaskGroup> __insertionAdapterOfTaskGroup;

  private final EntityDeletionOrUpdateAdapter<TaskGroup> __deletionAdapterOfTaskGroup;

  private final EntityDeletionOrUpdateAdapter<TaskGroup> __updateAdapterOfTaskGroup;

  public TaskGroupDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTaskGroup = new EntityInsertionAdapter<TaskGroup>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `task_groups` (`id`,`name`,`iconType`,`colorHex`,`badgeColorHex`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final TaskGroup entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getIconType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getIconType());
        }
        if (entity.getColorHex() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getColorHex());
        }
        if (entity.getBadgeColorHex() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getBadgeColorHex());
        }
      }
    };
    this.__deletionAdapterOfTaskGroup = new EntityDeletionOrUpdateAdapter<TaskGroup>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `task_groups` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final TaskGroup entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTaskGroup = new EntityDeletionOrUpdateAdapter<TaskGroup>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `task_groups` SET `id` = ?,`name` = ?,`iconType` = ?,`colorHex` = ?,`badgeColorHex` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final TaskGroup entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getIconType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getIconType());
        }
        if (entity.getColorHex() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getColorHex());
        }
        if (entity.getBadgeColorHex() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getBadgeColorHex());
        }
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public long insert(final TaskGroup group) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfTaskGroup.insertAndReturnId(group);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final TaskGroup group) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfTaskGroup.handle(group);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final TaskGroup group) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfTaskGroup.handle(group);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<TaskGroup>> getAllGroups() {
    final String _sql = "SELECT * FROM task_groups ORDER BY id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"task_groups"}, false, new Callable<List<TaskGroup>>() {
      @Override
      @Nullable
      public List<TaskGroup> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfIconType = CursorUtil.getColumnIndexOrThrow(_cursor, "iconType");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "colorHex");
          final int _cursorIndexOfBadgeColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "badgeColorHex");
          final List<TaskGroup> _result = new ArrayList<TaskGroup>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskGroup _item;
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpIconType;
            if (_cursor.isNull(_cursorIndexOfIconType)) {
              _tmpIconType = null;
            } else {
              _tmpIconType = _cursor.getString(_cursorIndexOfIconType);
            }
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpBadgeColorHex;
            if (_cursor.isNull(_cursorIndexOfBadgeColorHex)) {
              _tmpBadgeColorHex = null;
            } else {
              _tmpBadgeColorHex = _cursor.getString(_cursorIndexOfBadgeColorHex);
            }
            _item = new TaskGroup(_tmpName,_tmpIconType,_tmpColorHex,_tmpBadgeColorHex);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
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
  public List<TaskGroup> getAllGroupsSync() {
    final String _sql = "SELECT * FROM task_groups ORDER BY id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfIconType = CursorUtil.getColumnIndexOrThrow(_cursor, "iconType");
      final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "colorHex");
      final int _cursorIndexOfBadgeColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "badgeColorHex");
      final List<TaskGroup> _result = new ArrayList<TaskGroup>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final TaskGroup _item;
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        final String _tmpIconType;
        if (_cursor.isNull(_cursorIndexOfIconType)) {
          _tmpIconType = null;
        } else {
          _tmpIconType = _cursor.getString(_cursorIndexOfIconType);
        }
        final String _tmpColorHex;
        if (_cursor.isNull(_cursorIndexOfColorHex)) {
          _tmpColorHex = null;
        } else {
          _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
        }
        final String _tmpBadgeColorHex;
        if (_cursor.isNull(_cursorIndexOfBadgeColorHex)) {
          _tmpBadgeColorHex = null;
        } else {
          _tmpBadgeColorHex = _cursor.getString(_cursorIndexOfBadgeColorHex);
        }
        _item = new TaskGroup(_tmpName,_tmpIconType,_tmpColorHex,_tmpBadgeColorHex);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<TaskGroup> getGroupById(final int id) {
    final String _sql = "SELECT * FROM task_groups WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return __db.getInvalidationTracker().createLiveData(new String[] {"task_groups"}, false, new Callable<TaskGroup>() {
      @Override
      @Nullable
      public TaskGroup call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfIconType = CursorUtil.getColumnIndexOrThrow(_cursor, "iconType");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "colorHex");
          final int _cursorIndexOfBadgeColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "badgeColorHex");
          final TaskGroup _result;
          if (_cursor.moveToFirst()) {
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpIconType;
            if (_cursor.isNull(_cursorIndexOfIconType)) {
              _tmpIconType = null;
            } else {
              _tmpIconType = _cursor.getString(_cursorIndexOfIconType);
            }
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpBadgeColorHex;
            if (_cursor.isNull(_cursorIndexOfBadgeColorHex)) {
              _tmpBadgeColorHex = null;
            } else {
              _tmpBadgeColorHex = _cursor.getString(_cursorIndexOfBadgeColorHex);
            }
            _result = new TaskGroup(_tmpName,_tmpIconType,_tmpColorHex,_tmpBadgeColorHex);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _result.setId(_tmpId);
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
  public LiveData<Integer> getGroupCount() {
    final String _sql = "SELECT COUNT(*) FROM task_groups";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"task_groups"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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
