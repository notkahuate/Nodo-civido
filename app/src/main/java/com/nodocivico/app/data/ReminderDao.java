package com.nodocivico.app.data;

import androidx.room.*;
import java.util.List;

@Dao
public interface ReminderDao {
    @Insert long insert(Reminder r);
    @Delete void delete(Reminder r);
    @Update void update(Reminder r);
    @Query("SELECT * FROM reminders ORDER BY triggerAt ASC") List<Reminder> getAll();
    @Query("SELECT * FROM reminders WHERE fired = 0") List<Reminder> getPending();
}
