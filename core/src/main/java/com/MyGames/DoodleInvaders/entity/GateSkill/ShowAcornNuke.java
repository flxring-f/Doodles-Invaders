package com.MyGames.DoodleInvaders.entity.GateSkill;

import com.MyGames.DoodleInvaders.GamePlay;
import com.MyGames.DoodleInvaders.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class ShowAcornNuke extends Skill {

    private float Scale = 1.0f;

    public ShowAcornNuke(float x, float y) {

        this.Skill = Main.atlas.findRegion("AcornNuke");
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

        position.y -= speed * delta *10;
        if(position.y <= 450){
            Skill = Main.atlas.findRegion("NukeEffect");
            position.x = 0;
            position.y = 0;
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
