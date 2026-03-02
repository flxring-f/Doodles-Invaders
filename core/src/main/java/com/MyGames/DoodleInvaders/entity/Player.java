package com.MyGames.DoodleInvaders.entity;

import com.MyGames.DoodleInvaders.Cooldown;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Player {
    int LV,Speed,Base_DMG,XP,Max_XP,Gate_Skill,Max_Gate,Boost_XP,Boost_Gate;
    float FireRate;
    Cooldown cd = new Cooldown();

    int Boost_Damage,Weakness,StunChance,Burn,Knockback,Slow,Boost_Firerate;
    String BulletType;
    String Name_Gate;
    String[] SkillData;
    boolean ActivatedPoison,ActivatedFrost,ActivatedFlame,ActivatedWind,ActivatedElectric;
    Tower town;
    Array<Bullet> bulletArray;
    public Player(){
        LV = 1;
        Speed = 10;
        Base_DMG = 10;
        FireRate = 1.0f;
        XP = 0;
        Max_XP = 100;
        Gate_Skill = 0;
        Max_Gate = 100;
        Boost_Firerate = 0;
        Boost_Damage = 0;
        Boost_XP = 0; //as percentage
        Boost_Gate = 0;
        ActivatedElectric = false;
        ActivatedFlame = false;
        ActivatedFrost = false;
        ActivatedPoison = false;
        ActivatedWind = false;
    }

    public float Damage(){
        return Base_DMG * ((100 + Boost_Damage)/100);
    }

    public void setSpeed(){
        Speed += 5;
    }

    public void setDamage(){
        Boost_Damage += 5;
    }

    public void setFirerate(){
        Boost_Firerate += 5;
    }

    public void setXP(){
        XP += 20;
        if (XP > Max_XP){
            XP -= 100;
            Max_XP += 10;
            LV += 1;
            //Trigger SkillCardScreen;
        }
    }

    public void setMP(){
        Gate_Skill += 5*(Boost_Gate/100);
        if (Gate_Skill > 100){
            Gate_Skill = 100;
        }
    }

    public void setBoostXP(){
        Boost_XP += 5;
    }

    public void setBoostGate(){
        Boost_Gate += 5;
    }

    public void setMaxHP(){
        town.MaxHealth += 10;
    }
    
    public void Poison(){
        if (!ActivatedPoison){
            ActivatedPoison = true;
        }
    }
    public void Burn(){
        if (!ActivatedFlame){
            ActivatedFlame = true;
        }
    }
    public void Frost(){
        if (!ActivatedFrost){
            ActivatedFrost = true;
        }
    }
    public void Electric(){
        if (!ActivatedElectric){
            ActivatedElectric = true;
        }
    }
    public void Wind(){
        if (!ActivatedWind){
            ActivatedWind = true;
        }
    }

    public void Common(String x){
        if(x.equals("SpeedBoost")){
            setSpeed();
        }
        else if(x.equals("FirerateUp")){
            setFirerate();
        }
        else{
            setDamage();
        }
    }

    public void Rare(String x){
        if(x.equals("TowerHealth")){
            setMaxHP();
        }
        else if(x.equals("ExpBoost")){
            setBoostXP();
        }
        else{
            setBoostGate();
        }
    }

    public void Epic(String x){
        if(x.equals("Poison")){
            Poison();
        }
        else if(x.equals("Frost")){
            Frost();
        }
        else if(x.equals("Flame")){
            Burn();
        }
        else if(x.equals("Wind")){
            Wind();
        }
        else{
            Electric();
        }
    }

    public void Legendary(String x){
        if (x.equals("Thunderball")){
            Base_DMG = 15;
        }
        else if(x.equals("Laser")){
            Base_DMG = 5;
            FireRate = 0.5f;
        }
        else{
            Base_DMG = 30;
            FireRate = 1.5f;
        }
    }

    public void changeGate(String gate){
        this.Name_Gate = gate;
    }

    public void UseSkill(){
        if(Name_Gate.equals("MinigunSpell")){
            Gate_Skill = 0;
            Boost_Firerate += 35;
            Runnable skill_done = new Runnable(){
                public void run(){
                    Boost_Firerate -= 35;
                }
            };
            cd.startTimer(5,skill_done);
        }
        else if(Name_Gate.equals("SpearSpell")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("BaseRegen")){
            Gate_Skill = 0;
            int hp_regen = town.Health/4;
            if(town.Health + hp_regen > town.MaxHealth){
                town.Health = town.MaxHealth;
            }
            else{
                town.Health += hp_regen;
            }
        }
        else if(Name_Gate.equals("ShockWave")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("AdrenalineRush")){
            Gate_Skill = 0;
            Boost_Damage += 20;
            Boost_Firerate += 20;
            Speed += 10;
            Runnable skill_done = new Runnable() {
                public void run(){
                    Boost_Damage -= 20;
                    Boost_Firerate -= 20;
                    Speed -= 10;
                }
            };
            cd.startTimer(5, skill_done);
        }
        else if(Name_Gate.equals("BaseShield")){
            if(town.ShieldEnable == false){
                town.ShieldEnable = true;
                Gate_Skill = 0;
            }
        }
        else if(Name_Gate.equals("PoisonGas")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("Blizzard")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("RingofFire")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("Tornado")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("ThunderStorm")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("AcornNuke")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("Hyperbeam")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
        else if(Name_Gate.equals("LightningBeam")){
            Gate_Skill = 0;
            //รอทำเรื่อง Hitbox, Knockback กับ ยิงกระสุนก่อน
        }
    }
}
