package com.nodocivico.app.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.nodocivico.app.data.AppDatabase;
import com.nodocivico.app.data.Reminder;
import com.nodocivico.app.util.ReminderScheduler;
import java.util.List;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) return;
        Log.i("NC.Boot", "Reprogramando recordatorios...");
        new Thread(() -> {
            List<Reminder> pending = AppDatabase.get(ctx).reminderDao().getPending();
            for (Reminder r : pending) {
                if (r.triggerAt > System.currentTimeMillis())
                    ReminderScheduler.schedule(ctx, r);
            }
        }).start();
    }
}
