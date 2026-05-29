package com.nodocivico.app.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;
import com.nodocivico.app.data.ReportRepository;

public class ProfileFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        SharedPreferences sp = requireContext().getSharedPreferences("nc", 0);
        String name = sp.getString("user_name", "Sin sesión");
        String sector = sp.getString("user_sector", "—");
        ((TextView)v.findViewById(R.id.profileName)).setText(name);
        ((TextView)v.findViewById(R.id.profileSector)).setText("Sector: " + sector);

        new Thread(() -> {
            ReportRepository repo = new ReportRepository(requireContext());
            int total = repo.count();
            int pending = repo.countPendingSync();
            requireActivity().runOnUiThread(() ->
                ((TextView)v.findViewById(R.id.profileStats))
                    .setText("Reportes: " + total + " · Pendientes de sincronizar: " + pending));
        }).start();

        v.findViewById(R.id.btnLogout).setOnClickListener(view -> {
            sp.edit().remove("user_name").remove("user_sector").apply();
            NavHostFragment.findNavController(this).navigate(R.id.loginFragment);
        });
    }
}
