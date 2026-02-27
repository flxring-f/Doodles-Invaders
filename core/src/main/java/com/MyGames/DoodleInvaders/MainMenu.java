package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MainMenu implements Screen {

    private final Main game;
    private SpriteBatch batch;
    private Texture mainTexture;
    private FitViewport viewport;
    private OrthographicCamera camera;
    private Music backgroundMusic;
    private Music bottoMusic;
    private Stage stage;
    private Texture play, setting, exit;
    private float bottomUp = 1.2f;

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
        mainTexture = new Texture("ui/F_game_menu.jpg");

        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        Table table = new Table();
        table.setFillParent(true);
        table.left().bottom().pad(50);

        table.padLeft(120).padBottom(40);
        table.setDebug(false);

        ImageButton play = create("ui/F_play_bottom.png");
        addBottomEffect(play);

        ImageButton setting = create("ui/F_setting_bottom.png");
        addBottomEffect(setting);

        ImageButton exit = create("ui/F_exit_bottom.png");
        addBottomEffect(exit);
        play.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Play(event, actor);
            }
        });
        setting.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Settings(event, actor);
            }
        });
        exit.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Exit(event, actor);
            }
        });

        table.add(play).size(450 * bottomUp, 140 * bottomUp).left().padTop(-5).padLeft(-140);
        table.row();
        table.add(setting).size(450 * bottomUp, 120 * bottomUp).left().padTop(0).padLeft(-180);
        table.row();
        table.add(exit).size(380 * bottomUp, 110 * bottomUp).left().padTop(5).padLeft(-140);
        // table.setDebug(true);
        stage.addActor(table);

    }

    private ImageButton create(String buttonPath) {
        Texture texture = new Texture(Gdx.files.internal(buttonPath));
        TextureRegionDrawable btnDrawable = new TextureRegionDrawable(new TextureRegion(texture));
        ImageButton button = new ImageButton(btnDrawable);

        button.setTransform(true);
        button.setOrigin(450 / 2f, 140 / 2f);

        return button;
    }

    private void Play(ChangeListener.ChangeEvent event, Actor actor) {
        System.out.println("PlayGame");
        back();
    }

    private void Settings(ChangeListener.ChangeEvent event, Actor actor) {

    }

    private void Exit(ChangeListener.ChangeEvent event, Actor actor) {
        System.out.println("ExitGame");
        Gdx.app.exit();
    }

    private void addBottomEffect(final ImageButton button) {
        final Music hoverSound = Gdx.audio.newMusic(Gdx.files.internal("sound/bottom_pass.mp3"));
        hoverSound.setVolume(0.4f);
        button.addListener(new InputListener() {
            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                if (pointer == -1) {
                    if (hoverSound.isPlaying()) {
                        hoverSound.stop();
                    }
                    hoverSound.play();

                    button.addAction(com.badlogic.gdx.scenes.scene2d.actions.Actions.scaleTo(0.9f, 0.9f, 0.1f));
                }
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
                if (pointer == -1) {
                    button.addAction(com.badlogic.gdx.scenes.scene2d.actions.Actions.scaleTo(1.0f, 1.0f, 0.1f));
                }
            }
        });
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0.278f, 0.247f, 0.184f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        ScreenUtils.clear(0, 0, 0, 1);

        stage.act(delta);
        stage.draw();
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(mainTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.end();

        stage.act(delta);
        stage.draw();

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
        if (stage != null) {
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
        if (stage != null) {
            stage.dispose();
        }
    }
}
