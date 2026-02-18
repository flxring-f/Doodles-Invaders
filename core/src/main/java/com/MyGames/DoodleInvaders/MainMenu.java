package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera; 
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MainMenu implements Screen {
    private final Main game;
    private SpriteBatch batch;
    private Texture mainTexture;
    private FitViewport viewport;
    private OrthographicCamera camera; 
    private Music backgroundMusic;

    public MainMenu(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        
        viewport = new FitViewport(1280, 720, camera); 
        
        mainTexture = new Texture("maps/menu.JPG");
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1,1,1,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Menu_Theme.mp3"));
        backgroundMusic.setVolume(0.5f);
        backgroundMusic.play();

        camera.update();
        batch.setProjectionMatrix(camera.combined); 
        batch.begin();
        batch.draw(mainTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.end();
        
    }

   

    @Override 
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (mainTexture != null) mainTexture.dispose();
    }
}