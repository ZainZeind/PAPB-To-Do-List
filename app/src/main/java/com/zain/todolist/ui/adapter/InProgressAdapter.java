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
import com.zain.todolist.data.entity.Project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InProgressAdapter extends RecyclerView.Adapter<InProgressAdapter.ViewHolder> {

    private List<Project> projects = new ArrayList<>();
    private Map<Integer, String> groupNameMap = new HashMap<>();

    // Background colors for cards
    private final int[] bgColors = {
            Color.parseColor("#E6F3FF"), // blue
            Color.parseColor("#FFE8E1"), // orange
            Color.parseColor("#ECE4FF"), // purple
            Color.parseColor("#FFE6D4"), // warm orange
    };

    // Progress bar colors
    private final int[] progressColors = {
            Color.parseColor("#0087FF"),
            Color.parseColor("#FF7D53"),
            Color.parseColor("#9160F4"),
            Color.parseColor("#FF9141"),
    };

    public void setProjects(List<Project> projects) {
        this.projects = projects;
        notifyDataSetChanged();
    }

    public void setGroupNames(Map<Integer, String> names) {
        this.groupNameMap = names;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_in_progress, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Project project = projects.get(position);
        int colorIndex = position % bgColors.length;

        // Set card background
        holder.cardContainer.setBackgroundColor(bgColors[colorIndex]);
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(bgColors[colorIndex]);
        cardBg.setCornerRadius(holder.itemView.getContext().getResources().getDimension(R.dimen.radius_lg));
        holder.cardContainer.setBackground(cardBg);

        // Category using HashMap (safe, no crash)
        String category = groupNameMap.containsKey(project.getGroupId())
                ? groupNameMap.get(project.getGroupId()) : "Project";
        holder.tvCategory.setText(category);

        // Title
        holder.tvProjectName.setText(project.getName());

        // Progress bar
        ViewGroup.LayoutParams params = holder.progressBar.getLayoutParams();
        int cardWidth = (int) (170 * holder.itemView.getContext().getResources().getDisplayMetrics().density);
        params.width = (int) (cardWidth * (project.getProgress() / 100f));
        holder.progressBar.setLayoutParams(params);

        GradientDrawable progressBg = new GradientDrawable();
        progressBg.setColor(progressColors[colorIndex]);
        progressBg.setCornerRadius(6f);
        holder.progressBar.setBackground(progressBg);
    }

    @Override
    public int getItemCount() {
        return projects.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        View cardContainer;
        TextView tvCategory;
        TextView tvProjectName;
        View progressBar;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardContainer = itemView.findViewById(R.id.cardContainer);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvProjectName = itemView.findViewById(R.id.tvProjectName);
            progressBar = itemView.findViewById(R.id.progressBar);
        }
    }
}
