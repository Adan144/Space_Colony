package com.example.spacecolony.model;

public abstract class CrewMember {
    protected String name;
    protected int skill;
    protected int resilience;
    protected int energy;
    protected int maxEnergy;
    protected int experience;

    // ADD: location tracking
    public enum Location { QUARTERS, SIMULATOR, MISSION_CONTROL }
    private Location location = Location.QUARTERS;

    public CrewMember(String name, int skill, int resilience, int maxEnergy) {
        this.name = name;
        this.skill = skill;
        this.resilience = resilience;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.experience = 0;
    }

    // ADD: abstract method forces each subclass to declare its type (polymorphism)
    public abstract String getSpecialization();

    public int act() {
        return skill + experience;
    }

    public void defend(int damage) {
        int finalDamage = Math.max(0, damage - resilience);
        energy -= finalDamage;
        if (energy < 0) energy = 0;
    }

    public boolean isAlive() { return energy > 0; }
    public void gainXP(int xp) { experience += xp; }

    public void restore() { energy = maxEnergy; }

    public String getName() { return name; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }
    public int getSkill() { return skill; }
    public int getResilience() { return resilience; }
    public int getXP() { return experience; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

    // Convenience display: e.g. "Pilot(Nova)"
    public String getDisplayName() { return getSpecialization() + "(" + name + ")"; }
}