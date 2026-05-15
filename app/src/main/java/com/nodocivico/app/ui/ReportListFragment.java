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
        java.util.List<ReportRow> data = new java.util.ArrayList<>();
        data.add(new ReportRow(1, "L", "Luminaria dañada en la calle 12", "Alumbrado · Hace 2h", "OPEN"));
        data.add(new ReportRow(2, "B", "Basura acumulada en parque central", "Aseo · Hace 6h", "IN_PROGRESS"));
        data.add(new ReportRow(3, "F", "Fuga de agua frente al bloque B", "Servicios · Hoy", "CLOSED"));

        androidx.recyclerview.widget.RecyclerView rv = v.findViewById(R.id.recycler);
        rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext()));
        rv.setAdapter(new ReportAdapter(data, id -> {}));
        v.findViewById(R.id.emptyState).setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
