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

public class SimulatorActivity extends AppCompatActivity {

    private CrewAdapter adapter;
    private List<CrewMember> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulator);

        RecyclerView recycler = findViewById(R.id.recyclerCrew);
        Button btnTrain = findViewById(R.id.btnTrain);
        Button btnToQuarters = findViewById(R.id.btnToQuarters);

        list = Storage.getInstance().getCrewByLocation(CrewMember.Location.SIMULATOR);
        adapter = new CrewAdapter(list);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        btnTrain.setOnClickListener(v -> {
            List<CrewMember> selected = adapter.getSelectedCrew();
            if (selected.isEmpty()) {
                Toast.makeText(this, "Select crew to train!", Toast.LENGTH_SHORT).show();
                return;
            }
            for (CrewMember cm : selected) cm.gainXP(1);
            adapter.resetSelections(); // FIXED: clear checkboxes after training
            adapter.notifyDataSetChanged();
            Toast.makeText(this, selected.size() + " crew trained! +1 XP", Toast.LENGTH_SHORT).show();
        });

        btnToQuarters.setOnClickListener(v -> {
            List<CrewMember> selected = adapter.getSelectedCrew();
            if (selected.isEmpty()) {
                Toast.makeText(this, "Select crew members first!", Toast.LENGTH_SHORT).show();
                return;
            }
            for (CrewMember cm : selected) {
                cm.restore();
                cm.setLocation(CrewMember.Location.QUARTERS);
            }
            list.clear();
            list.addAll(Storage.getInstance().getCrewByLocation(CrewMember.Location.SIMULATOR));
            adapter.resetSelections(); // FIXED: clear checkboxes after moving
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Crew returned to Quarters (energy restored)", Toast.LENGTH_SHORT).show();
        });
    }
}