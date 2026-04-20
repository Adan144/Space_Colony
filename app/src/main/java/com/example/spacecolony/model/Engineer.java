package com.example.spacecolony.model;
public class Engineer extends CrewMember {
    public Engineer(String name) { super(name, 6, 3, 19); }
    @Override
    public String getSpecialization() { return "Engineer"; }
}