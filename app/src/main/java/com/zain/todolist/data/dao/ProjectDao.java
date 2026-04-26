package com.zain.todolist.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.zain.todolist.data.entity.Project;

import java.util.List;

@Dao
public interface ProjectDao {

    @Insert
    long insert(Project project);

    @Update
    void update(Project project);

    @Delete
    void delete(Project project);

    @Query("SELECT * FROM projects ORDER BY id DESC")
    LiveData<List<Project>> getAllProjects();

    @Query("SELECT * FROM projects WHERE groupId = :groupId ORDER BY id DESC")
    LiveData<List<Project>> getProjectsByGroup(int groupId);

    @Query("SELECT * FROM projects WHERE progress < 100 ORDER BY progress DESC")
    LiveData<List<Project>> getInProgressProjects();

    @Query("SELECT * FROM projects WHERE id = :id")
    LiveData<Project> getProjectById(int id);

    @Query("SELECT COUNT(*) FROM projects WHERE groupId = :groupId")
    int getProjectCountByGroup(int groupId);

    @Query("SELECT * FROM projects ORDER BY id ASC")
    List<Project> getAllProjectsSync();
}
