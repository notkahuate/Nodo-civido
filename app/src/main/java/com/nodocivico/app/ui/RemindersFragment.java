package com.nodocivico.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.nodocivico.app.R;
import com.nodocivico.app.data.AppDatabase;
import com.nodocivico.app.data.Reminder;
import java.util.List;

public class RemindersFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle s) {
        return inflater.inflate(R.layout.fragment_reminders, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, Bundle s) {
        EditText title = v.findViewById(R.id.inputReminder);
        EditText mins = v.findViewById(R.id.inputMinutes);
        Button add = v.findViewById(R.id.btnAddReminder);
        RecyclerView rv = v.findViewById(R.id.recyclerReminders);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        Runnable refresh = () -> new Thread(() -> {
            List<Reminder> list = AppDatabase.get(requireContext()).reminderDao().getAll();
            requireActivity().runOnUiThread(() -> rv.setAdapter(new ReminderAdapter(list)));
        }).start();

        refresh.run();

        add.setOnClickListener(view -> {
            String t = title.getText().toString().trim();
            String m = mins.getText().toString().trim();
            if (t.isEmpty() || m.isEmpty()) { Toast.makeText(getContext(), "Completa los campos", Toast.LENGTH_SHORT).show(); return; }
            int minutes;
            try { minutes = Integer.parseInt(m); } catch (Exception e) { return; }
            Reminder r = new Reminder();
            r.title = t;
            r.triggerAt = System.currentTimeMillis() + minutes * 60_000L;
            r.fired = false;
            new Thread(() -> {
                AppDatabase.get(requireContext()).reminderDao().insert(r);
                requireActivity().runOnUiThread(() -> {
                    title.setText(""); mins.setText("");
                    refresh.run();
                    Toast.makeText(getContext(), "Recordatorio creado", Toast.LENGTH_SHORT).show();
                    com.nodocivico.app.util.ReminderScheduler.schedule(requireContext(), r);
                });
            }).start();
        });
    }
}
