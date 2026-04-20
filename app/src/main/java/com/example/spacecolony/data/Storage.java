package com.example.spacecolony.data;

import com.example.spacecolony.model.CrewMember;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Storage {

    private static Storage instance;
    private HashMap<Integer, CrewMember> crewMap = new HashMap<>();
    private int idCounter = 0;

    private Storage() {}

    public static Storage getInstance() {
        if (instance == null) instance = new Storage();
        return instance;
    }

    public void addCrew(CrewMember cm) {
        crewMap.put(idCounter++, cm);
    }

    // ADD: remove dead crew after mission
    public void removeCrew(CrewMember cm) {
        Integer keyToRemove = null;
        for (Map.Entry<Integer, CrewMember> entry : crewMap.entrySet()) {
            if (entry.getValue() == cm) {
                keyToRemove = entry.getKey();
                break;
            }
        }
        if (keyToRemove != null) crewMap.remove(keyToRemove);
    }

    public HashMap<Integer, CrewMember> getAllCrew() {
        return crewMap;
    }

    // ADD: filter by location (for Quarters/Simulator/MissionControl screens)
    public List<CrewMember> getCrewByLocation(CrewMember.Location location) {
        List<CrewMember> result = new ArrayList<>();
        for (CrewMember cm : crewMap.values()) {
            if (cm.getLocation() == location) result.add(cm);
        }
        return result;
    }
}