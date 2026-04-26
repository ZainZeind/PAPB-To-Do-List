package com.zain.todolist.ui.adapter;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.zain.todolist.R;
import com.zain.todolist.data.entity.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private List<Task> tasks = new ArrayList<>();
    private Map<Integer, String> projectNameMap = new HashMap<>();

    // Category icon background colors
    private final int[] categoryBgColors = {
            Color.parseColor("#FFE4F2"),
            Color.parseColor("#ECE4FF"),
            Color.parseColor("#FFE6D4"),
            Color.parseColor("#FFF5D4"),
    };

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
        notifyDataSetChanged();
    }

    public void setProjectNames(Map<Integer, String> names) {
        this.projectNameMap = names;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Task task = tasks.get(position);

        // Project name using HashMap (safe, no crash)
        String projectName = projectNameMap.containsKey(task.getProjectId())
                ? projectNameMap.get(task.getProjectId()) : "Project";
        holder.tvProjectName.setText(projectName);

        // Task title
        holder.tvTaskTitle.setText(task.getTitle());

        // Time
        holder.tvTime.setText(task.getTime());

        // Category dot color
        int colorIndex = (task.getProjectId() - 1) % categoryBgColors.length;
        if (colorIndex < 0) colorIndex = 0;
        GradientDrawable dotBg = new GradientDrawable();
        dotBg.setColor(categoryBgColors[colorIndex]);
        dotBg.setCornerRadius(14f);
        holder.categoryDot.setBackground(dotBg);

        // Status badge
        setupStatusBadge(holder.tvStatus, task.getStatus());
    }

    private void setupStatusBadge(TextView badge, String status) {
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(14f);

        switch (status) {
            case Task.STATUS_DONE:
                bg.setColor(Color.parseColor("#EDE8FF"));
                badge.setTextColor(Color.parseColor("#5F33E1"));
                badge.setText("Done");
                break;
            case Task.STATUS_IN_PROGRESS:
                bg.setColor(Color.parseColor("#FFE8E1"));
                badge.setTextColor(Color.parseColor("#FF7D53"));
                badge.setText("In Progress");
                break;
            case Task.STATUS_TODO:
            default:
                bg.setColor(Color.parseColor("#E3F2FF"));
                badge.setTextColor(Color.parseColor("#0087FF"));
                badge.setText("To-do");
                break;
        }
        badge.setBackground(bg);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProjectName;
        TextView tvTaskTitle;
        TextView tvTime;
        TextView tvStatus;
        View categoryDot;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProjectName = itemView.findViewById(R.id.tvProjectName);
            tvTaskTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            categoryDot = itemView.findViewById(R.id.categoryDot);
        }
    }
}
