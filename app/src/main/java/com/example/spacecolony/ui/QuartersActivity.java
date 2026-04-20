package com.example.spacecolony.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.CrewMember;

import java.util.List;

public class QuartersActivity extends AppCompatActivity {

    private CrewAdapter adapter;
    private List<CrewMember> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quarters);

        RecyclerView recycler = findViewById(R.id.recyclerCrew);
        Button btnToSimulator = findViewById(R.id.btnToSimulator);
        Button btnToMission = findViewById(R.id.btnToMission);

        list = Storage.getInstance().getCrewByLocation(CrewMember.Location.QUARTERS);
        adapter = new CrewAdapter(list);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        btnToSimulator.setOnClickListener(v -> {
            List<CrewMember> selected = adapter.getSelectedCrew();
            if (selected.isEmpty()) {
                Toast.makeText(this, "Select crew members first!", Toast.LENGTH_SHORT).show();
                return;
            }
            for (CrewMember cm : selected) {
                cm.setLocation(CrewMember.Location.SIMULATOR);
            }
            refreshList();
            Toast.makeText(this, selected.size() + " crew moved to Simulator", Toast.LENGTH_SHORT).show();
        });

        btnToMission.setOnClickListener(v -> {
            List<CrewMember> selected = adapter.getSelectedCrew();
            if (selected.isEmpty()) {
                Toast.makeText(this, "Select crew members first!", Toast.LENGTH_SHORT).show();
                return;
            }
            for (CrewMember cm : selected) {
                cm.setLocation(CrewMember.Location.MISSION_CONTROL);
            }
            refreshList();
            Toast.makeText(this, selected.size() + " crew moved to Mission Control", Toast.LENGTH_SHORT).show();
        });
    }

    // Extracted helper — refreshes list AND resets checkboxes
    private void refreshList() {
        list.clear();
        list.addAll(Storage.getInstance().getCrewByLocation(CrewMember.Location.QUARTERS));
        adapter.resetSelections();
        adapter.notifyDataSetChanged();
    }
}