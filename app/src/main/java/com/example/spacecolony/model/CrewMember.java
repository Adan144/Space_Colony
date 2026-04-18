package com.example.spacecolony.model;

public abstract class CrewMember {
    protected String name;
    protected int skill;
    protected int resilience;
    protected int energy;
    protected int maxEnergy;
    protected int experience;

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getSkill() {
        return skill;
    }

    public int getResilience() {
        return resilience;
    }

    public int getXP() {
        return experience;
    }

    public CrewMember(String name, int skill, int resilience, int maxEnergy) {
        this.name = name;
        this.skill = skill;
        this.resilience = resilience;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.experience = 0;
    }

    public int act() {
        return skill + experience;
    }

    public void defend(int damage) {
        int finalDamage = Math.max(0, damage - resilience);
        energy -= finalDamage;
    }

    public boolean isAlive() {
        return energy > 0;
    }

    public void gainXP(int xp) {
        experience += xp;
    }

    public void restore() {
        energy = maxEnergy;
    }

    public String getName() { return name; }
}