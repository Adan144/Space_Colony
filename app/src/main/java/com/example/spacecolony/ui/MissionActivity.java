package com.example.spacecolony.ui;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.logic.MissionControl;
import com.example.spacecolony.model.CrewMember;

import java.util.List;

public class MissionActivity extends AppCompatActivity {

    private CrewAdapter adapter;
    private List<CrewMember> list;
    private TextView txtLog;

    private View layoutBars;
    private ProgressBar barA, barB, barThreat;
    private TextView tvNameA, tvNameB, tvNameThreat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mission);

        RecyclerView recycler  = findViewById(R.id.recyclerCrew);
        Button btnStartMission = findViewById(R.id.btnStartMission);
        Button btnToQuarters   = findViewById(R.id.btnToQuarters);
        txtLog                 = findViewById(R.id.txtLog);
        layoutBars             = findViewById(R.id.layoutBars);
        barA                   = findViewById(R.id.barA);
        barB                   = findViewById(R.id.barB);
        barThreat              = findViewById(R.id.barThreat);
        tvNameA                = findViewById(R.id.tvNameA);
        tvNameB                = findViewById(R.id.tvNameB);
        tvNameThreat           = findViewById(R.id.tvNameThreat);

        list = Storage.getInstance().getCrewByLocation(CrewMember.Location.MISSION_CONTROL);
        adapter = new CrewAdapter(list);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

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
            list.addAll(Storage.getInstance().getCrewByLocation(CrewMember.Location.MISSION_CONTROL));
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Crew returned to Quarters", Toast.LENGTH_SHORT).show();
        });

        btnStartMission.setOnClickListener(v -> {
            List<CrewMember> selected = adapter.getSelectedCrew();
            if (selected.size() != 2) {
                Toast.makeText(this, "Select exactly 2 crew members!", Toast.LENGTH_SHORT).show();
                return;
            }

            CrewMember a = selected.get(0);
            CrewMember b = selected.get(1);

            tvNameA.setText(a.getDisplayName() + " HP");
            tvNameB.setText(b.getDisplayName() + " HP");
            tvNameThreat.setText("Threat HP");

            setBar(barA,      100, 100);
            setBar(barB,      100, 100);
            setBar(barThreat, 100, 100);
            layoutBars.setVisibility(View.VISIBLE);

            txtLog.setText("=== MISSION STARTING ===\n\n");
            btnStartMission.setEnabled(false);

            MissionControl mc = new MissionControl();
            List<MissionControl.RoundResult> rounds = mc.launchMissionAnimated(a, b);

            Handler handler = new Handler();
            for (int i = 0; i < rounds.size(); i++) {
                final MissionControl.RoundResult round = rounds.get(i);
                final boolean isLast = (i == rounds.size() - 1);
                final int delayMs = i * 1200;

                handler.postDelayed(() -> {
                    txtLog.append(round.log + "\n");

                    setBar(barA,      round.energyA,      round.maxEnergyA);
                    setBar(barB,      round.energyB,      round.maxEnergyB);
                    setBar(barThreat, round.energyThreat, round.maxEnergyThreat);

                    if (isLast) {
                        if (round.missionWon) {
                            txtLog.append("=== MISSION COMPLETE ===\n");
                            txtLog.append("The threat has been neutralized!\n");
                        } else {
                            txtLog.append("=== MISSION FAILED ===\n");
                            txtLog.append("All crew members lost.\n");
                        }
                        list.clear();
                        list.addAll(Storage.getInstance()
                                .getCrewByLocation(CrewMember.Location.MISSION_CONTROL));
                        adapter.notifyDataSetChanged();
                        btnStartMission.setEnabled(true);
                    }
                }, delayMs);
            }
        });
    }

    // FIXED: uses setProgressTintList(ColorStateList) instead of setProgressTint(int)
    private void setBar(ProgressBar bar, int current, int max) {
        if (max <= 0) return;
        int percent = (current * 100) / max;
        bar.setProgress(Math.max(0, percent));

        int color;
        if (percent <= 0) {
            color = Color.GRAY;
        } else if (percent < 30) {
            color = Color.RED;
        } else if (percent < 60) {
            color = Color.YELLOW;
        } else {
            color = Color.GREEN;
        }

        bar.setProgressTintList(ColorStateList.valueOf(color));
    }
}