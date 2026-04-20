package com.example.spacecolony.model;
public class Soldier extends CrewMember {
    public Soldier(String name) { super(name, 9, 0, 16); }
    @Override
    public String getSpecialization() { return "Soldier"; }
}