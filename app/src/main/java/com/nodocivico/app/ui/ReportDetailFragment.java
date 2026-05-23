package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;
import com.nodocivico.app.data.Report;
import com.nodocivico.app.data.ReportRepository;

public class ReportDetailFragment extends Fragment {

    private int reportId;
    private Report current;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_reportdetail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        if (getArguments() != null) reportId = getArguments().getInt("reportId", 0);

        ReportRepository repo = new ReportRepository(requireContext());
        new Thread(() -> {
            current = repo.getById(reportId);
            if (current == null) return;
            requireActivity().runOnUiThread(() -> {
                ((TextView)v.findViewById(R.id.detailTitle)).setText(current.title);
                ((TextView)v.findViewById(R.id.detailMeta))
                    .setText(current.category + " · " + current.priority + " · " + current.location);
                ((TextView)v.findViewById(R.id.detailDesc)).setText(current.description);

                TextView st = v.findViewById(R.id.detailStatus);
                applyStatus(st, current.status);
            });
        }).start();

        v.findViewById(R.id.btnEdit).setOnClickListener(view -> {
            Bundle b = new Bundle();
            b.putInt("reportId", reportId);
            NavHostFragment.findNavController(this).navigate(R.id.editReportFragment, b);
        });

        v.findViewById(R.id.btnAdvance).setOnClickListener(view -> {
            if (current == null) return;
            new Thread(() -> {
                if ("OPEN".equals(current.status)) current.status = "IN_PROGRESS";
                else if ("IN_PROGRESS".equals(current.status)) current.status = "CLOSED";
                current.synced = false;
                repo.update(current);
                requireActivity().runOnUiThread(() ->
                    applyStatus(v.findViewById(R.id.detailStatus), current.status));
            }).start();
        });

        v.findViewById(R.id.btnDelete).setOnClickListener(view -> {
            if (current == null) return;
            new Thread(() -> {
                repo.delete(current);
                requireActivity().runOnUiThread(() ->
                    NavHostFragment.findNavController(this).popBackStack());
            }).start();
        });
    }

    private void applyStatus(TextView st, String s) {
        switch (s) {
            case "OPEN":
                st.setText(R.string.status_open);
                st.setBackgroundResource(R.drawable.bg_chip_primary);
                st.setTextColor(getResources().getColor(R.color.primary_dark));
                break;
            case "IN_PROGRESS":
                st.setText(R.string.status_progress);
                st.setBackgroundResource(R.drawable.bg_chip_warning);
                st.setTextColor(getResources().getColor(R.color.warning));
                break;
            default:
                st.setText(R.string.status_closed);
                st.setBackgroundResource(R.drawable.bg_chip_success);
                st.setTextColor(getResources().getColor(R.color.success));
        }
    }
}
