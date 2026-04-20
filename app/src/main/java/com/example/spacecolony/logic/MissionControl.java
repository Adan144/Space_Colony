package com.example.spacecolony.logic;

import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.CrewMember;
import com.example.spacecolony.model.Threat;

import java.util.ArrayList;
import java.util.List;

public class MissionControl {

    private static int missionCounter = 0;

    // Holds the result of one round for animation
    public static class RoundResult {
        public String log;
        public int energyA;
        public int energyB;
        public int energyThreat;
        public int maxEnergyA;
        public int maxEnergyB;
        public int maxEnergyThreat;
        public boolean missionOver;
        public boolean missionWon;

        public RoundResult(String log, int eA, int eB, int eThreat,
                           int mA, int mB, int mT,
                           boolean over, boolean won) {
            this.log = log;
            this.energyA = eA;
            this.energyB = eB;
            this.energyThreat = eThreat;
            this.maxEnergyA = mA;
            this.maxEnergyB = mB;
            this.maxEnergyThreat = mT;
            this.missionOver = over;
            this.missionWon = won;
        }
    }

    // Original method (kept for compatibility)
    public String launchMission(CrewMember a, CrewMember b) {
        StringBuilder log = new StringBuilder();
        missionCounter++;

        int threatSkill = 4 + missionCounter;
        Threat threat = new Threat(threatSkill, 2, 25);

        log.append("=== MISSION START ===\n");
        log.append("Threat: skill=" + threat.getSkill()
                + ", res=" + threat.getResilience()
                + ", energy=" + threat.getEnergy() + "/" + threat.getMaxEnergy() + "\n\n");

        log.append(a.getDisplayName()
                + " skill=" + a.getSkill()
                + "; res=" + a.getResilience()
                + "; exp=" + a.getXP()
                + "; energy=" + a.getEnergy() + "/" + a.getMaxEnergy() + "\n");

        log.append(b.getDisplayName()
                + " skill=" + b.getSkill()
                + "; res=" + b.getResilience()
                + "; exp=" + b.getXP()
                + "; energy=" + b.getEnergy() + "/" + b.getMaxEnergy() + "\n\n");

        int round = 1;

        while (threat.isAlive() && (a.isAlive() || b.isAlive())) {
            log.append("--- Round " + round + " ---\n");

            if (a.isAlive()) {
                int attackA = a.act();
                int damageToThreat = Math.max(0, attackA - threat.getResilience());
                threat.defend(attackA);
                log.append(a.getDisplayName() + " acts: damage " + damageToThreat
                        + " → Threat energy: " + threat.getEnergy() + "/" + threat.getMaxEnergy() + "\n");

                if (threat.isAlive()) {
                    int threatAttack = threat.act();
                    int damageToA = Math.max(0, threatAttack - a.getResilience());
                    a.defend(threatAttack);
                    log.append("Threat retaliates: damage " + damageToA
                            + " → " + a.getDisplayName()
                            + " energy: " + a.getEnergy() + "/" + a.getMaxEnergy() + "\n");
                }
            }

            if (b.isAlive() && threat.isAlive()) {
                int attackB = b.act();
                int damageToThreat = Math.max(0, attackB - threat.getResilience());
                threat.defend(attackB);
                log.append(b.getDisplayName() + " acts: damage " + damageToThreat
                        + " → Threat energy: " + threat.getEnergy() + "/" + threat.getMaxEnergy() + "\n");

                if (threat.isAlive()) {
                    int threatAttack = threat.act();
                    int damageToB = Math.max(0, threatAttack - b.getResilience());
                    b.defend(threatAttack);
                    log.append("Threat retaliates: damage " + damageToB
                            + " → " + b.getDisplayName()
                            + " energy: " + b.getEnergy() + "/" + b.getMaxEnergy() + "\n");
                }
            }

            log.append("\n");
            round++;
        }

        if (!threat.isAlive()) {
            log.append("=== MISSION COMPLETE ===\n");
            log.append("The threat has been neutralized!\n");
            if (a.isAlive()) {
                a.gainXP(1);
                log.append(a.getDisplayName() + " gains 1 XP. (exp: " + a.getXP() + ")\n");
            } else {
                Storage.getInstance().removeCrew(a);
                log.append(a.getDisplayName() + " was lost in battle.\n");
            }
            if (b.isAlive()) {
                b.gainXP(1);
                log.append(b.getDisplayName() + " gains 1 XP. (exp: " + b.getXP() + ")\n");
            } else {
                Storage.getInstance().removeCrew(b);
                log.append(b.getDisplayName() + " was lost in battle.\n");
            }
        } else {
            log.append("=== MISSION FAILED ===\n");
            log.append("All crew members lost.\n");
            Storage.getInstance().removeCrew(a);
            Storage.getInstance().removeCrew(b);
        }

        return log.toString();
    }

    // Animated method — returns one RoundResult per round for live UI updates
    public List<RoundResult> launchMissionAnimated(CrewMember a, CrewMember b) {
        List<RoundResult> rounds = new ArrayList<>();
        missionCounter++;

        int threatSkill = 4 + missionCounter;
        Threat threat = new Threat(threatSkill, 2, 25);

        int round = 1;

        while (threat.isAlive() && (a.isAlive() || b.isAlive())) {
            StringBuilder log = new StringBuilder();
            log.append("--- Round " + round + " ---\n");

            if (a.isAlive()) {
                int attackA = a.act();
                int damageToThreat = Math.max(0, attackA - threat.getResilience());
                threat.defend(attackA);
                log.append(a.getDisplayName() + " deals " + damageToThreat
                        + " dmg → Threat: " + threat.getEnergy() + "/" + threat.getMaxEnergy() + "\n");

                if (threat.isAlive()) {
                    int threatAttack = threat.act();
                    int damageToA = Math.max(0, threatAttack - a.getResilience());
                    a.defend(threatAttack);
                    log.append("Threat hits " + a.getDisplayName() + " for " + damageToA
                            + " → HP: " + a.getEnergy() + "/" + a.getMaxEnergy() + "\n");
                }
            }

            if (b.isAlive() && threat.isAlive()) {
                int attackB = b.act();
                int damageToThreat = Math.max(0, attackB - threat.getResilience());
                threat.defend(attackB);
                log.append(b.getDisplayName() + " deals " + damageToThreat
                        + " dmg → Threat: " + threat.getEnergy() + "/" + threat.getMaxEnergy() + "\n");

                if (threat.isAlive()) {
                    int threatAttack = threat.act();
                    int damageToB = Math.max(0, threatAttack - b.getResilience());
                    b.defend(threatAttack);
                    log.append("Threat hits " + b.getDisplayName() + " for " + damageToB
                            + " → HP: " + b.getEnergy() + "/" + b.getMaxEnergy() + "\n");
                }
            }

            boolean over = !threat.isAlive() || (!a.isAlive() && !b.isAlive());
            boolean won  = !threat.isAlive();

            rounds.add(new RoundResult(
                    log.toString(),
                    a.getEnergy(), b.getEnergy(), threat.getEnergy(),
                    a.getMaxEnergy(), b.getMaxEnergy(), threat.getMaxEnergy(),
                    over, won
            ));

            round++;
        }

        // Award XP / remove dead crew after all rounds computed
        if (!threat.isAlive()) {
            if (a.isAlive()) a.gainXP(1);
            else Storage.getInstance().removeCrew(a);
            if (b.isAlive()) b.gainXP(1);
            else Storage.getInstance().removeCrew(b);
        } else {
            Storage.getInstance().removeCrew(a);
            Storage.getInstance().removeCrew(b);
        }

        return rounds;
    }
}