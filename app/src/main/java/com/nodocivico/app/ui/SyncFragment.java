package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.nodocivico.app.R;
import com.nodocivico.app.data.ReportRepository;
import com.nodocivico.app.util.NetworkUtil;
import com.nodocivico.app.util.SyncManager;

public class SyncFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_sync, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        TextView status = v.findViewById(R.id.syncStatus);
        TextView counters = v.findViewById(R.id.syncCounters);
        TextView log = v.findViewById(R.id.syncLog);

        refresh(status, counters);

        v.findViewById(R.id.btnSyncNow).setOnClickListener(view -> {
            if (!NetworkUtil.isOnline(requireContext())) {
                log.setText("Sin conexión: la sincronización se hará al reconectar.");
                return;
            }
            log.setText("Sincronizando...");
            SyncManager.syncPending(requireContext(), (sent, failed, msg) -> {
                requireActivity().runOnUiThread(() -> {
                    log.setText("Enviados: " + sent + "   Fallos: " + failed + "\n" + msg);
                    refresh(status, counters);
                });
            });
        });
    }

    private void refresh(TextView status, TextView counters) {
        boolean online = NetworkUtil.isOnline(requireContext());
        status.setText(online ? "Estado: en línea" : "Estado: sin conexión");
        new Thread(() -> {
            ReportRepository repo = new ReportRepository(requireContext());
            int total = repo.count();
            int pending = repo.countPendingSync();
            requireActivity().runOnUiThread(() ->
                counters.setText("Total local: " + total + "   ·   Pendientes: " + pending));
        }).start();
    }
}
