package com.example.spacecolony.data;

import com.example.spacecolony.model.CrewMember;
import java.util.HashMap;

public class Storage {

    private static Storage instance;
    private HashMap<Integer, CrewMember> crewMap;
    private int idCounter = 0;

    private Storage() {
        crewMap = new HashMap<>();
    }

    public static Storage getInstance() {
        if (instance == null) {
            instance = new Storage();
        }
        return instance;
    }

    public void addCrew(CrewMember cm) {
        crewMap.put(idCounter++, cm);
    }

    public HashMap<Integer, CrewMember> getAllCrew() {
        return crewMap;
    }
}