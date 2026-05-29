package com.nodocivico.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.nodocivico.app.R;
import com.nodocivico.app.data.Reminder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.VH> {
    private final List<Reminder> data;
    public ReminderAdapter(List<Reminder> data) { this.data = data; }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int v) {
        return new VH(LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_reminder, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int p) {
        Reminder r = data.get(p);
        h.title.setText(r.title);
        h.time.setText(new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(new Date(r.triggerAt)));
    }

    @Override public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, time;
        VH(View v) { super(v); title = v.findViewById(R.id.reminderTitle); time = v.findViewById(R.id.reminderTime); }
    }
}
