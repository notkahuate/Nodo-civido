package com.nodocivico.app.util;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.nodocivico.app.data.Reminder;
import com.nodocivico.app.receivers.ReminderReceiver;

public class ReminderScheduler {
    public static void schedule(Context ctx, Reminder r) {
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        Intent i = new Intent(ctx, ReminderReceiver.class);
        i.putExtra("reminderId", r.id);
        i.putExtra("title", r.title);
        PendingIntent pi = PendingIntent.getBroadcast(ctx, r.id, i,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        am.set(AlarmManager.RTC_WAKEUP, r.triggerAt, pi);
    }
}
