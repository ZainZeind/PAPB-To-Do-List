package com.zain.todolist.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.zain.todolist.data.dao.ProjectDao;
import com.zain.todolist.data.dao.TaskDao;
import com.zain.todolist.data.dao.TaskGroupDao;
import com.zain.todolist.data.entity.Project;
import com.zain.todolist.data.entity.Task;
import com.zain.todolist.data.entity.TaskGroup;

@Database(entities = {TaskGroup.class, Project.class, Task.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract TaskGroupDao taskGroupDao();
    public abstract ProjectDao projectDao();
    public abstract TaskDao taskDao();

    public static AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "todo_database"
                        )
                        .addCallback(new DatabaseCallback(context))
                        .fallbackToDestructiveMigration()
                        .build();
                }
            }
        }
        return INSTANCE;
    }
}
