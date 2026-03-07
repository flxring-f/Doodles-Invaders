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

public class ShowBoss extends Monster {

    public Texture frames;
    private Texture bossidle = new Texture("boss/Boss_1.png");
    private Texture bossattack = new Texture("boss/Boss_2.png");

    private float stateTime = 0f;
    private final float SCALE = 0.15f;
    private float speed = 200f;

    private Vector2 position;

    public Hitbox monBox;

    public ShowBoss(TextureAtlas atlas, float lane) {
        frames = bossidle;

        type = "Boss";
        HP = 1500;
        DMG = 0;
        Def_Speed = 20;
        Weakness = 0;
        burn = 0;
        speed = Def_Speed * 10f;
        XP = 0;

        position = new Vector2(1280, -100);
        monBox = new Hitbox(position.x, position.y, frames.getWidth(), frames.getHeight());
    }

    @Override
    public void update(float delta) {

        if(isAttack){
            frames = bossattack;
        }
        else{
            frames = bossidle;
        }

        if(position.x <= 800){
            isMoving = false;
        }
        if(isMoving){
            position.x -= speed * ((100f-(float)slowness)/100f) * delta * freeze;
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

