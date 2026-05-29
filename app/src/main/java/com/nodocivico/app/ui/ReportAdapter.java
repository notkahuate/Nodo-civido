package com.nodocivico.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.nodocivico.app.R;
import java.util.List;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.VH> {

    public interface OnClick { void onItem(int id); }

    private final List<ReportRow> data;
    private final OnClick listener;

    public ReportAdapter(List<ReportRow> data, OnClick listener) {
        this.data = data; this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_report, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        ReportRow r = data.get(pos);
        h.icon.setText(r.iconLetter);
        h.title.setText(r.title);
        h.meta.setText(r.meta);

        switch (r.status) {
            case "OPEN":
                h.status.setText(R.string.status_open);
                h.status.setBackgroundResource(R.drawable.bg_chip_primary);
                h.status.setTextColor(h.itemView.getResources().getColor(R.color.primary_dark));
                break;
            case "IN_PROGRESS":
                h.status.setText(R.string.status_progress);
                h.status.setBackgroundResource(R.drawable.bg_chip_warning);
                h.status.setTextColor(h.itemView.getResources().getColor(R.color.warning));
                break;
            case "CLOSED":
            default:
                h.status.setText(R.string.status_closed);
                h.status.setBackgroundResource(R.drawable.bg_chip_success);
                h.status.setTextColor(h.itemView.getResources().getColor(R.color.success));
        }

        h.itemView.setOnClickListener(v -> listener.onItem(r.id));
    }

    @Override
    public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView icon, title, meta, status;
        VH(@NonNull View v) {
            super(v);
            icon = v.findViewById(R.id.iconLetter);
            title = v.findViewById(R.id.title);
            meta = v.findViewById(R.id.meta);
            status = v.findViewById(R.id.status);
        }
    }
}
