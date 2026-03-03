package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

public class Main extends Game {

    public SpriteBatch batch;
    public static TextureAtlas atlas;

    @Override
    public void create() {
        batch = new SpriteBatch();

        // โหลด atlas ครั้งเดียวทั้งเกม
        atlas = new TextureAtlas("atlas/Atlas.atlas");

        setScreen(new FirstScreen(this));
    }

    @Override
    public void dispose() {
        batch.dispose();
        atlas.dispose();
    }
}
