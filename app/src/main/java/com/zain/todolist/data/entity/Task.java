package com.zain.todolist.data.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks",
    indices = {@Index("projectId")},
    foreignKeys = @ForeignKey(
        entity = Project.class,
        parentColumns = "id",
        childColumns = "projectId",
        onDelete = ForeignKey.CASCADE
    ))
public class Task {

    public static final String STATUS_TODO = "To-do";
    public static final String STATUS_IN_PROGRESS = "In Progress";
    public static final String STATUS_DONE = "Done";

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int projectId;
    private String title;
    private String time; // e.g. "10:00 AM"
    private String status; // STATUS_TODO, STATUS_IN_PROGRESS, STATUS_DONE
    private String date; // format: yyyy-MM-dd

    public Task(int projectId, String title, String time, String status, String date) {
        this.projectId = projectId;
        this.title = title;
        this.time = time;
        this.status = status;
        this.date = date;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
