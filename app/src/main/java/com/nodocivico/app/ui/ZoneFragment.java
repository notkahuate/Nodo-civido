package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.nodocivico.app.R;
import com.nodocivico.app.data.Report;
import com.nodocivico.app.data.ReportRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZoneFragment extends Fragment {
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_zone, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        LinearLayout list = v.findViewById(R.id.zoneList);
        new Thread(() -> {
            List<Report> all = new ReportRepository(requireContext()).getAll();
            Map<String, Integer> grouped = new HashMap<>();
            for (Report r : all) {
                String key = (r.location == null || r.location.isEmpty()) ? "Sin ubicación" : r.location;
                grouped.merge(key, 1, Integer::sum);
            }
            requireActivity().runOnUiThread(() -> {
                list.removeAllViews();
                if (grouped.isEmpty()) {
                    TextView tv = new TextView(requireContext());
                    tv.setText("Sin datos por ahora");
                    tv.setTextColor(getResources().getColor(R.color.text_muted));
                    list.addView(tv);
                    return;
                }
                for (Map.Entry<String, Integer> e : grouped.entrySet()) {
                    TextView tv = new TextView(requireContext());
                    tv.setText("• " + e.getKey() + " — " + e.getValue() + " reporte(s)");
                    tv.setTextColor(getResources().getColor(R.color.text_main));
                    tv.setPadding(0, 8, 0, 8);
                    list.addView(tv);
                }
            });
        }).start();
    }
}
