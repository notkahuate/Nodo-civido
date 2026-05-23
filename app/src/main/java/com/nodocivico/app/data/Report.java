package com.nodocivico.app.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "reports")
public class Report {
    @PrimaryKey(autoGenerate = true) public int id;
    public String title;
    public String description;
    public String category;
    public String priority;
    public String location;
    public String status;          // OPEN | IN_PROGRESS | CLOSED
    public long createdAt;
    public boolean synced;
    public String remoteId;
}
