package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;

public class CreateReportFragment extends Fragment {

    private static final String[] CATEGORIES = {"Alumbrado", "Aseo", "Seguridad", "Servicios"};
    private static final String[] PRIORITIES = {"Baja", "Media", "Alta"};

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_createreport, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        Spinner cat = v.findViewById(R.id.spCategory);
        Spinner prio = v.findViewById(R.id.spPriority);
        cat.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, CATEGORIES));
        prio.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, PRIORITIES));

        EditText titleInput = v.findViewById(R.id.inputTitle);
        EditText desc = v.findViewById(R.id.inputDesc);
        EditText location = v.findViewById(R.id.inputLocation);
        Button save = v.findViewById(R.id.btnSave);

        save.setOnClickListener(view -> {
            String title = titleInput.getText().toString().trim();
            String d = desc.getText().toString().trim();
            if (title.isEmpty()) { titleInput.setError("Obligatorio"); return; }
            if (d.isEmpty()) { desc.setError("Obligatorio"); return; }
            
            com.nodocivico.app.data.Report r = new com.nodocivico.app.data.Report();
            r.title = title;
            r.description = d;
            r.category = (String) cat.getSelectedItem();
            r.priority = (String) prio.getSelectedItem();
            r.location = location.getText().toString().trim();
            r.status = "OPEN";
            r.createdAt = System.currentTimeMillis();
            r.synced = false;
            new Thread(() -> {
                new com.nodocivico.app.data.ReportRepository(requireContext()).insert(r);
                requireActivity().runOnUiThread(() -> {
                    android.widget.Toast.makeText(getContext(), "Reporte guardado", android.widget.Toast.LENGTH_SHORT).show();
                    NavHostFragment.findNavController(this).popBackStack();
                });
            }).start();
        });
    }
}
