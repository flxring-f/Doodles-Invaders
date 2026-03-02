package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.math.Vector2;

public class Bullet {
    public Vector2 position = new Vector2();
    public float FireRate;
    public float damage;
    public Bullet(float x,float y,float dmg){
        this.position.set(x,y);
        this.damage = dmg;
    }
}
