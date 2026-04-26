package com.zain.todolist.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.zain.todolist.data.AppDatabase;
import com.zain.todolist.data.dao.ProjectDao;
import com.zain.todolist.data.dao.TaskDao;
import com.zain.todolist.data.dao.TaskGroupDao;
import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.Task;
import com.zain.todolist.data.entity.TaskGroup;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TodoRepository {

    private final TaskGroupDao taskGroupDao;
    private final ProjectDao projectDao;
    private final TaskDao taskDao;
    private final ExecutorService executor;

    public TodoRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        taskGroupDao = db.taskGroupDao();
        projectDao = db.projectDao();
        taskDao = db.taskDao();
        executor = Executors.newSingleThreadExecutor();
    }

    // TaskGroup operations
    public LiveData<List<TaskGroup>> getAllGroups() {
        return taskGroupDao.getAllGroups();
    }

    public LiveData<Integer> getGroupCount() {
        return taskGroupDao.getGroupCount();
    }

    public void insertGroup(TaskGroup group) {
        executor.execute(() -> taskGroupDao.insert(group));
    }

    // Project operations
    public LiveData<List<Project>> getAllProjects() {
        return projectDao.getAllProjects();
    }

    public LiveData<List<Project>> getInProgressProjects() {
        return projectDao.getInProgressProjects();
    }

    public void insertProject(Project project) {
        executor.execute(() -> projectDao.insert(project));
    }

    public int getProjectCountByGroup(int groupId) {
        return projectDao.getProjectCountByGroup(groupId);
    }

    // Task operations
    public LiveData<List<Task>> getAllTasks() {
        return taskDao.getAllTasks();
    }

    public LiveData<List<Task>> getTasksByDate(String date) {
        return taskDao.getTasksByDate(date);
    }

    public LiveData<List<Task>> getTasksByDateAndStatus(String date, String status) {
        return taskDao.getTasksByDateAndStatus(date, status);
    }

    public void insertTask(Task task) {
        executor.execute(() -> taskDao.insert(task));
    }

    public void updateTask(Task task) {
        executor.execute(() -> taskDao.update(task));
    }

    public int getCompletedTaskCountByDate(String date) {
        return taskDao.getCompletedTaskCountByDate(date);
    }

    public int getTotalTaskCountByDate(String date) {
        return taskDao.getTotalTaskCountByDate(date);
    }

    public int getTaskCountByProject(int projectId) {
        return taskDao.getTaskCountByProject(projectId);
    }

    public int getCompletedTaskCountByProject(int projectId) {
        return taskDao.getCompletedTaskCountByProject(projectId);
    }

    public List<Project> getAllProjectsSync() {
        return projectDao.getAllProjectsSync();
    }
}
