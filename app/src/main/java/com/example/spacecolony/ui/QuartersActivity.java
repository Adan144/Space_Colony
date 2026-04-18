package com.example.spacecolony.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spacecolony.R;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.CrewMember;

import java.util.ArrayList;
import java.util.List;

public class QuartersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quarters);

        RecyclerView recycler = findViewById(R.id.recyclerCrew);

        List<CrewMember> list =
                new ArrayList<>(Storage.getInstance().getAllCrew().values());

        CrewAdapter adapter = new CrewAdapter(list);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);
    }
}