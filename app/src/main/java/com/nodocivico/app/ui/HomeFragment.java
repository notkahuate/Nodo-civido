package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;

public class HomeFragment extends Fragment {
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        v.findViewById(R.id.btnNew).setOnClickListener(view ->
            NavHostFragment.findNavController(this).navigate(R.id.createReportFragment));
        v.findViewById(R.id.btnList).setOnClickListener(view ->
            NavHostFragment.findNavController(this).navigate(R.id.reportListFragment));
        v.findViewById(R.id.btnRecordatorios).setOnClickListener(view ->
            NavHostFragment.findNavController(this).navigate(R.id.remindersFragment));
        v.findViewById(R.id.btnZone).setOnClickListener(view ->
            NavHostFragment.findNavController(this).navigate(R.id.zoneFragment));
        v.findViewById(R.id.btnSync).setOnClickListener(view ->
            NavHostFragment.findNavController(this).navigate(R.id.syncFragment));

        com.nodocivico.app.data.ReportRepository repo = new com.nodocivico.app.data.ReportRepository(requireContext());
        new Thread(() -> {
            int total = repo.count();
            int pending = repo.countPendingSync() + repo.countByStatus("OPEN");
            int closed = repo.countByStatus("CLOSED");
            requireActivity().runOnUiThread(() -> {
                ((android.widget.TextView)v.findViewById(R.id.statTotal)).setText(String.valueOf(total));
                ((android.widget.TextView)v.findViewById(R.id.statPending)).setText(String.valueOf(pending));
                ((android.widget.TextView)v.findViewById(R.id.statClosed)).setText(String.valueOf(closed));
            });
        }).start();

        boolean online = com.nodocivico.app.util.NetworkUtil.isOnline(requireContext());
        android.widget.TextView chip = v.findViewById(R.id.syncIndicator);
        if (!online) {
            chip.setText("● Sin conexión");
            chip.setBackgroundResource(R.drawable.bg_chip_warning);
            chip.setTextColor(getResources().getColor(R.color.warning));
        }

    }
}
