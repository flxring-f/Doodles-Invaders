package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Bullet{
    public Vector2 position = new Vector2();
    public float FireRate;
    public float speed = 500f;
    public float damage;
    public Texture ammo;
    public Hitbox ammobox;
    public boolean active = true;
    public Bullet(float x,float y,float dmg){
        ammo = new Texture("particle/Magic_fire.png");
        this.position.set(x,y);
        this.damage = dmg;
        ammobox = new Hitbox(x, y, ammo.getWidth(), ammo.getHeight());
    }

    public void draw(SpriteBatch batch){
        batch.draw(ammo,position.x,position.y,200,50);
    }
    public void update(float delta){
        position.x += speed *delta;
        if (position.x > Gdx.graphics.getWidth()){
            active = false;
        }
    }
    public boolean checkActive(){
        return active;
    }
}