package com.zain.todolist.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.TaskGroup;
import com.zain.todolist.data.repository.TodoRepository;

import java.util.List;

public class AddProjectViewModel extends AndroidViewModel {

    private final TodoRepository repository;
    private final LiveData<List<TaskGroup>> allGroups;

    public AddProjectViewModel(@NonNull Application application) {
        super(application);
        repository = new TodoRepository(application);
        allGroups = repository.getAllGroups();
    }

    public LiveData<List<TaskGroup>> getAllGroups() {
        return allGroups;
    }

    public void insertProject(Project project) {
        repository.insertProject(project);
    }
}
