package com.zain.todolist.ui.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import com.zain.todolist.data.entity.Task;
import com.zain.todolist.data.repository.TodoRepository;

import java.util.List;

public class TasksViewModel extends AndroidViewModel {

    private final TodoRepository repository;
    private final MutableLiveData<String> selectedDate = new MutableLiveData<>();
    private final MutableLiveData<String> selectedFilter = new MutableLiveData<>("All");
    private LiveData<List<Task>> filteredTasks;

    public TasksViewModel(@NonNull Application application) {
        super(application);
        repository = new TodoRepository(application);
    }

    public void setSelectedDate(String date) {
        selectedDate.setValue(date);
    }

    public MutableLiveData<String> getSelectedDate() {
        return selectedDate;
    }

    public void setSelectedFilter(String filter) {
        selectedFilter.setValue(filter);
    }

    public MutableLiveData<String> getSelectedFilter() {
        return selectedFilter;
    }

    public LiveData<List<Task>> getTasksByDate(String date) {
        return repository.getTasksByDate(date);
    }

    public LiveData<List<Task>> getTasksByDateAndStatus(String date, String status) {
        return repository.getTasksByDateAndStatus(date, status);
    }

    public LiveData<List<Task>> getAllTasks() {
        return repository.getAllTasks();
    }
}
