package com.MyGames.DoodleInvaders.entity.data;

public class Entity {

    int HP = 50, DMG = 10, Def_Speed = 10, Weakness = 0, burn, Speed, XP = 25;

    public Entity(int hp, int dmg, int spd, int xp) {
        this.HP += hp;
        this.DMG += dmg;
        this.Def_Speed += spd;
        this.XP += xp;
    }
}
