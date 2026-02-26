package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener.ChangeEvent;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class MainMenu implements Screen{

    private final Main game;
    private SpriteBatch batch;
    private Texture mainTexture;
    private FitViewport viewport;
    private OrthographicCamera camera;
    private Music backgroundMusic;
    private Stage stage;
    private Texture play,setting,exit;

    public MainMenu(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Menu_Theme.mp3"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.6f);
        backgroundMusic.play();

        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camera);
        mainTexture = new Texture("ui/หน้าเก.png");

        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);
        
        Table table = new Table();
        table.setFillParent(true);
        table.left().bottom().pad(50);

        table.padLeft(120).padBottom(40);
        // table.setDebug(true);

        ImageButton play = create("ui/ปุ่มเริ่มเกม.png");
        ImageButton setting = create("ui/ปุ่มตั้งค่า.png");
        ImageButton exit = create("ui/ปุ่มออก.png");
        play.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event,Actor actor){
                Play(event,actor);
            }
        });
        setting.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event,Actor actor){
                Settings(event,actor);
            }
        });
        exit.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event,Actor actor){
                Exit(event,actor);
            }
        });

        table.add(play).size(450,140).left().padLeft(20); table.row();
        table.add(setting).size(450,120).left().padTop(0).padLeft(80); table.row();
        table.add(exit).size(380,110).left().padTop(5).padLeft(70);
        table.setDebug(false); //สำหรับเช็กพิกัดปุ่ม
        stage.addActor(table);

    }

    private ImageButton create(String button){
        Texture texture = new Texture(Gdx.files.internal(button));

        TextureRegionDrawable btn = new TextureRegionDrawable(new TextureRegion(texture));
        return new ImageButton(btn,btn);
    }

    private void Play(ChangeListener.ChangeEvent event, Actor actor) {
        System.out.println("เข้าเกม");
        back();
    }

    private void Settings(ChangeListener.ChangeEvent event, Actor actor) {

    }

    private void Exit(ChangeListener.ChangeEvent event, Actor actor) {
        System.out.println("ออกเกม");
        Gdx.app.exit();
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0.278f, 0.247f, 0.184f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        ScreenUtils.clear(0,0,0,1);

        stage.act(delta);
        stage.draw();
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(mainTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.end();
        
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
        viewport.update(width, height, true);
    }

    public void back() {
        game.setScreen(new GamePlay(game));
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
        if (backgroundMusic != null) {
            backgroundMusic.stop();
        }
        if (stage != null){
        Gdx.input.setInputProcessor(null);
    }
}

    @Override
    public void dispose() {
        if (batch != null) {
            batch.dispose();
        }
        if (mainTexture != null) {
            mainTexture.dispose();
        }
        if (backgroundMusic != null) {
            backgroundMusic.dispose();
        }
        if (stage != null){
            stage.dispose();
        }
}
}
