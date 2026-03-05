package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Screen; //import Screen เพื่อให้ classนี้สามารถเป็นหน้าจอที่แสดงผลเมื่อจบเกมได้
import com.badlogic.gdx.Gdx; //import Gdx เพื่อใช้ในการล้างหน้าจอและวาดข้อความบนหน้าจอ
import com.badlogic.gdx.graphics.GL20; //import GL20 เพื่อใช้ในการล้างหน้าจอและจัดการกับการแสดงผลของข้อความบนหน้าจอ
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; //import SpriteBatch เพื่อใช้ในการวาดข้อความบนหน้าจอและจัดการกับการแสดงผลของข้อความ   
import com.badlogic.gdx.utils.viewport.FitViewport;

public class EndGameScreen implements Screen { // classนี้จะเรียกใช้เมื่อจบเกมเราจะสร้างobjectนี้ขึ้นมาเพื่อแสดงผลว่าเราแพ้หรือชนะรับbooleanมาจากGamePlayเพื่อเช็คสถานะว่าเราชนะหรือแพ้แล้วแสดงผลออกมาในrender

    private boolean isWin; // ใช้เก็บสถานะว่าเราชนะหรือแพ้เพื่อแสดงผลในrender
    private Texture background;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private FitViewport viewport;

    public EndGameScreen(boolean isWin) { // constructor ที่รับค่า boolean เพื่อกำหนดสถานะว่าเราชนะหรือแพ้และสร้าง SpriteBatch และ BitmapFont เพื่อใช้ในการแสดงผลข้อความบนหน้าจอ
        this.isWin = isWin; // กำหนดสถานะว่าเราชนะหรือแพ้
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camera);
        if (isWin) {
            background = new Texture("ui/EndScreenWinWT.png");
        } else {
            background = new Texture("ui/EndScreenLoseWT.png");
        }
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        
        batch.draw(background, 0, 0,viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.end();
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {
        viewport.update(width, height,true);
    }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        background.dispose();
    }
}