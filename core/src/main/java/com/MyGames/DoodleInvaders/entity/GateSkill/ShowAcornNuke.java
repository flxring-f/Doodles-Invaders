package com.MyGames.DoodleInvaders.entity.GateSkill;

import com.MyGames.DoodleInvaders.GamePlay;
import com.MyGames.DoodleInvaders.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class ShowAcornNuke extends Skill {

    private Animation<TextureRegion> animation;
    private float stateTime = 0;
    private float Scale = 1.0f;

    public ShowAcornNuke(float x, float y) {

        this.Skill = Main.atlas.findRegion("AcornNuke");
        this.position.set(x, y);
    }

    @Override
    public void draw(SpriteBatch batch) {

        TextureRegion frame = animation.getKeyFrame(stateTime, true);

        batch.draw(frame, position.x, position.y, 30, 30);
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
