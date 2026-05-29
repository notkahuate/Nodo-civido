package com.nodocivico.app.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.nodocivico.app.R;

public class SettingsFragment extends Fragment {
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        Spinner theme = v.findViewById(R.id.spTheme);
        Spinner notif = v.findViewById(R.id.spNotif);
        Spinner filter = v.findViewById(R.id.spFilter);

        theme.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item,
            new String[]{"Sistema", "Claro", "Oscuro"}));
        notif.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item,
            new String[]{"Activas", "Silenciosas", "Desactivadas"}));
        filter.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item,
            new String[]{"Todos", "Abiertos", "En proceso", "Cerrados"}));

        SharedPreferences sp = requireContext().getSharedPreferences("nc", 0);
        theme.setSelection(sp.getInt("theme", 0));
        notif.setSelection(sp.getInt("notif", 0));
        filter.setSelection(sp.getInt("filter", 0));

        v.findViewById(R.id.btnSavePrefs).setOnClickListener(view -> {
            sp.edit()
                .putInt("theme", theme.getSelectedItemPosition())
                .putInt("notif", notif.getSelectedItemPosition())
                .putInt("filter", filter.getSelectedItemPosition())
                .apply();
            Toast.makeText(getContext(), "Preferencias guardadas", Toast.LENGTH_SHORT).show();
        });
    }
}
