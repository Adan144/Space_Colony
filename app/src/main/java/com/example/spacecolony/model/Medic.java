package com.example.spacecolony.model;
public class Medic extends CrewMember {
    public Medic(String name) { super(name, 7, 2, 18); }
    @Override
    public String getSpecialization() { return "Medic"; }
}
