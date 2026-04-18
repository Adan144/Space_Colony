package com.example.spacecolony.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.*;

public class RecruitActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recruit);

        EditText nameInput = findViewById(R.id.editName);
        Spinner spinner = findViewById(R.id.spinnerType);
        Button btnCreate = findViewById(R.id.btnCreate);

        // Spinner values
        String[] types = {"Pilot", "Engineer", "Medic", "Scientist", "Soldier"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                types
        );

        spinner.setAdapter(adapter);

        btnCreate.setOnClickListener(v -> {

            String name = nameInput.getText().toString();
            String type = spinner.getSelectedItem().toString();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter name!", Toast.LENGTH_SHORT).show();
                return;
            }

            CrewMember cm;

            switch (type) {
                case "Pilot":
                    cm = new Pilot(name);
                    break;
                case "Engineer":
                    cm = new Engineer(name);
                    break;
                case "Medic":
                    cm = new Medic(name);
                    break;
                case "Scientist":
                    cm = new Scientist(name);
                    break;
                default:
                    cm = new Soldier(name);
                    break;
            }

            Storage.getInstance().addCrew(cm);

            Toast.makeText(this, "Crew Created!", Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}