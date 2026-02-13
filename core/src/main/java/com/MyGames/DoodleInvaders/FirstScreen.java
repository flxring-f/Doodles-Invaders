package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** First screen of the application. Displayed after the application is created. */
public class FirstScreen implements Screen {
    private final Main game;
    private SpriteBatch batch;
    private Texture titleTexture;
    private float timer = 0;
    private Texture[] frames; // เก็บภาพแยกทั้ง 6 ไฟล์
    private int[] frameOrder = {0, 1, 2, 3, 4, 2, 1, 0, 1, 0, 5, 0, 5, 0}; // ลำดับที่คุณต้องการ (Index เริ่มที่ 0)
    private float stateTime = 0;
    private float frameDuration = 0.1f;
    public FirstScreen(Main game) {
        this.game = game;
    }
    @Override
    public void show() {
        batch = new SpriteBatch();
        frames = new Texture[6];
    
    // โหลดภาพตามชื่อไฟล์ที่คุณให้มา (ตรวจสอบว่าไฟล์อยู่ใน assets หรือยัง)
    for (int i = 1; i <= 6; i++) {
        frames[i-1] = new Texture("titles//HQ_FPS" + i + ".png");
    }
    
}

    @Override
    public void render(float delta) {
    // ล้างจอ
    Gdx.gl.glClearColor(1, 1, 1, 1);
    Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

    stateTime += delta;
    int currentStep = (int)(stateTime / frameDuration) % frameOrder.length;
    int frameIndex = frameOrder[currentStep];

    batch.begin();
    
    // วาดภาพให้เต็มตามขนาดหน้าจอ (ซึ่งตอนนี้คือ 1920x1080)
    batch.draw(frames[frameIndex], 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    
    batch.end();
   if (stateTime >= 3){
        back();
}
    }

    @Override
    public void resize(int width, int height) {
}

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
    batch.dispose();
        for (Texture t : frames) t.dispose();
}

    public void back(){
        game.setScreen(new MainMenu(game));
    }
}

class MainMenu implements Screen{
    private final Main game;
    private SpriteBatch batch;
    private Texture mainTexture;
    private float timer = 0;
    private int stateTime = 0;
    public MainMenu(Main game) {
        this.game = game;
    }
    @Override
    public void show() {
        batch = new SpriteBatch();
        mainTexture = new Texture("ui//sudo image.jpg");
    
}

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
    Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

    stateTime += delta;

    batch.begin();
    
    // วาดภาพให้เต็มตามขนาดหน้าจอ (ซึ่งตอนนี้คือ 1920x1080)
    batch.draw(mainTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    
    batch.end();
    }

    @Override
    public void resize(int width, int height) {
}

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
}
}