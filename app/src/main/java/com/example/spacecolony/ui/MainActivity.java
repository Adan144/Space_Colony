package com.example.spacecolony.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.CrewMember;

public class MainActivity extends AppCompatActivity {

    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSummary = findViewById(R.id.tvSummary);

        Button btnRecruit  = findViewById(R.id.btnRecruit);
        Button btnQuarters = findViewById(R.id.btnQuarters);
        Button btnSimulator = findViewById(R.id.btnSimulator);
        Button btnMission  = findViewById(R.id.btnMission);

        btnRecruit.setOnClickListener(v ->
                startActivity(new Intent(this, RecruitActivity.class)));
        btnQuarters.setOnClickListener(v ->
                startActivity(new Intent(this, QuartersActivity.class)));
        btnSimulator.setOnClickListener(v ->
                startActivity(new Intent(this, SimulatorActivity.class)));
        btnMission.setOnClickListener(v ->
                startActivity(new Intent(this, MissionActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // ADDED: updates crew counts every time user returns to home screen
        int q = Storage.getInstance().getCrewByLocation(CrewMember.Location.QUARTERS).size();
        int s = Storage.getInstance().getCrewByLocation(CrewMember.Location.SIMULATOR).size();
        int m = Storage.getInstance().getCrewByLocation(CrewMember.Location.MISSION_CONTROL).size();
        tvSummary.setText("Quarters: " + q + "  |  Simulator: " + s + "  |  Mission Control: " + m);
    }
}