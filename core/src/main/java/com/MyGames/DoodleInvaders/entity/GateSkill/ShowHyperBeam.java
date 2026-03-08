package com.MyGames.DoodleInvaders.entity.GateSkill;

import com.MyGames.DoodleInvaders.GamePlay;
import com.MyGames.DoodleInvaders.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;

public class ShowHyperBeam extends Skill {

    private Animation<TextureRegion> animation;
    private float stateTime = 0f;
    private float scale = 1.0f;

    public ShowHyperBeam(float x, float y) {

        Array<TextureAtlas.AtlasRegion> frames = Main.atlas.findRegions("HyperBeam");
        animation = new Animation<>(0.1f, frames, Animation.PlayMode.LOOP);

        position.set(x, y);
    }

    @Override
    public void draw(SpriteBatch batch) {

        TextureRegion frame = animation.getKeyFrame(stateTime, true);

        float width = frame.getRegionWidth() * scale;
        float height = frame.getRegionHeight() * scale;

        batch.draw(frame, position.x, position.y, width, height);
    }

    @Override
    public void update(float delta) {

        if (GamePlay.isGamePaused) {
            return;
        }

        stateTime += delta;

        position.x += speed * delta;

        if (position.x > Gdx.graphics.getWidth()) {
            active = false;
        }
    }

    @Override
    public boolean checkActive() {
        return active;
    }
}
