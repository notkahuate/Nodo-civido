package com.nodocivico.app.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.nodocivico.app.R;

public class LoginFragment extends Fragment {
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        EditText name = v.findViewById(R.id.inputName);
        EditText sector = v.findViewById(R.id.inputSector);
        Button btn = v.findViewById(R.id.btnLogin);

        SharedPreferences sp = requireContext().getSharedPreferences("nc", 0);
        name.setText(sp.getString("user_name", ""));
        sector.setText(sp.getString("user_sector", ""));

        btn.setOnClickListener(view -> {
            String n = name.getText().toString().trim();
            String se = sector.getText().toString().trim();
            if (n.isEmpty() || se.isEmpty()) {
                Toast.makeText(getContext(), "Completa los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            sp.edit().putString("user_name", n).putString("user_sector", se).apply();
            NavHostFragment.findNavController(this).navigate(R.id.homeFragment);
        });
    }
}
