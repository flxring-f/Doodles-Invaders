package com.MyGames.DoodleInvaders.entity.GateSkill;

import com.MyGames.DoodleInvaders.GamePlay;
import com.MyGames.DoodleInvaders.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ShowPoisonGas extends Skill {

    private float Scale = 1.5f;

    public ShowPoisonGas(float x, float y) {

        this.Skill = Main.atlas.findRegion("PoisonGas");
        this.position.set(x, y);
    }

    @Override
    public void draw(SpriteBatch batch) {

        float width = Skill.getRegionWidth();
        float height = Skill.getRegionHeight();

        batch.draw(Skill, position.x, position.y, width * Scale, height * Scale);
    }

    @Override
    public void update(float delta) {

        if (GamePlay.isGamePaused) {
            return;
        }

        if (position.x > Gdx.graphics.getWidth()) {
            active = false;
        }
    }

    @Override
    public boolean checkActive() {
        return active;
    }
}
