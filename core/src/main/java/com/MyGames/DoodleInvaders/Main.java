package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

public class Main extends Game {

    public SpriteBatch batch;
    public static TextureAtlas atlas;
    public BitmapFont font;

    @Override
    public void create() {
        batch = new SpriteBatch();

        atlas = new TextureAtlas("atlas/Atlas.atlas");

        font = new BitmapFont();

        setScreen(new FirstScreen(this));
    }

    @Override
    public void dispose() {
        batch.dispose();
        atlas.dispose();
        font.dispose();
    }
}
