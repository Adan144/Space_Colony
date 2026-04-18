package com.example.spacecolony.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.CrewMember;

public class SimulatorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulator);

        Button btnTrain = findViewById(R.id.btnTrain);

        btnTrain.setOnClickListener(v -> {
            for (CrewMember cm : Storage.getInstance().getAllCrew().values()) {
                cm.gainXP(1);
            }
            Toast.makeText(this, "All crew trained!", Toast.LENGTH_SHORT).show();
        });
    }
}