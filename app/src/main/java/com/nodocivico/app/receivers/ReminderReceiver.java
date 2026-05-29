package com.nodocivico.app.receivers;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.nodocivico.app.R;
import com.nodocivico.app.data.AppDatabase;
import com.nodocivico.app.data.Reminder;

public class ReminderReceiver extends BroadcastReceiver {
    private static final String CH_ID = "nc_reminders";

    @Override
    public void onReceive(Context ctx, Intent intent) {
        int id = intent.getIntExtra("reminderId", 0);
        String title = intent.getStringExtra("title");
        if (title == null) title = "Recordatorio Nodo Cívico";

        NotificationManager nm = (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && nm != null) {
            NotificationChannel ch = new NotificationChannel(CH_ID, "Recordatorios", NotificationManager.IMPORTANCE_DEFAULT);
            nm.createNotificationChannel(ch);
        }
        NotificationCompat.Builder b = new NotificationCompat.Builder(ctx, CH_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Nodo Cívico")
            .setContentText(title)
            .setAutoCancel(true);
        if (nm != null) nm.notify(id, b.build());

        new Thread(() -> {
            Reminder r = null;
            for (Reminder rr : AppDatabase.get(ctx).reminderDao().getPending())
                if (rr.id == id) r = rr;
            if (r != null) { r.fired = true; AppDatabase.get(ctx).reminderDao().update(r); }
        }).start();
    }
}
