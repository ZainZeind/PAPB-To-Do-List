package com.zain.todolist.ui.adapter;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.zain.todolist.R;
import com.zain.todolist.data.entity.TaskGroup;
import com.zain.todolist.ui.widget.CircularProgressView;

import java.util.ArrayList;
import java.util.List;

public class TaskGroupAdapter extends RecyclerView.Adapter<TaskGroupAdapter.ViewHolder> {

    public interface OnGroupClickListener {
        void onGroupClick(TaskGroup group);
    }

    private List<TaskGroup> groups = new ArrayList<>();
    private int[] taskCounts;
    private int[] progressValues;
    private OnGroupClickListener listener;

    private final int[] iconResIds = {
            R.drawable.ic_briefcase,
            R.drawable.ic_person,
            R.drawable.ic_book,
            R.drawable.ic_heart
    };

    public void setGroups(List<TaskGroup> groups) {
        this.groups = groups;
        notifyDataSetChanged();
    }

    public void setTaskCounts(int[] counts) {
        this.taskCounts = counts;
    }

    public void setProgressValues(int[] values) {
        this.progressValues = values;
    }

    public void setOnGroupClickListener(OnGroupClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task_group, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TaskGroup group = groups.get(position);

        // Group name
        holder.tvGroupName.setText(group.getName());

        // Task count
        int count = taskCounts != null && position < taskCounts.length ? taskCounts[position] : 0;
        holder.tvTaskCount.setText(count + " Tasks");

        // Icon background color
        GradientDrawable iconBg = new GradientDrawable();
        iconBg.setColor(Color.parseColor(group.getColorHex()));
        iconBg.setCornerRadius(holder.itemView.getContext().getResources().getDimension(R.dimen.radius_sm));
        holder.iconContainer.setBackground(iconBg);

        // Icon
        int iconIndex = position % iconResIds.length;
        holder.ivGroupIcon.setImageResource(iconResIds[iconIndex]);

        // Progress
        int progress = progressValues != null && position < progressValues.length ? progressValues[position] : 0;
        holder.circularProgress.setProgress(progress);
        holder.circularProgress.setProgressColor(Color.parseColor(group.getBadgeColorHex()));
        holder.circularProgress.setTextColor(Color.parseColor("#24252C"));

        // Click
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onGroupClick(group);
        });
    }

    @Override
    public int getItemCount() {
        return groups.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        FrameLayout iconContainer;
        ImageView ivGroupIcon;
        TextView tvGroupName;
        TextView tvTaskCount;
        CircularProgressView circularProgress;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            iconContainer = itemView.findViewById(R.id.iconContainer);
            ivGroupIcon = itemView.findViewById(R.id.ivGroupIcon);
            tvGroupName = itemView.findViewById(R.id.tvGroupName);
            tvTaskCount = itemView.findViewById(R.id.tvTaskCount);
            circularProgress = itemView.findViewById(R.id.circularProgress);
        }
    }
}
