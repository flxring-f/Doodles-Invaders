package com.MyGames.DoodleInvaders.entity;

public class SkillCard {
    private final String[]Common = {"Speed_Boost","Firerate_Boost","Damage_Boost"};
    private final String[]CommonGate = {"EnchantedMagic","Minigun_Spell","Base_Regen"};
    private final String[]Rare = {"Base_HP_Up","EXP_Boost","GateSkill_Boost"};
    private final String[]RareGate = {"Shock_Wave","Adrenaline_Rush","Base_Shield"};
    private final String[]Epic = {"Poison_Magic","Frost_Magic","Flame_Magic","Wind_Magic","Electric_Magic"};
    private final String[]EpicGate = {"PoisonGas","Blizzard","RingOfFire","Tornado","ThunderStorm"};
    private final String[]Legendary = {"ThunderBall","PiercingLaser","ExplosionMagic"};
    private final String[]LegendaryGate = {"AcornNuke","HyperBeam","LightningBeam"};
    // String[] Common,Rare,Epic,Legendary;
    public String[] getCommonSkill(){
        return Common;
    }
    public String[] getRareSkill(){
        return Rare;
    }
    public String[] getEpicSkill(){
        return Epic;
    }
    public String[] getLegendarySkill(){
        return Legendary;
    }

    public String[] getCommonGate(){
        return CommonGate;
    }
    public String[] getRareGate(){
        return RareGate;
    }
    public String[] getEpicGate(){
        return EpicGate;
    }
    public String[] getLegendaryGate(){
        return LegendaryGate;
    }
}
