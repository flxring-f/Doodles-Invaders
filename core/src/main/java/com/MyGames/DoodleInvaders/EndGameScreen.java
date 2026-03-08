package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class EndGameScreen implements Screen {

    private boolean isWin;
    private Texture background;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private FitViewport viewport;
    private Stage stage;
    private float buttonUp = 1.2f;
    private Music backgroundMusic;
    private final Main game;

    private Sound hoverSound;

    public EndGameScreen(Main game, boolean isWin) {
        this.isWin = isWin;
        this.game = game;
        if(isWin){
            backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Victory.mp3"));
            backgroundMusic.setLooping(true);
            backgroundMusic.setVolume(0.6f);
            backgroundMusic.play();    
        }
        else{
            backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Game_Over.mp3"));
            backgroundMusic.setLooping(true);
            backgroundMusic.setVolume(0.6f);
            backgroundMusic.play();
        }
        
    }

    @Override
    public void show() {

        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camera);

        hoverSound = Gdx.audio.newSound(Gdx.files.internal("sound/bottom_pass.mp3"));

        ImageButton Restart;
        ImageButton Menu;

        if (isWin) {
            background = new Texture("ui/EndScreenWinWT.png");
            Restart = create("ui/Restart_Win.png");
            Menu = create("ui/Menu_Win.png");
        } else {
            background = new Texture("ui/EndScreenLoseWT.png");
            Restart = create("ui/Restart_Lose.png");
            Menu = create("ui/Menu_Lose.png");
        }

        addButtonEffect(Restart);
        addButtonEffect(Menu);

        Restart.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                backgroundMusic.stop();
                game.setScreen(new GamePlay(game));
            }
        });

        Menu.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                backgroundMusic.stop();
                game.setScreen(new MainMenu(game));
            }
        });

        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        Table table = new Table();
        table.setFillParent(true);
        table.center().padBottom(-50);

        table.add(Restart).size(300 * buttonUp, 120 * buttonUp).padRight(200);
        table.add(Menu).size(300 * buttonUp, 120 * buttonUp);

        stage.addActor(table);
    }

    private void addButtonEffect(final ImageButton button) {

        button.addListener(new InputListener() {

            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                if (pointer == -1) {

                    hoverSound.play(0.4f);

                    button.addAction(
                            Actions.scaleTo(0.9f, 0.9f, 0.1f)
                    );
                }
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
                if (pointer == -1) {

                    button.addAction(
                            Actions.scaleTo(1f, 1f, 0.1f)
                    );
                }
            }
        });
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(0, 0, 0, 1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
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
            Gdx.input.setInputProcessor(null);
        }
    }

    @Override
    public void dispose() {

        batch.dispose();
        background.dispose();
        hoverSound.dispose();

        if (stage != null) {
            stage.dispose();
        }
    }

    private ImageButton create(String buttonPath) {

        Texture texture = new Texture(Gdx.files.internal(buttonPath));
        TextureRegionDrawable drawable = new TextureRegionDrawable(new TextureRegion(texture));
        ImageButton button = new ImageButton(drawable);

        button.setTransform(true);
        button.setOrigin(150, 60);

        return button;
    }
}
