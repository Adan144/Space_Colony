package com.example.spacecolony.model;

public class Threat {
    private int skill;
    private int resilience;
    private int energy;

    public int getEnergy() { return energy; }
    public int getSkill() { return skill; }
    public int getResilience() { return resilience; }

    public Threat(int skill, int resilience, int energy) {
        this.skill = skill;
        this.resilience = resilience;
        this.energy = energy;
    }

    public int act() {
        return skill;
    }

    public void defend(int damage) {
        int finalDamage = Math.max(0, damage - resilience);
        energy -= finalDamage;
    }

    public boolean isAlive() {
        return energy > 0;
    }
}