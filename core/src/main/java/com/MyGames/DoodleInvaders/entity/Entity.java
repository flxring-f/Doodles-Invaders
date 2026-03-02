package com.MyGames.DoodleInvaders.entity;

public class Entity {

    int HP = 50, DMG = 10, Def_Speed = 10, Weakness = 0, burn, Speed, XP = 10;

    public Entity(int hp, int dmg, int spd, int xp) {
        this.HP += hp;
        this.DMG += dmg;
        this.Def_Speed += spd;
        this.XP += xp;
    }
}

class Slime extends Entity {

    public Slime() {
        super(0, 0, 0, 0);
    }

    public Slime(int hp, int dmg, int spd, int xp) {
        super(hp, dmg, spd, xp);
    }
}

class BigSlime extends Slime {

    public BigSlime() {
        super(50, 10, 0, 15);
    }
}

class Fly extends Entity {

    public Fly() {
        super(-20, 0, 5, 5);
    }
}

class Mosquito extends Entity {

    public Mosquito() {
        super(-40, 10, 20, 10);
    }
}

class Snail extends Entity {

    public Snail() {
        super(30, 0, -5, 10);
    }
}

class Amardilo extends Entity {

    public Amardilo() {
        super(30, 10, 0, 15);
    }
}

class Boss extends Entity {

    public Boss() {
        super(1950, 0, -10, 0);
    }
}
