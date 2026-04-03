package com.zain.todolist.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.zain.todolist.data.entity.TaskGroup;

import java.util.List;

@Dao
public interface TaskGroupDao {

    @Insert
    long insert(TaskGroup group);

    @Update
    void update(TaskGroup group);

    @Delete
    void delete(TaskGroup group);

    @Query("SELECT * FROM task_groups ORDER BY id ASC")
    LiveData<List<TaskGroup>> getAllGroups();

    @Query("SELECT * FROM task_groups ORDER BY id ASC")
    List<TaskGroup> getAllGroupsSync();

    @Query("SELECT * FROM task_groups WHERE id = :id")
    LiveData<TaskGroup> getGroupById(int id);

    @Query("SELECT COUNT(*) FROM task_groups")
    LiveData<Integer> getGroupCount();
}
