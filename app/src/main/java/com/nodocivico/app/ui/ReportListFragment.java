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
        androidx.recyclerview.widget.RecyclerView rv = v.findViewById(R.id.recycler);
        rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext()));
    }
}
