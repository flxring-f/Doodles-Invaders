package com.MyGames.DoodleInvaders;

import com.MyGames.DoodleInvaders.entity.GateSkill.*;
import com.MyGames.DoodleInvaders.entity.monsters.ShowArmadillo;
import com.MyGames.DoodleInvaders.entity.monsters.ShowFly;
import com.MyGames.DoodleInvaders.entity.monsters.ShowMosquito;
import com.MyGames.DoodleInvaders.entity.monsters.ShowSnail;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;

public class EffectAnimate {

    Skill skill;
    boolean stop = false;

    public EffectAnimate(TextureAtlas atlas, String effectName,float x,float y) {

        switch (effectName) {
            case "Shock_Wave":
                skill = new ShowShockWave(x, y);
                break;

            case "AcornNuke":
                skill = new ShowAcornNuke(x, 0);
                break;

            case "HyperBeam":
                skill = new ShowHyperBeam(x, 0);
                break;

            case "LightningBeam":
                skill = new ShowLightningBeam(x, 0);
                break;

            case "RingOfFire":
                skill = new ShowRingOfFire(x, -240);
                break;
        }
    }

    public void update(float delta) {
        if (GamePlay.isGamePaused) {
            return;
        }
        skill.update(delta);
    }

    public void draw(SpriteBatch batch) {
        skill.draw(batch);
    }

    public boolean checkActive(){
        return skill.checkActive();
    }
}
