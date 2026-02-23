package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class FirstScreen implements Screen {

    private final Main game;
    private Texture[] frames;
    private int[] frameOrder = {1, 1, 1, 2, 3, 4, 5, 3, 2, 1, 2, 3, 4, 5, 3, 2, 1, 2, 3, 4, 5, 3, 2, 1, 1, 1, 0, 1, 0, 1};
    private float stateTime = 0;
    private float frameDuration = 0.08f; // ความเร็วของ Animation (0.08 วินาทีต่อเฟรม)
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private FitViewport viewport;

    public FirstScreen(Main game) {
        this.game = game;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.2f, 0.207f, 0.25f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stateTime += delta;
        int index = (int) (stateTime / frameDuration);

        if (index >= frameOrder.length) {
            back();
            return;
        }

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        int currentFrame = frameOrder[index];
        Texture tex = frames[currentFrame];

        float x = (viewport.getWorldWidth() - tex.getWidth()) / 2f;
        float y = (viewport.getWorldHeight() - tex.getHeight()) / 2f;

        batch.draw(tex, x, y);
        batch.end();
    }

    @Override
    public void show() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(1920, 1080, camera);
        batch = new SpriteBatch();
        frames = new Texture[6];

        for (int i = 0; i < 6; i++) {
            frames[i] = new Texture("titles/HQ_FPS" + i + ".jpg");
        }
    }

    @Override
    public void hide() {
        dispose();
    }

    @Override
    public void dispose() {
        batch.dispose();
        for (Texture tex : frames) {
            if (tex != null) {
                tex.dispose();
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    public void back() {
        game.setScreen(new MainMenu(game));
    }
}
