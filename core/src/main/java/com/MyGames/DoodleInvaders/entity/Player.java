package com.MyGames.DoodleInvaders.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector2;

public class Player {
    int LV,Speed,Base_DMG,XP,Max_XP,Gate_Skill,Max_Gate;
    float FireRate;

    int Boost_Damage,Weakness,StunChance,Burn,Knockback,Slow,Boost_Firerate;
    String BulletType;
    String Name_Gate;
    String[] SkillData;
    boolean ActivatedPoison,ActivatedFrost,ActivatedFlame,ActivatedWind,ActivatedElectric;
    Tower town;
    public Player(){
        LV = 1;
        Speed = 10;
        Base_DMG = 10;
        FireRate = 1.0f;
        XP = 0;
        Max_XP = 10;
        Gate_Skill = 0;
        Max_Gate = 100;
        Boost_Firerate = 0;
        Boost_Damage = 0;
        ActivatedElectric = false;
        ActivatedFlame = false;
        ActivatedFrost = false;
        ActivatedPoison = false;
        ActivatedWind = false;
    }

    private float Damage(){
        return Base_DMG * ((100 + Boost_Damage)/100);
    }

    public void setSpeed(){
        Speed += 5;
    }

    public void setDamage(){
        Boost_Damage += 5;
    }

    public void setFirerate(){
        Boost_Firerate += 0.5f;
    }

    public void setXP(){
        XP += 20;
        if (XP > 100){
            XP -= 100;
            LV += 1;
        }
    }

    public void setMP(){
        Gate_Skill += 20;
        if (Gate_Skill > 100){
            Gate_Skill = 100;
        }
    }

    public void setHP(){
        town.Health += 10;
        if (town.Health > 100){
            town.Health = 100;
        }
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

    public void Legendary(String x){
        if (x.equals("Thunderball")){
            Base_DMG = 15;
        }
        else if(x.equals("Laser")){
            Base_DMG = 5;
            FireRate = 2.5f;
        }
        else{
            Base_DMG = 30;
            FireRate = 0.5f;
        }
    }

    public void changeGate(String gate){
        this.Name_Gate = gate;
    }
}




class Bullet{

}

class Hitbox{

}

class Effect{

}