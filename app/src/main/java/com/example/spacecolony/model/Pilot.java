package com.example.spacecolony.model;
public class Pilot extends CrewMember {
    public Pilot(String name) { super(name, 5, 4, 20); }
    @Override
    public String getSpecialization() { return "Pilot"; }
}