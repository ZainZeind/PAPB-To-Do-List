package com.zain.todolist.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.Task;
import com.zain.todolist.data.entity.TaskGroup;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.Executors;

public class DatabaseCallback extends RoomDatabase.Callback {

    private final Context context;

    public DatabaseCallback(Context context) {
        this.context = context;
    }

    @Override
    public void onCreate(@NonNull SupportSQLiteDatabase db) {
        super.onCreate(db);
        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase database = AppDatabase.getDatabase(context);
            populateSampleData(database);
        });
    }

    private void populateSampleData(AppDatabase db) {
        // Create task groups
        TaskGroup office = new TaskGroup("Office Project", "briefcase", "#FFE4F2", "#F478B8");
        TaskGroup personal = new TaskGroup("Personal Project", "person", "#ECE4FF", "#9160F4");
        TaskGroup study = new TaskGroup("Daily Study", "book", "#FFE6D4", "#FF9141");
        TaskGroup health = new TaskGroup("Health & Fitness", "heart", "#FFF5D4", "#FFD02D");

        long officeId = db.taskGroupDao().insert(office);
        long personalId = db.taskGroupDao().insert(personal);
        long studyId = db.taskGroupDao().insert(study);
        long healthId = db.taskGroupDao().insert(health);

        // Create projects
        Project groceryApp = new Project(
                "Grocery shopping app design",
                "This application is designed for super shops. By using this application they can enlist all their products in one place and can deliver. Customers will get a one-stop solution for their daily shopping.",
                (int) officeId, "01 May, 2022", "30 June, 2022", 65, "#0087FF");

        Project uberRedesign = new Project(
                "Uber Eats redesign challenge",
                "Redesign the Uber Eats mobile app with a focus on improving user experience and visual design.",
                (int) personalId, "15 May, 2022", "15 July, 2022", 45, "#FF7D53");

        long groceryId = db.projectDao().insert(groceryApp);
        long uberId = db.projectDao().insert(uberRedesign);

        // Today's date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String today = sdf.format(Calendar.getInstance().getTime());

        // Create tasks for today
        db.taskDao().insert(new Task((int) groceryId, "Market Research", "10:00 AM", Task.STATUS_DONE, today));
        db.taskDao().insert(new Task((int) groceryId, "Competitive Analysis", "12:00 PM", Task.STATUS_IN_PROGRESS, today));
        db.taskDao().insert(new Task((int) uberId, "Create Low-fidelity Wireframe", "07:00 PM", Task.STATUS_TODO, today));
        db.taskDao().insert(new Task((int) studyId, "How to pitch a Design Sprint", "09:00 PM", Task.STATUS_TODO, today));

        // Create some tasks for other days
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -1);
        String yesterday = sdf.format(cal.getTime());
        db.taskDao().insert(new Task((int) groceryId, "User Research Interview", "09:00 AM", Task.STATUS_DONE, yesterday));
        db.taskDao().insert(new Task((int) groceryId, "Create User Personas", "02:00 PM", Task.STATUS_DONE, yesterday));

        cal.add(Calendar.DAY_OF_MONTH, 2); // tomorrow
        String tomorrow = sdf.format(cal.getTime());
        db.taskDao().insert(new Task((int) uberId, "High-fidelity Mockup", "10:00 AM", Task.STATUS_TODO, tomorrow));
        db.taskDao().insert(new Task((int) personalId, "Design System Update", "03:00 PM", Task.STATUS_TODO, tomorrow));
    }
}
