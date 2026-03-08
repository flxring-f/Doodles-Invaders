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

    public Bullet(float x, float y, float dmg) {
        ammo = Main.atlas.findRegion("MagicNormal");
        this.position.set(x, y);

        this.damage = dmg;
        ammobox = new Hitbox(x, y, 50, 50);
    }

    public void draw(SpriteBatch batch) {
        batch.draw(ammo, position.x, position.y, 30, 30);
    }

    public void update(float delta) {
        if (GamePlay.isGamePaused){
            return;
        }
        position.x += speed * delta;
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

    public void dispose() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispose'");
    }
}
