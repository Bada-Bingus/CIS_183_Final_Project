package com.example.cis_183_final_project;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class BossDrops implements Serializable {
    private String itemName;
    private String bossName;
    private double dropRarity;

    public static final ArrayList<String> BOSS_NAMES = new ArrayList<>(Arrays.asList(
            "Obor", "Bryophyta", "Amoxliatl", "Royal Titans", "Doom of Mokhaiotl", "Zulrah",
            "Vorkath", "Phantom Muspah", "The Nightmare", "Yama"
    ));

    public static final HashMap<String, ArrayList<String>> BOSS_DROPS = new HashMap<>();
    public static final HashMap<String, Double> DROP_RARITIES = new HashMap<>();

    static {
        BOSS_DROPS.put("Obor", new ArrayList<>(Arrays.asList("Hill Giant Club")));
        BOSS_DROPS.put("Bryophyta", new ArrayList<>(Arrays.asList("Bryphyta's Essence")));
        BOSS_DROPS.put("Amoxliatl", new ArrayList<>(Arrays.asList("Moxi", "Glacial Temotli", "Pendant of Ates", "Frozen Tear")));
        BOSS_DROPS.put("Royal Titans", new ArrayList<>(Arrays.asList("Bran", "Deadeye Prayer Scroll", "Mystic Vigour Prayer Scroll", "Fire Elemental Staff Crown", "Ice Elemental Staff Crown", "Giantsoul Amulet", "Desiccated Page")));
        BOSS_DROPS.put("Doom of Mokhaiotl", new ArrayList<>(Arrays.asList("Dom", "Avernic Treads", "Eye of Ayak", "Mokhaiotl Cloth", "Mokhaiotl Waystone", "Demon Tear")));
        BOSS_DROPS.put("Zulrah", new ArrayList<>(Arrays.asList("Pet Snakeling", "Tanzanite Mutagen", "Magma Mutagen", "Jar of Swamp", "Magic Fang", "Serpentine Visage", "Tanzanite Fang", "Zul-Andra Teleport", "Uncut Onyx", "Zulrah's Scales")));
        BOSS_DROPS.put("Vorkath", new ArrayList<>(Arrays.asList("Vorki", "Vorkath's Head", "Draconic Visage", "Skeletal Visage", "Jar of Decay", "Dragonbone Necklace")));
        BOSS_DROPS.put("Phantom Muspah", new ArrayList<>(Arrays.asList("Muphin", "Venator Shard", "Ancient Icon", "Charged Ice", "Frozen Cache", "Ancient Essence")));
        BOSS_DROPS.put("The Nightmare", new ArrayList<>(Arrays.asList("Little Nightmare", "Inquisitor's Mace", "Inquisitor's Great Helm", "Inquisitor's Hauberk", "Inquisitor's Plateskirt", "Nightmare Staff", "Volatile Orb", "Harmonised Orb", "Eldritch Orb", "Jar of Dreams")));
        BOSS_DROPS.put("Yama", new ArrayList<>(Arrays.asList("Yami", "Soulflame Horn", "Oathplate Helm", "Oathplate Chest", "Oathplate Legs", "Oathplate Shards", "Barrel of Demonic Tallow", "Forgotten Lockbox", "Dossier", "Diabolic Worms", "Chasm Teleport Scroll")));

        DROP_RARITIES.put("Hill Giant Club", 1.0/118.0 * 100);
        DROP_RARITIES.put("Bryphyta's Essence", 1.0/118.0 * 100);
        DROP_RARITIES.put("Moxi", 1.0/3000.0 * 100);
        DROP_RARITIES.put("Glacial Temotli", 1.0/100.0 * 100);
        DROP_RARITIES.put("Pendant of Ates", 1.0/25.0 * 100);
        DROP_RARITIES.put("Frozen Tear", 1.0/3.0 * 100);
        DROP_RARITIES.put("Bran", 1.0/3000.0 * 100);
        DROP_RARITIES.put("Deadeye Prayer Scroll", 1.0/75.0 * 100);
        DROP_RARITIES.put("Mystic Vigour Prayer Scroll", 1.0/75.0 * 100);
        DROP_RARITIES.put("Fire Elemental Staff Crown", 1.0/75.0 * 100);
        DROP_RARITIES.put("Ice Elemental Staff Crown", 1.0/75.0 * 100);
        DROP_RARITIES.put("Giantsoul Amulet", 1.0/16.0 * 100);
        DROP_RARITIES.put("Desiccated Page", 1.0/1.0 * 100);
        DROP_RARITIES.put("Dom", 1.0/500.0 * 100);
        DROP_RARITIES.put("Avernic Treads", 1.0/1300.0 * 100);
        DROP_RARITIES.put("Eye of Ayak", 1.0/1200.0 * 100);
        DROP_RARITIES.put("Mokhaiotl Cloth", 1.0/1100.0 * 100);
        DROP_RARITIES.put("Mokhaiotl Waystone", 1.0/15.0 * 100);
        DROP_RARITIES.put("Demon Tear", 1.0/15.0 * 100);
        DROP_RARITIES.put("Pet Snakeling", 1.0/4000.0 * 100);
        DROP_RARITIES.put("Tanzanite Mutagen", 2.0/13107.0 * 100);
        DROP_RARITIES.put("Magma Mutagen", 2.0/13107.0 * 100);
        DROP_RARITIES.put("Jar of Swamp", 1.0/3000.0 * 100);
        DROP_RARITIES.put("Magic Fang", 2.0/1024.0 * 100);
        DROP_RARITIES.put("Serpentine Visage", 2.0/1024.0 * 100);
        DROP_RARITIES.put("Tanzanite Fang", 2.0/1024.0 * 100);
        DROP_RARITIES.put("Zul-Andra Teleport", 2.0/17.0 * 100);
        DROP_RARITIES.put("Uncut Onyx", 2.0/1024.0 * 100);
        DROP_RARITIES.put("Zulrah's Scales", 1.0/1.0 * 100);
        DROP_RARITIES.put("Vorki", 1.0/3000.0 * 100);
        DROP_RARITIES.put("Vorkath's Head", 1.0/50.0 * 100);
        DROP_RARITIES.put("Draconic Visage", 1.0/5000.0 * 100);
        DROP_RARITIES.put("Skeletal Visage", 1.0/5000.0 * 100);
        DROP_RARITIES.put("Jar of Decay", 1.0/3000.0 * 100);
        DROP_RARITIES.put("Dragonbone Necklace", 1.0/1000.0 * 100);
        DROP_RARITIES.put("Muphin", 1.0/2500.0 * 100);
        DROP_RARITIES.put("Venator Shard", 1.0/100.0 * 100);
        DROP_RARITIES.put("Ancient Icon", 1.0/50.0 * 100);
        DROP_RARITIES.put("Charged Ice", 1.0/1.0 * 100);
        DROP_RARITIES.put("Frozen Cache", 1.0/25.0 * 100);
        DROP_RARITIES.put("Ancient Essence", 1.0/3.0 * 100);
        DROP_RARITIES.put("Little Nightmare", 1.0/1750.0 * 100);
        DROP_RARITIES.put("Inquisitor's Mace", 1.0/600.0 * 100);
        DROP_RARITIES.put("Inquisitor's Great Helm", 1.0/300.0 * 100);
        DROP_RARITIES.put("Inquisitor's Hauberk", 1.0/300.0 * 100);
        DROP_RARITIES.put("Inquisitor's Plateskirt", 1.0/300.0 * 100);
        DROP_RARITIES.put("Nightmare Staff", 1.0/230.0 * 100);
        DROP_RARITIES.put("Volatile Orb", 1.0/700.0 * 100);
        DROP_RARITIES.put("Harmonised Orb", 1.0/700.0 * 100);
        DROP_RARITIES.put("Eldritch Orb", 1.0/700.0 * 100);
        DROP_RARITIES.put("Jar of Dreams", 1.0/2000.0 * 100);
        DROP_RARITIES.put("Yami", 1.0/2500.0 * 100);
        DROP_RARITIES.put("Soulflame Horn", 1.0/300.0 * 100);
        DROP_RARITIES.put("Oathplate Helm", 1.0/600.0 * 100);
        DROP_RARITIES.put("Oathplate Chest", 1.0/600.0 * 100);
        DROP_RARITIES.put("Oathplate Legs", 1.0/600.0 * 100);
        DROP_RARITIES.put("Oathplate Shards", 1.0/17.0 * 100);
        DROP_RARITIES.put("Barrel of Demonic Tallow", 1.0/19.0 * 100);
        DROP_RARITIES.put("Forgotten Lockbox", 1.0/33.0 * 100);
        DROP_RARITIES.put("Dossier", 1.0/12.0 * 100);
        DROP_RARITIES.put("Diabolic Worms", 1.0/14.0 * 100);
        DROP_RARITIES.put("Chasm Teleport Scroll", 1.0/24.0 * 100);
    }

    public BossDrops(String itemName, String bossName) {
        this.itemName = itemName;
        this.bossName = bossName;
        this.dropRarity = DROP_RARITIES.get(itemName);
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getBossName() {
        return bossName;
    }

    public void setBossName(String bossName) {
        this.bossName = bossName;
    }

    public double getDropRarity() {
        return dropRarity;
    }

    public void setDropRarity(double dropRarity) {
        this.dropRarity = dropRarity;
    }

    @Override
    public String toString() {
        return "Item: " + itemName + ", Boss: " + bossName + ", Rarity: " + String.format("%.4f%%", dropRarity);
    }
}
