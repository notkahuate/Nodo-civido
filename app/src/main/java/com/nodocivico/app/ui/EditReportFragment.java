package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;
import com.nodocivico.app.data.Report;
import com.nodocivico.app.data.ReportRepository;

public class EditReportFragment extends Fragment {

    private static final String[] CATS = {"Alumbrado", "Aseo", "Seguridad", "Servicios"};
    private static final String[] PRIO = {"Baja", "Media", "Alta"};

    private int reportId;
    private Report current;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_editreport, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        if (getArguments() != null) reportId = getArguments().getInt("reportId", 0);

        Spinner cat = v.findViewById(R.id.spCategory);
        Spinner prio = v.findViewById(R.id.spPriority);
        cat.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, CATS));
        prio.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, PRIO));

        EditText title = v.findViewById(R.id.inputTitle);
        EditText desc = v.findViewById(R.id.inputDesc);
        EditText loc = v.findViewById(R.id.inputLocation);
        Button btn = v.findViewById(R.id.btnSave);

        ReportRepository repo = new ReportRepository(requireContext());
        new Thread(() -> {
            current = repo.getById(reportId);
            if (current == null) return;
            requireActivity().runOnUiThread(() -> {
                title.setText(current.title);
                desc.setText(current.description);
                loc.setText(current.location);
                cat.setSelection(java.util.Arrays.asList(CATS).indexOf(current.category));
                prio.setSelection(java.util.Arrays.asList(PRIO).indexOf(current.priority));
            });
        }).start();

        btn.setOnClickListener(view -> {
            if (current == null) return;
            String t = title.getText().toString().trim();
            if (t.isEmpty()) { title.setError("Obligatorio"); return; }
            current.title = t;
            current.description = desc.getText().toString().trim();
            current.location = loc.getText().toString().trim();
            current.category = (String) cat.getSelectedItem();
            current.priority = (String) prio.getSelectedItem();
            current.synced = false;
            new Thread(() -> {
                repo.update(current);
                requireActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Actualizado", Toast.LENGTH_SHORT).show();
                    NavHostFragment.findNavController(this).popBackStack();
                });
            }).start();
        });
    }
}
