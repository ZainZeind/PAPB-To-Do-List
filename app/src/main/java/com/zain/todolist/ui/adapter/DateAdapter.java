package com.zain.todolist.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.zain.todolist.R;
import com.zain.todolist.util.DateUtils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class DateAdapter extends RecyclerView.Adapter<DateAdapter.ViewHolder> {

    public interface OnDateClickListener {
        void onDateClick(String date, int position);
    }

    private List<Calendar> dates = new ArrayList<>();
    private int selectedPosition = -1;
    private OnDateClickListener listener;

    public DateAdapter() {
        // Generate 7 days centered around today
        for (int i = -2; i <= 4; i++) {
            dates.add(DateUtils.getCalendarForDate(i));
        }
        selectedPosition = 2; // today is at index 2
    }

    public void setOnDateClickListener(OnDateClickListener listener) {
        this.listener = listener;
    }

    public String getSelectedDate() {
        if (selectedPosition >= 0 && selectedPosition < dates.size()) {
            return DateUtils.formatDate(dates.get(selectedPosition));
        }
        return DateUtils.getTodayDate();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_date_selector, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Calendar cal = dates.get(position);
        boolean isSelected = position == selectedPosition;

        holder.tvMonth.setText(DateUtils.getMonthName(cal));
        holder.tvDay.setText(String.valueOf(DateUtils.getDayOfMonth(cal)));
        holder.tvDayName.setText(DateUtils.getDayName(cal));

        if (isSelected) {
            holder.dateContainer.setBackgroundResource(R.drawable.bg_date_selected);
            holder.tvMonth.setTextColor(Color.WHITE);
            holder.tvDay.setTextColor(Color.WHITE);
            holder.tvDayName.setTextColor(Color.WHITE);
        } else {
            holder.dateContainer.setBackgroundResource(R.drawable.bg_date_normal);
            holder.tvMonth.setTextColor(Color.parseColor("#24252C"));
            holder.tvDay.setTextColor(Color.parseColor("#24252C"));
            holder.tvDayName.setTextColor(Color.parseColor("#24252C"));
        }

        holder.itemView.setOnClickListener(v -> {
            int oldPos = selectedPosition;
            selectedPosition = holder.getAdapterPosition();
            notifyItemChanged(oldPos);
            notifyItemChanged(selectedPosition);
            if (listener != null) {
                listener.onDateClick(DateUtils.formatDate(cal), selectedPosition);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dates.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout dateContainer;
        TextView tvMonth;
        TextView tvDay;
        TextView tvDayName;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            dateContainer = itemView.findViewById(R.id.dateContainer);
            tvMonth = itemView.findViewById(R.id.tvMonth);
            tvDay = itemView.findViewById(R.id.tvDay);
            tvDayName = itemView.findViewById(R.id.tvDayName);
        }
    }
}
