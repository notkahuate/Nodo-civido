package com.nodocivico.app.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "reminders")
public class Reminder {
    @PrimaryKey(autoGenerate = true) public int id;
    public String title;
    public long triggerAt;
    public boolean fired;
}
