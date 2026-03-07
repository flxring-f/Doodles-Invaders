package com.MyGames.DoodleInvaders.entity.monsters;

import com.MyGames.DoodleInvaders.Hitbox;
import com.MyGames.DoodleInvaders.entity.data.Armadillo;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class ShowArmadillo extends Monster {

    private Animation<TextureRegion> walkAnimation;

    private float stateTime = 0f;
    private final float SCALE = 0.15f;
    private float speed = 200f;

    private Vector2 position;

    public boolean isAlive = true;
    public Armadillo data;
    public Hitbox monBox;

    public ShowArmadillo(TextureAtlas atlas, float lane) {
        Array<TextureAtlas.AtlasRegion> frames = atlas.findRegions("Armadillo_walk");

        HP = 75;
        DMG = 20;
        Def_Speed = 20;
        Weakness = 0;
        burn = 0;
        speed = Def_Speed * 10f;
        XP = 75;

        walkAnimation = new Animation<>(0.1f, frames, Animation.PlayMode.LOOP);
        position = new Vector2(1280, lane);
        monBox = new Hitbox(position.x, position.y, frames.get(0).getRegionWidth() * SCALE, frames.get(0).getRegionHeight() * SCALE);
    }

    @Override
    public void update(float delta) {
        if (isMoving) {
            stateTime += delta;
        }
        if (isAlive == false) {
            return;
        }
        TextureRegion currentFrame
                = walkAnimation.getKeyFrame(stateTime);

        float width = currentFrame.getRegionWidth() * SCALE;

        if (position.x < -width) {
            isMoving = false;
        } else {
            position.x -= speed * (float)((100-slowness)/100) * delta * freeze;
        }
        monBox.update(position.x, position.y);
    }

    @Override
    public void draw(SpriteBatch batch) {
    batch.setColor(Color.WHITE);
        TextureRegion currentFrame = walkAnimation.getKeyFrame(stateTime);

        float width = currentFrame.getRegionWidth() * SCALE;
        float height = currentFrame.getRegionHeight() * SCALE;

        batch.draw(currentFrame, position.x, position.y, width, height);
        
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
