package com.MyGames.DoodleInvaders;

import static com.MyGames.DoodleInvaders.Main.atlas;

import java.time.chrono.HijrahChronology;

import com.MyGames.DoodleInvaders.entity.Tower;
import com.MyGames.DoodleInvaders.entity.GateSkill.*;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class GamePlay implements Screen, InputProcessor {

    private final Main game;
    private SpriteBatch batch;
    private Texture mainTexture;
    private Texture mainTexture2;
    private Texture background;
    private FitViewport viewport;
    private OrthographicCamera camera;
    private Music backgroundMusic;

    private Player_character player;
    private Array<Bullet> bulletArray;
    private Array<SkillHitbox> kaboomArray;
    private Array<EffectAnimate> skillArray;
    private boolean checkWave;
    private RNG rng = new RNG();
    private Cooldown cd = new Cooldown();

    private Array<EntityAnimate> monsters;
    private float spawntimer = 3f;
    private float bullettimer = 0f;
    private float newwavetimer = 5f;
    private float bosstimer = 0f;
    private float lasertimer = 0f;
    private float skilltimer = 0f;
    private float freezetimer = 0f;
    private boolean freezeNow = false;
    private Wave wave = new Wave();
    private int currentWave = 0;
    private String MonsName = "";
    private int spawncount = 0;
    private boolean bossattack = false;
    private boolean skillstart = false;
    private float skillstop;

    private Array<Object> renderOrder;
    private Tower town;
    private boolean showHitbox = false;
    private ShapeRenderer shapeRenderer;

    private StatusUi statusUi;
    public SkillHitbox Ult_Hitbox;
    private SelectSkill skillOverlay;
    protected Stage uiStage;
    public static boolean isGamePaused = false;

    public GamePlay(Main game) {
        this.game = game;
        System.out.println(Gdx.graphics.getWidth() + " " + Gdx.graphics.getHeight());
    }

    @Override
    public void show() {
        InputMultiplexer multiplexer = new InputMultiplexer();
        
        
//Atlas Debug
//==========================================================================
        // for (TextureAtlas.AtlasRegion r : game.atlas.getRegions()) {
        //     System.out.println(r.name);
        // }
//==========================================================================
        renderOrder = new Array<>();
        statusUi = new StatusUi();
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Main_Theme.mp3"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.6f);
        backgroundMusic.play();

        bulletArray = new Array<>();
        kaboomArray = new Array<>();
        skillArray = new Array<>();
        town = new Tower();
        player = new Player_character(town);

        monsters = new Array<>();
        uiStage = new Stage(new ScreenViewport());
//==============================wave==============================================================
        skillOverlay = new SelectSkill(skillId ->{
        player.getCard(skillId);
        isGamePaused = false;
        });
        skillOverlay.setVisible(false);
        uiStage.addActor(skillOverlay);
//============================================================================================
        mainTexture = new Texture("maps/battle_area.JPG");
        mainTexture2 = new Texture("maps/Blizzard_area.png");
        background = mainTexture;
        
        batch = game.batch;
        shapeRenderer = new ShapeRenderer();
        camera = new OrthographicCamera();
        viewport = new FitViewport(1280, 720, camera);
        multiplexer.addProcessor(uiStage);
        multiplexer.addProcessor(this);
        Gdx.input.setInputProcessor(multiplexer);
        
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (GamePlay.isGamePaused){
            uiStage.act(delta);
            uiStage.draw();
            System.out.println("Rendering Game...");
            return;
        }
        if (player.isLevelUp) {
            skillOverlay.open();
            GamePlay.isGamePaused = true;
            player.isLevelUp = false;
            
        }
        player.update(delta, checkWave);
        for (EntityAnimate m : monsters) {
            if(m.monster.type == "Boss"){
                if(bossattack){
                    m.monster.isAttack = true;
                }
                else{
                    m.monster.isAttack = false;
                }
            }
            m.update(delta);
        }
        
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        if(freezeNow){
            freezetimer += delta;
            if(freezetimer >= 3f){
                background = mainTexture;
                freezetimer = 0;
                freezeNow = false;
            }
        }

        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        
        // for (entityAnimate m : monsters) {
        //     m.draw(batch);
        //     m.update(delta);
        // }
        if (bullettimer >= player.FireRate * ((100f - (float) player.Boost_Firerate) / 100f)) {
            bulletArray.add(player.shoot());
            bullettimer = 0;
        }
        town.draw(batch);
        for (Bullet b : bulletArray) {
            b.draw(batch);
            b.update(delta);
        }

        if (wave.CheckRun() == false && newwavetimer >= 5f) {
            currentWave++;
            newwavetimer = 0;
            wave.WaveRun = true;
            if (currentWave == 1) {
                wave.startWave(10, 10, 10, 0, 0, 0);
            } else if (currentWave == 2) {
                wave.startWave(10, 10, 10, 5, 5, 5);
            } else if (currentWave == 3){
                wave.startBossWave();
                EntityAnimate boss = new EntityAnimate(atlas, "Boss", 0);
                boss.draw(batch);
                monsters.add(boss);
                backgroundMusic.stop();
                backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("sound/Boss_Theme.mp3"));
                backgroundMusic.setLooping(true);
                backgroundMusic.setVolume(0.6f);
                backgroundMusic.play();
            }
            else {
                game.setScreen(new EndGameScreen(game, true));
            }
        }

        if(wave.CheckBoss()){
            if(!bossattack){
                bosstimer += delta;    
            }
            if(bosstimer >= 3f){
                if(spawncount != 5){
                    EntityAnimate m = new EntityAnimate(atlas, rng.monRNG(), rng.LaneRNG());
                    monsters.add(m);
                    m.draw(batch);
                    bosstimer = 0;
                    spawncount++;
                }
                else{
                    EntityAnimate m = new EntityAnimate(atlas, "Tongue", 0);
                    monsters.add(m);
                    m.draw(batch);
                    bosstimer = 0;
                    bossattack = true;
                    spawncount = 0;
                }
            }
        }

        if (wave.CheckRun()) {
            bullettimer += delta;
            if(!wave.CheckBoss()){
                spawntimer += delta;
            }
            if(player.BulletType.equals("PiercingLaser")){
                lasertimer += delta;
            }
        }

        if (spawntimer >= 3f && MonsName.equals("STOP") == false) {
            MonsName = wave.summon();
            if (MonsName != "STOP") {
                EntityAnimate spwn = new EntityAnimate(game.atlas, MonsName, rng.LaneRNG());
                monsters.add(spwn);
                spwn.draw(batch);
                spawntimer = 0;
            }
        } else if (wave.CheckRun() == false) {
            spawntimer = 0;
            monsters.clear();
            MonsName = "";
            newwavetimer += delta;
        }

// รวมทุกอย่างที่จะต้อง sort
        renderOrder.clear();
        renderOrder.add(player);
        for (EntityAnimate m : monsters) {
            renderOrder.add(m);
        }
// sort ตาม Y (ใคร Y มาก วาดก่อน)
        renderOrder.sort((a, b) -> {
            float y1 = (a instanceof Player_character) ? ((Player_character) a).getPosition().y : ((EntityAnimate) a).getPosition().y;
            float y2 = (b instanceof Player_character) ? ((Player_character) b).getPosition().y : ((EntityAnimate) b).getPosition().y;
            return Float.compare(y2, y1);
        });
// วาดตามลำดับใหม่
        for (Object obj : renderOrder) {
            if (obj instanceof Player_character) {
                ((Player_character) obj).draw(batch);
            } else {
                ((EntityAnimate) obj).draw(batch);
            }
        }

        Array<Bullet> BulletToRemove = new Array<>();
        Array<EntityAnimate> MonsToRemove = new Array<>();
        for (Bullet b : bulletArray) {
            if(player.BulletType.equals("PiercingLaser")){
                BulletToRemove.add(b);
            }
            for (EntityAnimate m : monsters) {
                if (b.ammobox.box.overlaps(m.getHitbox().box)) {
                    if(player.BulletType.equals("MagicNormal")){
                        BulletToRemove.add(b);
                    }
                    else if(player.BulletType.equals("ExplosionMagic")){
                        SkillHitbox kaboom = new SkillHitbox("Boom",b.position.x-100, b.position.y - 100, 300, 300,(int)b.damage,0,0,0,0,70);
                        TextureAtlas.AtlasRegion kaboomEffect = Main.atlas.findRegion("ExplosionEffect");
                        batch.draw(kaboomEffect,b.position.x - 100,b.position.y - 100,300,300);
                        BulletToRemove.add(b);
                        kaboomArray.add(kaboom);
                    }
                    else if(player.BulletType.equals("ThunderBall")){
                        BulletToRemove.add(b);
                        if (rng.rand.nextFloat(100) <= 50) {
                            m.monster.isMoving = false;
                            m.monster.freeze = 0;
                            Runnable unfreeze = new Runnable() {
                                public void run(){
                                    m.monster.freeze = 1;
                                    m.monster.isMoving = true;
                                }
                            };
                            cd.startTimer(2, unfreeze);
                        }
                    }
                    player.setMP();
                    m.monster.HP -= b.damage * ((100 + m.monster.Weakness) / 100);
                    if(player.ActivatedElectric){
                        if (rng.rand.nextFloat(100) <= 25) {
                            m.monster.isMoving = false;
                            m.monster.freeze = 0;
                            Runnable unfreeze = new Runnable() {
                                public void run(){
                                    m.monster.freeze = 1;
                                    m.monster.isMoving = true;
                                }
                            };
                            cd.startTimer(2, unfreeze);
                        }
                    }
                    if(player.ActivatedFlame){
                        m.monster.burn += 10;
                        Runnable onEnd = new Runnable() {
                            public void run() {
                                m.monster.burn -= 10;
                            }
                        };
                        cd.startTimer(2, onEnd);
                    }
                    if(player.ActivatedFrost && m.monster.type != "Boss"){
                        m.monster.slowness += 10;
                        Runnable onEnd = new Runnable() {
                            public void run() {
                                m.monster.slowness -= 10;
                            }
                        };
                        cd.startTimer(2, onEnd);
                    }
                    if(player.ActivatedPoison){
                        m.monster.Weakness += 10;
                        Runnable onEnd = new Runnable() {
                            public void run() {
                                m.monster.Weakness -= 10;
                            }
                        };
                        cd.startTimer(2, onEnd);
                    }
                    if(player.ActivatedWind && m.monster.type != "Boss"){
                        m.monster.getPosition().x += 80;
                    }
                }
            }
        }

        for (EntityAnimate m : monsters){
            for(SkillHitbox b : kaboomArray){
                if(b.box.overlaps(m.monster.getHitbox().box)){
                    m.monster.HP -= b.dmg;
                    if(m.monster.type != "Boss"){
                        m.monster.getPosition().x += b.knockback_pixel;    
                    }
                    
                }
            }
        }

        kaboomArray.clear();

        for (EntityAnimate m : monsters) {
            if (m.getHitbox().box.overlaps(town.dmgbox.box)) {
                MonsToRemove.add(m);
                if(!wave.CheckBoss()){
                    wave.mon_died();    
                }
                if(town.ShieldEnable){
                    town.ShieldEnable = false;
                    player.isGateActive = false;
                }
                else{
                    town.Health -= m.monster.DMG;    
                }
                
                if (town.Health <= 0) {
                    game.setScreen(new EndGameScreen(game, false));
                }
            }
        }
        
        if (player.gate_hitbox_made) {
            Ult_Hitbox = player.Ult_Hitbox;
            if(!Ult_Hitbox.name.equals("Blizzard")){
                EffectAnimate tmp = new EffectAnimate(atlas,Ult_Hitbox.name,275, player.getPosition().y);
                skillArray.add(tmp);
                skillstart = true;
                if(Ult_Hitbox.name.equals("AcornNuke")){
                    skillstop = 0.25f;
                }
                else if(Ult_Hitbox.name.equals("Shock_Wave")){
                    skillstop = 0.4f;
                }
                else if(Ult_Hitbox.name.equals("HyperBeam")){
                    skillstop = 0.5f;
                    player.getPosition().y = 225;
                }
                else if(Ult_Hitbox.name.equals("ThunderStorm")){
                    skillstop = 1f;
                }
                else if(Ult_Hitbox.name.equals("RingOfFire") || Ult_Hitbox.name.equals("PoisonGas")){
                    skillstop = 3f;
                }
                else{
                    skillstop = 0.5f; 
                }
            }
            else{
                freezeNow = true;
                background = mainTexture2;
            }
            for (EntityAnimate m : monsters) {
                if (Ult_Hitbox.box.overlaps(m.getHitbox().box)) {
                    m.monster.HP -= Ult_Hitbox.dmg;
                    m.monster.Weakness += Ult_Hitbox.weakness;
                    m.monster.slowness += Ult_Hitbox.slowness;
                    m.monster.burn += Ult_Hitbox.burn_damage;
                    if (rng.rand.nextFloat(100) <= Ult_Hitbox.stun_chance) {
                        m.monster.isMoving = false;
                        m.monster.freeze = 0;
                    }
                    m.monster.getPosition().x += Ult_Hitbox.knockback_pixel;

                    Runnable onEnd = new Runnable() {
                        public void run() {
                            m.monster.Weakness -= Ult_Hitbox.weakness;
                            m.monster.slowness -= Ult_Hitbox.slowness;
                            m.monster.burn -= Ult_Hitbox.burn_damage;
                        }
                    };
                    Runnable onEndStun = new Runnable() {
                        public void run() {
                            m.monster.isMoving = true;
                            m.monster.freeze = 1;
                        }
                    };
                    cd.startTimer(5, onEnd);
                    cd.startTimer(2, onEndStun);
                }
            }
            player.gate_hitbox_made = false;
        }

        if(skillstart){
            skilltimer += delta;
            if(skilltimer >= skillstop){
                skillArray.clear();
                skilltimer = 0;
                skillstart = false;
            }
        }

        for(EffectAnimate s: skillArray){
            s.draw(batch);
            s.update(delta);
        }

        for (EntityAnimate m : monsters) {
            if (m.monster.burn != 0) {
                m.monster.burnTimer += delta;
                if (m.monster.burnTimer >= 1f) {
                    m.monster.burnTimer = 0;
                    m.monster.HP -= m.monster.burn;
                }
            }
        }

        for(EntityAnimate m: monsters){
            if (m.monster.HP <= 0) {
                if(m.monster.type == "Boss"){
                    wave.WaveBoss = false;
                    wave.mon_died();
                    MonsToRemove.add(m);
                }
                else if(m.monster.type == "Tongue"){
                    m.monster.isAlive = false;
                    if(m.monster.getPosition().x >= 1280){
                        bossattack = false;
                        MonsToRemove.add(m);
                    }
                }
                else{
                    MonsToRemove.add(m);
                    if(!wave.CheckBoss()){
                        wave.mon_died();
                        player.setXP(m.monster.XP);
                    }        
                }
            }
        }

        batch.end();

        if(player.BulletType.equals("PiercingLaser")){
            if(lasertimer >= 0.5f){
                bulletArray.removeAll(BulletToRemove, true);
                lasertimer = 0;
            }
        }
        else{
            bulletArray.removeAll(BulletToRemove, true);    
        }
        monsters.removeAll(MonsToRemove, true);
        
        MonsToRemove.clear();
        BulletToRemove.clear();
        uiStage.act(delta);
        uiStage.draw();
        
        if (showHitbox) {
            shapeRenderer.setProjectionMatrix(camera.combined);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            player.getHitbox().draw(shapeRenderer);
            for (Bullet b : bulletArray) {
                b.getHitbox().draw(shapeRenderer);
            }
            for (EntityAnimate m : monsters) {
                m.getHitbox().draw(shapeRenderer);
            }
            shapeRenderer.end();
        }
        
        statusUi.drawUIPlayer(
                shapeRenderer,
                batch,
                game.font,
                town.Health,
                town.MaxHealth,
                player.Gate_Skill,
                player.Max_Gate,
                player.LV
        );
        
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
            for (EntityAnimate m : monsters) {
                m.dispose();
            }
        }
        if (uiStage != null) {
                uiStage.dispose();
    }
        if (bulletArray != null){
        for (Bullet b : bulletArray) {
                b.dispose();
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
        if (keycode == Input.Keys.Z) {
            player.UseSkill();
        }
        if (keycode == Input.Keys.N) {
            game.setScreen(new EndGameScreen(game, false));
        }
        if (keycode == Input.Keys.T) {
            game.setScreen(new EndGameScreen(game, true));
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
