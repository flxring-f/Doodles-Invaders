package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Screen; 
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx; 
import com.badlogic.gdx.graphics.GL20; 
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; 
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class SelectSkill implements Screen{ //เรียกใช้objตัวนี้เมื่อxpเต็ม
    //classนี้จะเป็นหน้าจอที่ให้เราเลือกสกิลที่จะใช้ในเกมเราจะสร้างobjectนี้ขึ้นมาเพื่อแสดงผลว่าเราเลือกสกิลอะไรและเมื่อเลือกแล้วจะกลับไปที่GamePlayเพื่อใช้สกิลที่เราเลือก
    private final Main game;
    private GamePlay screen;
    private Texture background;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private FitViewport viewport;
    private Stage stage;
    private float bottomUp = 1.2f;

    public SelectSkill(Main game,GamePlay pause){
        this.game = game;
        this.screen = pause;
    }
    @Override
    public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        ImageButton Restart,Menu;
        viewport = new FitViewport(1280, 720, camera);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        background = new Texture("ui/chooseskillbackground.png"); //เสตภาพพื้นหลังของหน้าจอเลือกสกิล
        // cardchoose1; การ์ดสกิลเเรกจากการสุ่ม
        // cardchoose2; การ์ดสกิลที่สองจากการสุ่ม
        // cardchoose3; การ์ดสกิลที่สามจากการสุ่ม

        //ถ้ากดไปที่การ์ดเเล้วเป็นการเลือกสกิลเเล้วจะกลับไปหน้าgameplayเเล้วใช้สกิลที่เราเลือก
        //หน้านี้จะปิดตัวเองเมื่อเลือกสกิลเเล้วจะกลับไปหน้าgameplayเเล้วใช้สกิลที่เราเลือก
        
       
      
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        ScreenUtils.clear(0, 0, 0, 1);

        
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        
        
        batch.draw(background, 0, 0,viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.end();

        stage.act(delta);
        stage.draw();
        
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

    @Override
    public void hide() {
        if (stage != null) {
            stage.dispose();
        }
        
    }

    @Override
    public void dispose() {
        batch.dispose();
        background.dispose();
        if (stage != null){
            stage.dispose();
        }
        
    }
    
}
