package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;

public class ReportListFragment extends Fragment {
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_reportlist, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        com.nodocivico.app.data.ReportRepository repo = new com.nodocivico.app.data.ReportRepository(requireContext());
        androidx.recyclerview.widget.RecyclerView rv = v.findViewById(R.id.recycler);
        rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext()));

        new Thread(() -> {
            java.util.List<com.nodocivico.app.data.Report> all = repo.getAll();
            java.util.List<ReportRow> rows = new java.util.ArrayList<>();
            for (com.nodocivico.app.data.Report r : all) {
                String letter = r.title == null || r.title.isEmpty() ? "·" : r.title.substring(0, 1).toUpperCase();
                rows.add(new ReportRow(r.id, letter, r.title,
                    r.category + " · " + r.priority, r.status));
            }
            requireActivity().runOnUiThread(() -> {
                rv.setAdapter(new ReportAdapter(rows, id -> {
                    Bundle b = new Bundle();
                    b.putInt("reportId", id);
                    NavHostFragment.findNavController(this)
                        .navigate(R.id.reportDetailFragment, b);
                }));
                v.findViewById(R.id.emptyState).setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
            });
        }).start();
    }
}
