package com.nodocivico.app.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.nodocivico.app.util.NetworkUtil;
import com.nodocivico.app.util.SyncManager;

public class ConnectivityReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent intent) {
        if (NetworkUtil.isOnline(ctx)) {
            Log.i("NC.Net", "Conectividad detectada, intentando sincronizar...");
            SyncManager.syncPending(ctx, (sent, failed, msg) ->
                Log.i("NC.Net", "Sync auto: enviados=" + sent + " fallos=" + failed));
        } else {
            Log.i("NC.Net", "Sin conexión, sincronización pospuesta");
        }
    }
}
