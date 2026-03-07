package com.MyGames.DoodleInvaders.entity.monsters;

import com.MyGames.DoodleInvaders.Hitbox;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class ShowTongue extends Monster {

    public Texture frames;

    private float stateTime = 0f;
    private final float SCALE = 0.15f;
    private float speed = 200f;

    private Vector2 position;

    public Hitbox monBox;

    public ShowTongue(TextureAtlas atlas, float lane) {
        frames = new Texture("boss/BossTongue.png");

        type = "Tongue";
        HP = 150;
        DMG = 20;
        Def_Speed = 10;
        Weakness = 0;
        burn = 0;
        speed = Def_Speed * 10f;
        XP = 0;

        position = new Vector2(1280, 180);
        monBox = new Hitbox(position.x, position.y, frames.getWidth(), frames.getHeight());
    }

    @Override
    public void update(float delta) {
        if(isAlive){
            position.x -= speed * ((100f-(float)slowness)/100f) * delta * freeze;   
        }
        else{
            position.x += speed * delta * 10;
        }
        
        monBox.update(position.x, position.y);
    }

    @Override
    public void draw(SpriteBatch batch) {
    batch.setColor(Color.WHITE);
        batch.draw(frames, position.x, position.y, frames.getWidth(), frames.getHeight());
    }

    @Override
    public void dispose() {
    }

    @Override
    public Vector2 getPosition() {
        return position;
    }

    @Override
    public Hitbox getHitbox() {
        return monBox;
    }

    public int getHP() {
        return HP;
    }
}
