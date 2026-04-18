package com.example.spacecolony.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.logic.MissionControl;
import com.example.spacecolony.model.CrewMember;

import java.util.ArrayList;
import java.util.List;

public class MissionActivity extends AppCompatActivity {

    private TextView txtLog;
    private Button btnStartMission;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mission);

        txtLog = findViewById(R.id.txtLog);
        btnStartMission = findViewById(R.id.btnStartMission);

        btnStartMission.setOnClickListener(v -> startMission());
    }

    private void startMission() {

        // Get crew list from storage
        List<CrewMember> crewList =
                new ArrayList<>(Storage.getInstance().getAllCrew().values());

        // Check if enough crew
        if (crewList.size() < 2) {
            Toast.makeText(this, "You need at least 2 crew members!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Select first two crew members
        CrewMember a = crewList.get(0);
        CrewMember b = crewList.get(1);

        // Run mission
        MissionControl mc = new MissionControl();
        String result = mc.launchMission(a, b);

        // Show result
        txtLog.setText(result);
    }
}