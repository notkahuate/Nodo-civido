package com.nodocivico.app.util;
import android.content.Context;
import android.util.Log;
import com.nodocivico.app.data.Reminder;

// Placeholder hasta Entregable 3 (BroadcastReceiver + AlarmManager)
public class ReminderScheduler {
    public static void schedule(Context ctx, Reminder r) {
        Log.i("NC.Reminder", "TODO E3: programar alarma para " + r.title + " @ " + r.triggerAt);
    }
}
