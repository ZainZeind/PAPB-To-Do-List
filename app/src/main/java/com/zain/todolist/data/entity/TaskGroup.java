package com.zain.todolist.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "task_groups")
public class TaskGroup {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String iconType; // briefcase, person, book, heart
    private String colorHex; // background color hex
    private String badgeColorHex; // progress badge color hex

    public TaskGroup(String name, String iconType, String colorHex, String badgeColorHex) {
        this.name = name;
        this.iconType = iconType;
        this.colorHex = colorHex;
        this.badgeColorHex = badgeColorHex;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getIconType() { return iconType; }
    public void setIconType(String iconType) { this.iconType = iconType; }
    public String getColorHex() { return colorHex; }
    public void setColorHex(String colorHex) { this.colorHex = colorHex; }
    public String getBadgeColorHex() { return badgeColorHex; }
    public void setBadgeColorHex(String badgeColorHex) { this.badgeColorHex = badgeColorHex; }
}
