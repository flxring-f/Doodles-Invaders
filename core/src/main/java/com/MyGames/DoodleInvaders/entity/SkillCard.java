package com.MyGames.DoodleInvaders.entity;

public class SkillCard {
    public final String[]Common = {"SpeedBoost","FirerateUp","DamageUp"};
    public final String[]CommonGate = {"EnchantedMagic","MinigunSpell","BaseRegen"};
    public final String[]Rare = {"TowerHealth","ExpBoost","GateSkillBoost"};
    public final String[]RareGate = {"ShockWave","AdrenalineRush","BaseShield"};
    public final String[]Epic = {"Poison","Frost","Flame","Wind","Electric"};
    public final String[]EpicGate = {"PoisonGas","Blizzard","RingofFire","Tornado","ThunderStorm"};
    public final String[]Legendary = {"ThunderBall","PiercingLaser","Explosion"};
    public final String[]LegendaryGate = {"AcornNuke","Hyperbeam","LightningBeam"};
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
