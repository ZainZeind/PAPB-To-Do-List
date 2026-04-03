package com.zain.todolist.ui.tasks;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zain.todolist.R;
import com.zain.todolist.data.entity.Task;
import com.zain.todolist.ui.adapter.DateAdapter;
import com.zain.todolist.ui.adapter.TaskAdapter;
import com.zain.todolist.ui.viewmodel.HomeViewModel;
import com.zain.todolist.ui.viewmodel.TasksViewModel;
import com.zain.todolist.util.DateUtils;

import com.zain.todolist.data.entity.Project;

import java.util.List;
import java.util.concurrent.Executors;

public class TasksFragment extends Fragment {

    private TasksViewModel viewModel;
    private HomeViewModel homeViewModel;
    private TaskAdapter taskAdapter;
    private DateAdapter dateAdapter;
    private TextView filterAll, filterTodo, filterInProgress, filterCompleted;
    private TextView tvEmpty;
    private String currentDate;
    private String currentFilter = "All";
    private LiveData<List<Task>> currentTasksLiveData;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_tasks, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(TasksViewModel.class);
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        tvEmpty = view.findViewById(R.id.tvEmpty);

        setupDateSelector(view);
        setupFilterTabs(view);
        setupTasksList(view);

        // Set initial date to today
        currentDate = DateUtils.getTodayDate();
        loadTasks();
    }

    private void setupDateSelector(View view) {
        RecyclerView rvDates = view.findViewById(R.id.rvDates);
        dateAdapter = new DateAdapter();

        rvDates.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvDates.setAdapter(dateAdapter);

        // Scroll to today (position 2)
        rvDates.scrollToPosition(2);

        dateAdapter.setOnDateClickListener((date, position) -> {
            currentDate = date;
            loadTasks();
        });
    }

    private void setupFilterTabs(View view) {
        filterAll = view.findViewById(R.id.filterAll);
        filterTodo = view.findViewById(R.id.filterTodo);
        filterInProgress = view.findViewById(R.id.filterInProgress);
        filterCompleted = view.findViewById(R.id.filterCompleted);

        View.OnClickListener filterClick = v -> {
            int id = v.getId();
            if (id == R.id.filterAll) setActiveFilter("All", filterAll);
            else if (id == R.id.filterTodo) setActiveFilter(Task.STATUS_TODO, filterTodo);
            else if (id == R.id.filterInProgress) setActiveFilter(Task.STATUS_IN_PROGRESS, filterInProgress);
            else if (id == R.id.filterCompleted) setActiveFilter(Task.STATUS_DONE, filterCompleted);
        };

        filterAll.setOnClickListener(filterClick);
        filterTodo.setOnClickListener(filterClick);
        filterInProgress.setOnClickListener(filterClick);
        filterCompleted.setOnClickListener(filterClick);
    }

    private void setActiveFilter(String filter, TextView activeTab) {
        currentFilter = filter;

        // Reset all tabs
        TextView[] tabs = {filterAll, filterTodo, filterInProgress, filterCompleted};
        for (TextView tab : tabs) {
            tab.setBackgroundResource(R.drawable.bg_filter_inactive);
            tab.setTextColor(Color.parseColor("#5F33E1"));
        }

        // Activate selected
        activeTab.setBackgroundResource(R.drawable.bg_filter_active);
        activeTab.setTextColor(Color.WHITE);

        loadTasks();
    }

    private void setupTasksList(View view) {
        RecyclerView rvTasks = view.findViewById(R.id.rvTasks);
        taskAdapter = new TaskAdapter();

        rvTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        rvTasks.setAdapter(taskAdapter);

        // Load project names for display
        Executors.newSingleThreadExecutor().execute(() -> {
            // Will be set when groups are loaded
        });
    }

    private void loadTasks() {
        // Remove previous observer
        if (currentTasksLiveData != null) {
            currentTasksLiveData.removeObservers(getViewLifecycleOwner());
        }

        if (currentFilter.equals("All")) {
            currentTasksLiveData = viewModel.getTasksByDate(currentDate);
        } else {
            currentTasksLiveData = viewModel.getTasksByDateAndStatus(currentDate, currentFilter);
        }

        currentTasksLiveData.observe(getViewLifecycleOwner(), tasks -> {
            // Get project names
            homeViewModel.getInProgressProjects().observe(getViewLifecycleOwner(), projects -> {
                homeViewModel.getAllGroups().observe(getViewLifecycleOwner(), groups -> {
                    // Build project names array indexed by project id
                    int maxId = 0;
                    for (Task task : tasks) {
                        if (task.getProjectId() > maxId) maxId = task.getProjectId();
                    }

                    String[] projectNames = new String[maxId];
                    // Fill with project names from projects
                    for (Project project : projects) {
                        if (project.getId() <= maxId) {
                            projectNames[project.getId() - 1] = project.getName();
                        }
                    }

                    taskAdapter.setProjectNames(projectNames);
                    taskAdapter.setTasks(tasks);

                    tvEmpty.setVisibility(tasks.isEmpty() ? View.VISIBLE : View.GONE);
                });
            });
        });
    }
}
