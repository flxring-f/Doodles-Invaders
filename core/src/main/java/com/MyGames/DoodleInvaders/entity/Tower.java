package com.MyGames.DoodleInvaders.entity;

import com.MyGames.DoodleInvaders.Hitbox;
import com.MyGames.DoodleInvaders.Main;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Tower {

    public int Health;
    public int MaxHealth = 100;
    public boolean ShieldEnable;
    TextureRegion base;
    public Hitbox dmgbox;
    private float scale = 0.6f;

    public Tower() {
        base = Main.atlas.findRegion("HouseTower");
        Health = 100;
        ShieldEnable = false;
        dmgbox = new Hitbox(0, 0, 100, 720);
    }

    public void draw(SpriteBatch batch) {
        batch.draw(base, -325, 0, base.getRegionWidth() * scale, base.getRegionHeight() * scale);
    }

    public void dispose() {
    }
}
