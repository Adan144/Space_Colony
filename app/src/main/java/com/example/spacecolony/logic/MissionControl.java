package com.example.spacecolony.logic;

import com.example.spacecolony.model.CrewMember;
import com.example.spacecolony.model.Threat;

public class MissionControl {

    private int missionCounter = 0;

    public String launchMission(CrewMember a, CrewMember b) {

        StringBuilder log = new StringBuilder();

        missionCounter++;

        // Create threat (scaled)
        int threatSkill = 4 + missionCounter;
        int threatRes = 2;
        int threatEnergy = 25;

        Threat threat = new Threat(threatSkill, threatRes, threatEnergy);

        // HEADER
        log.append("=== MISSION START ===\n");
        log.append("Threat: skill: " + threat.getSkill()
                + ", resilience: " + threat.getResilience()
                + ", energy: " + threat.getEnergy() + "\n\n");

        log.append("Crew Member A: " + a.getName()
                + " skill: " + a.getSkill()
                + "; res: " + a.getResilience()
                + "; exp: " + a.getXP()
                + "; energy: " + a.getEnergy() + "/" + a.getMaxEnergy() + "\n");

        log.append("Crew Member B: " + b.getName()
                + " skill: " + b.getSkill()
                + "; res: " + b.getResilience()
                + "; exp: " + b.getXP()
                + "; energy: " + b.getEnergy() + "/" + b.getMaxEnergy() + "\n\n");

        int round = 1;

        // MAIN LOOP
        while (threat.isAlive() && (a.isAlive() || b.isAlive())) {

            log.append("--- Round " + round + " ---\n");

            // ===== CREW A TURN =====
            if (a.isAlive()) {

                int damage = Math.max(0, a.act() - threat.getResilience());
                threat.defend(a.act());

                log.append(a.getName() + " acts against Threat\n");
                log.append("Damage dealt: " + damage + "\n");
                log.append("Threat energy: " + threat.getEnergy() + "\n");

                if (threat.isAlive()) {
                    int tDamage = Math.max(0, threat.act() - a.getResilience());
                    a.defend(threat.act());

                    log.append("Threat retaliates against " + a.getName() + "\n");
                    log.append("Damage dealt: " + tDamage + "\n");
                    log.append(a.getName() + " energy: " + a.getEnergy()
                            + "/" + a.getMaxEnergy() + "\n");
                }
            }

            // ===== CREW B TURN =====
            if (b.isAlive() && threat.isAlive()) {

                int damage = Math.max(0, b.act() - threat.getResilience());
                threat.defend(b.act());

                log.append(b.getName() + " acts against Threat\n");
                log.append("Damage dealt: " + damage + "\n");
                log.append("Threat energy: " + threat.getEnergy() + "\n");

                if (threat.isAlive()) {
                    int tDamage = Math.max(0, threat.act() - b.getResilience());
                    b.defend(threat.act());

                    log.append("Threat retaliates against " + b.getName() + "\n");
                    log.append("Damage dealt: " + tDamage + "\n");
                    log.append(b.getName() + " energy: " + b.getEnergy()
                            + "/" + b.getMaxEnergy() + "\n");
                }
            }

            log.append("\n");
            round++;
        }

        // RESULT
        log.append("=== MISSION COMPLETE ===\n");

        if (!threat.isAlive()) {
            log.append("The threat has been neutralized!\n");

            if (a.isAlive()) {
                a.gainXP(1);
                log.append(a.getName() + " gains 1 experience point. (exp: "
                        + a.getXP() + ")\n");
            }

            if (b.isAlive()) {
                b.gainXP(1);
                log.append(b.getName() + " gains 1 experience point. (exp: "
                        + b.getXP() + ")\n");
            }

        } else {
            log.append("Mission failed. All crew members lost.\n");
        }

        return log.toString();
    }
}