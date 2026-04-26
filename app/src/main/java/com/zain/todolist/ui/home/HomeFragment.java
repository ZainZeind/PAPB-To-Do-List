package com.zain.todolist.ui.home;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zain.todolist.R;
import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.TaskGroup;
import com.zain.todolist.ui.MainActivity;
import com.zain.todolist.ui.adapter.InProgressAdapter;
import com.zain.todolist.ui.adapter.TaskGroupAdapter;
import com.zain.todolist.ui.viewmodel.HomeViewModel;
import com.zain.todolist.ui.widget.CircularProgressView;
import com.zain.todolist.util.DateUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;

public class HomeFragment extends Fragment {

    private HomeViewModel viewModel;
    private InProgressAdapter inProgressAdapter;
    private TaskGroupAdapter taskGroupAdapter;
    private CircularProgressView circularProgress;
    private TextView tvInProgressCount;
    private TextView tvGroupsCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        circularProgress = view.findViewById(R.id.circularProgress);
        tvInProgressCount = view.findViewById(R.id.tvInProgressCount);
        tvGroupsCount = view.findViewById(R.id.tvGroupsCount);

        setupInProgressList(view);
        setupTaskGroupsList(view);
        setupClickListeners(view);
        loadProgressData();
    }

    private void setupClickListeners(View view) {
        // "View Task" button in banner → navigate to Tasks tab
        view.findViewById(R.id.btnViewTask).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(R.id.nav_calendar);
            }
        });

        // Banner card click → also navigate to Tasks
        view.findViewById(R.id.bannerCard).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(R.id.nav_calendar);
            }
        });

        // Notification bell click
        view.findViewById(R.id.imgProfile).setOnClickListener(v -> {
            Toast.makeText(getContext(), "Profile", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupInProgressList(View view) {
        RecyclerView rv = view.findViewById(R.id.rvInProgress);
        inProgressAdapter = new InProgressAdapter();

        rv.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rv.setAdapter(inProgressAdapter);

        viewModel.getInProgressProjects().observe(getViewLifecycleOwner(), projects -> {
            inProgressAdapter.setProjects(projects);
            tvInProgressCount.setText(String.valueOf(projects.size()));

            // Get group names for display
            viewModel.getAllGroups().observe(getViewLifecycleOwner(), groups -> {
                Map<Integer, String> groupNameMap = new HashMap<>();
                for (TaskGroup g : groups) {
                    groupNameMap.put(g.getId(), g.getName());
                }
                inProgressAdapter.setGroupNames(groupNameMap);
                inProgressAdapter.notifyDataSetChanged();
            });
        });
    }

    private void setupTaskGroupsList(View view) {
        RecyclerView rv = view.findViewById(R.id.rvTaskGroups);
        taskGroupAdapter = new TaskGroupAdapter();

        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(taskGroupAdapter);

        viewModel.getAllGroups().observe(getViewLifecycleOwner(), groups -> {
            taskGroupAdapter.setGroups(groups);
            tvGroupsCount.setText(String.valueOf(groups.size()));

            // Load task counts and REAL progress in background
            Executors.newSingleThreadExecutor().execute(() -> {
                int[] counts = new int[groups.size()];
                int[] progress = new int[groups.size()];

                for (int i = 0; i < groups.size(); i++) {
                    TaskGroup group = groups.get(i);
                    counts[i] = viewModel.getProjectCountByGroup(group.getId());
                    // Calculate REAL progress from database
                    progress[i] = viewModel.calculateGroupProgress(group.getId());
                }

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        taskGroupAdapter.setTaskCounts(counts);
                        taskGroupAdapter.setProgressValues(progress);
                        taskGroupAdapter.notifyDataSetChanged();
                    });
                }
            });
        });
    }

    private void loadProgressData() {
        Executors.newSingleThreadExecutor().execute(() -> {
            String today = DateUtils.getTodayDate();
            int completed = viewModel.getCompletedTaskCountByDate(today);
            int total = viewModel.getTotalTaskCountByDate(today);
            int progress = total > 0 ? (completed * 100) / total : 0;

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    circularProgress.setProgress(progress);
                    circularProgress.setProgressColor(Color.parseColor("#5F33E1"));
                    circularProgress.setTrackColor(Color.parseColor("#8764FF"));
                    circularProgress.setTextColor(Color.WHITE);
                });
            }
        });
    }
}
