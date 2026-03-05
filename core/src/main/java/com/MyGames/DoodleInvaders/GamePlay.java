package com.MyGames.DoodleInvaders;

import com.MyGames.DoodleInvaders.entity.Tower;
import com.MyGames.DoodleInvaders.entity.monsters.Monster;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GamePlay implements Screen, InputProcessor {

    private final Main game;
    private SpriteBatch batch;
    private Texture mainTexture;
    private FitViewport viewport;
    private OrthographicCamera camera;
    private Music backgroundMusic;

    private player_character player;
    private Array<Bullet> bulletArray;
    private boolean checkWave;
    private RNG rng = new RNG();

    private Array<entityAnimate> monsters;
    private float spawntimer = 0f;
    private float bullettimer = 0f;
    private Wave wave = new Wave();
    private int currentWave = 1;
    private String MonsName = "";

    private Array<Object> renderOrder;
    private Tower town;
    private boolean waveActive;
    private boolean showHitbox = false;
    private ShapeRenderer shapeRenderer;

    public GamePlay(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(this);
//Atlas Debug
//==========================================================================
        // for (TextureAtlas.AtlasRegion r : game.atlas.getRegions()) {
        //     System.out.println(r.name);
        // }
//==========================================================================
        renderOrder = new Array<>();

        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Main_Theme.mp3"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.6f);
        backgroundMusic.play();

        bulletArray = new Array<>();
        town = new Tower();
        player = new player_character(town);

        monsters = new Array<>();
//==============================wave==============================================================

//============================================================================================
        batch = game.batch;
        shapeRenderer = new ShapeRenderer();
        camera = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camera);

        mainTexture = new Texture("maps/battle_area.JPG");
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        player.update(delta, checkWave);
        for (entityAnimate m : monsters) {
            m.update(delta);
        }

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mainTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());

        for (entityAnimate m : monsters) {
            m.draw(batch);
            m.update(delta);
        }

        player.draw(batch);

        System.out.println(bullettimer);
        if (wave.CheckRun()) {
            bullettimer += delta;
        }

        if (bullettimer >= 1f) {
            bulletArray.add(player.shoot());
            bullettimer = 0;
        }
        town.draw(batch);
        for (Bullet b : bulletArray) {
            b.draw(batch);
            b.update(delta);
        }
        
        if (wave.CheckRun() == false) {
            wave.WaveRun = true;
            if (currentWave == 1) {
                wave.startWave(1, 1, 1, 0, 0, 0);
            } else if (currentWave == 2) {
                wave.startWave(10, 10, 10, 5, 5, 5);
            } else {
                wave.startBossWave();
            }
        }
        
        spawntimer += delta;
        if (spawntimer >= 1f && MonsName.equals("STOP") == false) {
            MonsName = wave.summon();
            if (MonsName != "STOP") {
                entityAnimate spwn = new entityAnimate(game.atlas, MonsName, rng.LaneRNG());
                monsters.add(spwn);
                spwn.draw(batch);
                spawntimer = 0;
            }
        } else if (spawntimer >= 5f) {
            currentWave += wave.endWave();
            spawntimer = 0;
            monsters.clear();
            MonsName = "";
        }

// รวมทุกอย่างที่จะต้อง sort
        renderOrder.clear();
        renderOrder.add(player);
        for (entityAnimate m : monsters) {
            renderOrder.add(m);
        }
// sort ตาม Y (ใคร Y มาก วาดก่อน)
        renderOrder.sort((a, b) -> {
            float y1 = (a instanceof player_character)
                    ? ((player_character) a).getPosition().y
                    : ((entityAnimate) a).getPosition().y;
            float y2 = (b instanceof player_character)
                    ? ((player_character) b).getPosition().y
                    : ((entityAnimate) b).getPosition().y;
            return Float.compare(y2, y1);
        });
// วาดตามลำดับใหม่
        for (Object obj : renderOrder) {
            if (obj instanceof player_character) {
                ((player_character) obj).draw(batch);
            } else {
                ((entityAnimate) obj).draw(batch);
            }
        }
        if (showHitbox) {
            shapeRenderer.setProjectionMatrix(camera.combined);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            player.getHitbox().draw(shapeRenderer);
            for (Bullet b:bulletArray){
                b.getHitbox().draw(shapeRenderer);
            }
            for (Object obj : renderOrder) {
            if (obj instanceof entityAnimate) {
                ((entityAnimate) obj).monster.getHitbox().draw(shapeRenderer);;
            }
        }
        }
        batch.end();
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
        if (backgroundMusic != null) {
            backgroundMusic.stop();
        }
    }

    @Override
    public void dispose() {
        if (monsters != null) {
            for (entityAnimate m : monsters) {
                m.dispose();
            }
        }
    }

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.ESCAPE) {
            return true;
        }
        if (keycode == Input.Keys.D) {
            showHitbox = !showHitbox;
        }
        return true;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
