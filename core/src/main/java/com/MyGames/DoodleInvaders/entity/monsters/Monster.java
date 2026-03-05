package com.MyGames.DoodleInvaders.entity.monsters;

import com.MyGames.DoodleInvaders.Hitbox;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public abstract class Monster {

    public abstract void update(float delta);

    public abstract void draw(SpriteBatch batch);

    public abstract void dispose();

    public abstract Vector2 getPosition();

    public abstract Hitbox getHitbox();
        
    
}
