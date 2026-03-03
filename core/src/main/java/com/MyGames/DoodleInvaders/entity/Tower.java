package com.MyGames.DoodleInvaders.entity;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Tower {
    int Health;
    public int MaxHealth = 100;
    boolean ShieldEnable;
    Texture base;
    public Tower(){
        base = new Texture("ui/CardEpic.png");
        Health = 100;
        ShieldEnable = false;   
    }

    public void draw(SpriteBatch batch) {
        batch.draw(base, -75, (720 - (base.getHeight()*128/1280))/4f,128,128);
    }

    public void dispose() {
    }
}
