package com.MyGames.DoodleInvaders.entity.data;

public class Entity {

    public int HP = 50, DMG = 10, Def_Speed = 10, Weakness = 0, burn, Speed, XP = 25;
    public int all_HP,all_DMG,all_SPD,all_XP;

    public Entity(int hp, int dmg, int spd, int xp) {
        this.all_HP = hp+HP;
        this.all_DMG = dmg+DMG;
        this.all_SPD = spd+Def_Speed;
        this.all_XP = xp+XP;
    }

    public int getHP(){
        return HP;
    }
}
