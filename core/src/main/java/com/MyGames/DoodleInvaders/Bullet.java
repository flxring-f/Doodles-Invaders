package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;

public class Bullet {

    public Vector2 position = new Vector2();
    public float FireRate;
    public float speed = 500f;
    public float damage;
    public TextureAtlas.AtlasRegion ammo;
    public Hitbox ammobox;
    public boolean active = true;
    private boolean stop;
    private String name = "";

    public Bullet(float x, float y, float dmg,String name) {
        if(name.equals("MagicNormal")){
            ammo = Main.atlas.findRegion("MagicNormal");
            this.position.set(x, y);
            this.name = name;
            this.damage = dmg;
            ammobox = new Hitbox(x, y, 30, 30);
        }
        else if(name.equals("ThunderBall")){
            ammo = Main.atlas.findRegion("ThunderBall");
            this.position.set(x, y);
            this.name = name;
            this.damage = dmg;
            ammobox = new Hitbox(x, y, 80, 80);
        }
        else if(name.equals("PiercingLaser")){
            ammo = Main.atlas.findRegion("PiercingLaser");
            this.position.set(x, y);
            this.name = name;
            this.damage = dmg;
            ammobox = new Hitbox(x, y+250, 1000, 50);
        }
        else{
            ammo = Main.atlas.findRegion("ExplosionMagic");
            this.position.set(x, y);
            this.name = name;
            this.damage = dmg;
            ammobox = new Hitbox(x, y, 80, 80);
        }
    }

    public void draw(SpriteBatch batch) {
        if(name.equals("MagicNormal")){
            batch.draw(ammo, position.x, position.y, 30, 30);
        }
        else if(name.equals("PiercingLaser")){
            batch.draw(ammo, position.x-25, position.y-35, 1280, 150);
        }
        else{
            batch.draw(ammo, position.x, position.y, 80, 80);
        }
    }

    public void update(float delta) {
        if (GamePlay.isGamePaused){
            return;
        }
        if(!name.equals("PiercingLaser")){
            position.x += speed * delta;
        }
        ammobox.update(position.x, position.y);
        if (position.x > Gdx.graphics.getWidth()) {
            active = false;
        }
    }

    public Hitbox getHitbox() {
        return ammobox;
    }

    public boolean checkActive() {
        return active;
    }
}
