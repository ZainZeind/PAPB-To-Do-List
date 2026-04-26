package com.zain.todolist.ui.addproject;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.zain.todolist.R;
import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.TaskGroup;
import com.zain.todolist.ui.viewmodel.AddProjectViewModel;
import com.zain.todolist.util.DateUtils;

import java.util.Calendar;
import java.util.List;

public class AddProjectActivity extends AppCompatActivity {

    private AddProjectViewModel viewModel;
    private EditText etProjectName, etDescription;
    private TextView tvStartDate, tvEndDate, tvGroupName;
    private int selectedGroupId = -1;
    private List<TaskGroup> groupList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_project);

        viewModel = new ViewModelProvider(this).get(AddProjectViewModel.class);

        // Bind views
        etProjectName = findViewById(R.id.etProjectName);
        etDescription = findViewById(R.id.etDescription);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvEndDate = findViewById(R.id.tvEndDate);
        tvGroupName = findViewById(R.id.tvGroupName);

        // Back button
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Group selector
        findViewById(R.id.groupSelector).setOnClickListener(v -> showGroupPicker());

        // Date pickers
        findViewById(R.id.startDatePicker).setOnClickListener(v -> showDatePicker(tvStartDate));
        findViewById(R.id.endDatePicker).setOnClickListener(v -> showDatePicker(tvEndDate));

        // Change Logo button
        findViewById(R.id.btnChangeLogo).setOnClickListener(v -> {
            Toast.makeText(this, "Logo picker coming soon", Toast.LENGTH_SHORT).show();
        });

        // Add project button
        findViewById(R.id.btnAddProject).setOnClickListener(v -> addProject());

        // Load groups
        viewModel.getAllGroups().observe(this, groups -> {
            groupList = groups;
            if (!groups.isEmpty() && selectedGroupId == -1) {
                selectedGroupId = groups.get(0).getId();
                tvGroupName.setText(groups.get(0).getName());
            }
        });
    }

    private void showGroupPicker() {
        if (groupList == null || groupList.isEmpty()) return;

        String[] names = new String[groupList.size()];
        for (int i = 0; i < groupList.size(); i++) {
            names[i] = groupList.get(i).getName();
        }

        new AlertDialog.Builder(this)
                .setTitle("Select Task Group")
                .setItems(names, (dialog, which) -> {
                    selectedGroupId = groupList.get(which).getId();
                    tvGroupName.setText(groupList.get(which).getName());
                })
                .show();
    }

    private void showDatePicker(TextView target) {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, day);
            target.setText(DateUtils.formatDisplayDate(selected));
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void addProject() {
        String name = etProjectName.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String startDate = tvStartDate.getText().toString();
        String endDate = tvEndDate.getText().toString();

        if (name.isEmpty()) {
            etProjectName.setError("Project name is required");
            return;
        }

        if (selectedGroupId == -1) {
            Toast.makeText(this, "Please select a task group", Toast.LENGTH_SHORT).show();
            return;
        }

        Project project = new Project(name, description, selectedGroupId,
                startDate, endDate, 0, "#0087FF");

        viewModel.insertProject(project);
        Toast.makeText(this, "Project added successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
