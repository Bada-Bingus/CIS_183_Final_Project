package com.example.cis_183_final_project;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

public class Skills implements Serializable {
    private String skillName;
    private int skillLevel;

    public static final ArrayList<String> SKILL_NAMES = new ArrayList<>(Arrays.asList(
            "Attack", "Defence", "Hitpoints", "Magic", "Prayer", "Ranged", "Strength",
            "Farming", "Fishing", "Hunter", "Mining", "Woodcutting", "Cooking", "Crafting",
            "Fletching", "Herblore", "Runecraft", "Smithing", "Agility", "Construction",
            "Firemaking", "Slayer", "Thieving"
    ));

    public Skills(String skillName, int skillLevel) {
        this.skillName = skillName;
        this.setSkillLevel(skillLevel);
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(int skillLevel) {
        if (skillLevel >= 1 && skillLevel <= 99) {
            this.skillLevel = skillLevel;
        } else {
            // Handle invalid level, perhaps default to 1 or throw an exception
            this.skillLevel = 1;
        }
    }

    @Override
    public String toString() {
        return skillName + ": " + skillLevel;
    }
}
