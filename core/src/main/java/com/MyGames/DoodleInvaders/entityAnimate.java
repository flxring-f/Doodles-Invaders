package com.MyGames.DoodleInvaders;

import com.MyGames.DoodleInvaders.entity.monsters.Monster;
import com.MyGames.DoodleInvaders.entity.monsters.ShowArmadillo;
import com.MyGames.DoodleInvaders.entity.monsters.ShowBigSlime;
import com.MyGames.DoodleInvaders.entity.monsters.ShowBoss;
import com.MyGames.DoodleInvaders.entity.monsters.ShowFly;
import com.MyGames.DoodleInvaders.entity.monsters.ShowMosquito;
import com.MyGames.DoodleInvaders.entity.monsters.ShowSlime;
import com.MyGames.DoodleInvaders.entity.monsters.ShowSnail;
import com.MyGames.DoodleInvaders.entity.monsters.ShowTongue;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;

public class entityAnimate {
public class EntityAnimate {

    Monster monster;
    boolean stop = false;

    public entityAnimate(TextureAtlas atlas, String monsterName, float lane) {
    public EntityAnimate(TextureAtlas atlas, String monsterName, float lane) {

        switch (monsterName) {
            case "Slime":
                monster = new ShowSlime(atlas, lane);
                break;

            case "Fly":
                monster = new ShowFly(atlas, lane);
                break;

            case "Mosquito":
                monster = new ShowMosquito(atlas, lane);
                break;

            case "Armadillo":
                monster = new ShowArmadillo(atlas, lane);
                break;

            case "Snail":
                monster = new ShowSnail(atlas, lane);
                break;
            case "Boss":
                monster = new ShowBoss(atlas, 0);
                break;
            case "Tongue":
                monster = new ShowTongue(atlas, 0);
                break;
            default:
                monster = new ShowBigSlime(atlas, lane);
                break;
        }
    }

    public Hitbox getHitbox() {
        return monster.getHitbox();
    }

    public void update(float delta) {
        if (GamePlay.isGamePaused){
            return;
        }
        monster.update(delta);
    }

    public void draw(SpriteBatch batch) {
        monster.draw(batch);
    }

    public Vector2 getPosition() {
        return monster.getPosition();
    }

    public void dispose() {
    }
}
