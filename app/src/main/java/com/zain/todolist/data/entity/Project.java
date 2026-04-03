package com.zain.todolist.data.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "projects",
    indices = {@Index("groupId")},
    foreignKeys = @ForeignKey(
        entity = TaskGroup.class,
        parentColumns = "id",
        childColumns = "groupId",
        onDelete = ForeignKey.CASCADE
    ))
public class Project {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String description;
    private int groupId;
    private String startDate; // format: dd MMM, yyyy
    private String endDate;
    private int progress; // 0-100
    private String progressColorHex;

    public Project(String name, String description, int groupId, String startDate, String endDate, int progress, String progressColorHex) {
        this.name = name;
        this.description = description;
        this.groupId = groupId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.progress = progress;
        this.progressColorHex = progressColorHex;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    public String getProgressColorHex() { return progressColorHex; }
    public void setProgressColorHex(String progressColorHex) { this.progressColorHex = progressColorHex; }
}
