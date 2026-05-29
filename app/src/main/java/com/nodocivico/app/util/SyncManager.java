package com.nodocivico.app.util;

import android.content.Context;
import com.nodocivico.app.data.Report;
import com.nodocivico.app.data.ReportRepository;
import com.nodocivico.app.net.ApiClient;
import com.nodocivico.app.net.RemoteReport;
import java.util.List;

public class SyncManager {

    public interface SyncCallback {
        void onResult(int sent, int failed, String message);
    }

    public static void syncPending(Context ctx, SyncCallback cb) {
        new Thread(() -> {
            ReportRepository repo = new ReportRepository(ctx);
            List<Report> pending = repo.getPendingSync();
            int sent = 0, failed = 0;
            for (Report r : pending) {
                try {
                    RemoteReport rr = new RemoteReport();
                    rr.title = r.title;
                    rr.description = r.description;
                    rr.category = r.category;
                    rr.priority = r.priority;
                    rr.location = r.location;
                    rr.status = r.status;
                    rr.createdAt = r.createdAt;
                    retrofit2.Response<RemoteReport> resp = ApiClient.get().create(rr).execute();
                    if (resp.isSuccessful() && resp.body() != null) {
                        r.synced = true;
                        r.remoteId = resp.body().id;
                        repo.update(r);
                        sent++;
                    } else failed++;
                } catch (Exception e) { failed++; }
            }
            cb.onResult(sent, failed, "Procesados " + (sent + failed) + " reportes");
        }).start();
    }
}
