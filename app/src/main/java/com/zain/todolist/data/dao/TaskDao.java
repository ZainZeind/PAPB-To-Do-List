package com.zain.todolist.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.zain.todolist.data.entity.Task;

import java.util.List;

@Dao
public interface TaskDao {

    @Insert
    long insert(Task task);

    @Update
    void update(Task task);

    @Delete
    void delete(Task task);

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    LiveData<List<Task>> getAllTasks();

    @Query("SELECT * FROM tasks WHERE date = :date ORDER BY time ASC")
    LiveData<List<Task>> getTasksByDate(String date);

    @Query("SELECT * FROM tasks WHERE date = :date AND status = :status ORDER BY time ASC")
    LiveData<List<Task>> getTasksByDateAndStatus(String date, String status);

    @Query("SELECT * FROM tasks WHERE projectId = :projectId ORDER BY time ASC")
    LiveData<List<Task>> getTasksByProject(int projectId);

    @Query("SELECT COUNT(*) FROM tasks WHERE projectId = :projectId")
    int getTaskCountByProject(int projectId);

    @Query("SELECT COUNT(*) FROM tasks WHERE projectId = :projectId AND status = 'Done'")
    int getCompletedTaskCountByProject(int projectId);

    @Query("SELECT COUNT(*) FROM tasks WHERE date = :date AND status = 'Done'")
    int getCompletedTaskCountByDate(String date);

    @Query("SELECT COUNT(*) FROM tasks WHERE date = :date")
    int getTotalTaskCountByDate(String date);
}
