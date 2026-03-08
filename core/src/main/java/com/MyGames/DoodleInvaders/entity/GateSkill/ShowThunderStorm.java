package com.MyGames.DoodleInvaders.entity.GateSkill;

import com.MyGames.DoodleInvaders.GamePlay;
import com.MyGames.DoodleInvaders.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class ShowThunderStorm extends Skill {

    private Animation<TextureRegion> animation;
    private float stateTime = 0;
    private float Scale = 1.0f;

    public ShowThunderStorm(float x, float y) {

        Array<TextureAtlas.AtlasRegion> frames = Main.atlas.findRegions("ThunderStorm");//ยังไม่ได้วาดนะจ๊ะถ้าเรียกเเตกแน่นอน
        animation = new Animation<>(0.1f, frames, Animation.PlayMode.LOOP);
        position = new Vector2(x, y);
    }

    @Override
    public void draw(SpriteBatch batch) {

        TextureRegion frame = animation.getKeyFrame(stateTime, true);

        float width = frame.getRegionWidth() * Scale;
        float height = frame.getRegionHeight() * Scale;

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
