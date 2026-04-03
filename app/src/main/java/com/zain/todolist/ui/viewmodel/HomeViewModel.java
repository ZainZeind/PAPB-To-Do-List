package com.zain.todolist.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.TaskGroup;
import com.zain.todolist.data.repository.TodoRepository;

import java.util.List;

public class HomeViewModel extends AndroidViewModel {

    private final TodoRepository repository;
    private final LiveData<List<TaskGroup>> allGroups;
    private final LiveData<List<Project>> inProgressProjects;
    private final LiveData<Integer> groupCount;

    public HomeViewModel(@NonNull Application application) {
        super(application);
        repository = new TodoRepository(application);
        allGroups = repository.getAllGroups();
        inProgressProjects = repository.getInProgressProjects();
        groupCount = repository.getGroupCount();
    }

    public LiveData<List<TaskGroup>> getAllGroups() {
        return allGroups;
    }

    public LiveData<List<Project>> getInProgressProjects() {
        return inProgressProjects;
    }

    public LiveData<Integer> getGroupCount() {
        return groupCount;
    }

    public int getProjectCountByGroup(int groupId) {
        return repository.getProjectCountByGroup(groupId);
    }

    public int getTaskCountByProject(int projectId) {
        return repository.getTaskCountByProject(projectId);
    }

    public int getCompletedTaskCountByProject(int projectId) {
        return repository.getCompletedTaskCountByProject(projectId);
    }

    public int getCompletedTaskCountByDate(String date) {
        return repository.getCompletedTaskCountByDate(date);
    }

    public int getTotalTaskCountByDate(String date) {
        return repository.getTotalTaskCountByDate(date);
    }
}
