package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Screen; //import Screen เพื่อให้ classนี้สามารถเป็นหน้าจอที่แสดงผลเมื่อจบเกมได้
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx; //import Gdx เพื่อใช้ในการล้างหน้าจอและวาดข้อความบนหน้าจอ
import com.badlogic.gdx.graphics.GL20; //import GL20 เพื่อใช้ในการล้างหน้าจอและจัดการกับการแสดงผลของข้อความบนหน้าจอ
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; //import SpriteBatch เพื่อใช้ในการวาดข้อความบนหน้าจอและจัดการกับการแสดงผลของข้อความ   
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class EndGameScreen implements Screen { // classนี้จะเรียกใช้เมื่อจบเกมเราจะสร้างobjectนี้ขึ้นมาเพื่อแสดงผลว่าเราแพ้หรือชนะรับbooleanมาจากGamePlayเพื่อเช็คสถานะว่าเราชนะหรือแพ้แล้วแสดงผลออกมาในrender

    private boolean isWin; // ใช้เก็บสถานะว่าเราชนะหรือแพ้เพื่อแสดงผลในrender
    private Texture background;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private FitViewport viewport;
    private Stage stage;
    private float buttonUp = 1.2f;
    private final Main game;
    private Music backgroundMusic;

    public EndGameScreen(Main game,boolean isWin) { // constructor ที่รับค่า boolean เพื่อกำหนดสถานะว่าเราชนะหรือแพ้และสร้าง SpriteBatch และ BitmapFont เพื่อใช้ในการแสดงผลข้อความบนหน้าจอ
        this.isWin = isWin; // กำหนดสถานะว่าเราชนะหรือแพ้
        this.game =game;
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

    @Override public void show() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        ImageButton Restart,Menu;
        viewport = new FitViewport(1280, 720, camera);
        if (isWin) {
            background = new Texture("ui/EndScreenWinWT.png");
            Restart = create("ui/Restart_Win.png");
            Menu = create("ui/Menu_Win.png");
        } else {
            background = new Texture("ui/EndScreenLoseWT.png");
            Restart = create("ui/Restart_Lose.png");
            Menu = create("ui/Menu_Lose.png");
        }
        Restart.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.setScreen(new GamePlay(game));
            }
        });
        Menu.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.setScreen(new MainMenu(game));
            }
        });
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        Table table = new Table();
        
        table.setFillParent(true);
        table.center().padBottom(-50);
        table.setDebug(false);
        table.add(Restart).size(300 * buttonUp, 120 * buttonUp).padRight(200);
        table.add(Menu).size(300 * buttonUp, 120 * buttonUp);
        stage.addActor(table);
    }
    @Override public void resize(int width, int height) {
        viewport.update(width, height,true);
    }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {
        if (stage != null) {
            Gdx.input.setInputProcessor(null);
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

    private ImageButton create(String buttonPath) {
        Texture texture = new Texture(Gdx.files.internal(buttonPath));
        TextureRegionDrawable btnDrawable = new TextureRegionDrawable(new TextureRegion(texture));
        ImageButton button = new ImageButton(btnDrawable);

        button.setTransform(true);
        button.setOrigin(450 / 2f, 140 / 2f);

        return button;
    }
}