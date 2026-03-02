package com.MyGames.DoodleInvaders.entity.monsters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class ShowArmadillo {

    private Texture[] framesWalk;
    private float stateTime = 0f;
    private float frameDuration = 0.12f;
    private Vector2 position;
    private final float SCALE = 0.15f;
    private float speed = 200f;

    public ShowArmadillo(float lane) {
        framesWalk = new Texture[3];
        for (int i = 0; i < 3; i++) {
            framesWalk[i] = new Texture("monster/Armadillo" + (i + 1) + ".png");
        }
        position = new Vector2(1280, lane);
    }

    public void update(float delta) {
        stateTime += delta;
        // System.out.println("Monster position: " + position.x + ", " + position.y);
        if (position.x < -framesWalk[0].getWidth() * SCALE) {
            dispose();
            // position.x = 1280;
        } else {
            position.x -= speed * delta;
        }
    }

    public void draw(SpriteBatch batch) {
        int frameIndex = (int) (stateTime / frameDuration) % framesWalk.length;
        Texture current = framesWalk[frameIndex];

        float width = current.getWidth() * SCALE;
        float height = current.getHeight() * SCALE;

        batch.draw(current, position.x, position.y, width, height);
    }

    public void dispose() {
        for (Texture tex : framesWalk) {
            tex.dispose();
        }
    }
}
