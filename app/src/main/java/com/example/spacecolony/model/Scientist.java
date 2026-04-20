package com.example.spacecolony.model;
public class Scientist extends CrewMember {
    public Scientist(String name) { super(name, 8, 1, 17); }
    @Override
    public String getSpecialization() { return "Scientist"; }
}