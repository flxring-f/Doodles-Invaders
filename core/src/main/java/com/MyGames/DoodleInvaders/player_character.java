package com.MyGames.DoodleInvaders;

import com.MyGames.DoodleInvaders.entity.Tower;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class player_character {

    private Texture[] frames_walk_atk = new Texture[3];
    private Texture[] frames_walk = new Texture[3];
    private Texture stop_walk = new Texture("player/OC_stop.png");
    private Texture stop_walk_atk = new Texture("player/OC_stop_atk.png");
    private int[] walkOrder = {0, 1, 2}; // ลำดับเฟรมทุกอันที่ มี index = 3
    private float stateTime = 0;
    private float frameDuration = 0.12f;
    private Vector2 position;
    private float speed = 500f;
    private final float SCALE = 0.15f;
    private boolean isMoving = false;
    private boolean isAutofire = true;
    private boolean isGateActive = false;

    //status variable
    int LV, Speed, Base_DMG, XP, Max_XP, Gate_Skill, Max_Gate, Boost_XP, Boost_Gate;
    float FireRate;

    int Boost_Damage, Weakness, StunChance, Burn, Knockback, Slow, Boost_Firerate;
    String BulletType;
    String Name_Gate;
    String[] SkillData;
    boolean ActivatedPoison, ActivatedFrost, ActivatedFlame, ActivatedWind, ActivatedElectric, isLevelUp;
    float shootTimer = 0f;
    Tower town;

    public player_character(Tower town) {
        for (int i = 0; i < 3; i++) {
            frames_walk[i] = new Texture("player/OC_walk" + (i + 1) + ".png");
            frames_walk_atk[i] = new Texture("player/OC_walk-atk" + (i + 1) + ".png");
        }

        position = new Vector2(1280 / 2f, 50);

        LV = 1;
        Speed = 10;
        Base_DMG = 20;
        FireRate = 1.0f;
        XP = 0;
        Max_XP = 100;
        Gate_Skill = 0;
        Max_Gate = 100;
        Boost_Firerate = 0;
        Boost_Damage = 0;
        Boost_XP = 0; //as percentage
        Boost_Gate = 0;
        ActivatedElectric = false;
        ActivatedFlame = false;
        ActivatedFrost = false;
        ActivatedPoison = false;
        ActivatedWind = false;
        this.town = town;
    }

    public Vector2 getPositionY() {
        return position.Y;
    }

    public Vector2 getPositionX() {
        return position.X;
    }

    public Vector2 getPosition() {
        return position;
    }

    public void update(float delta, boolean waveActive) {
        isMoving = false; // รีเซ็ตสถานะในทุกเฟรม

        // ตรวจสอบการกดปุ่ม
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            position.y += speed * delta;
            isMoving = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            position.y -= speed * delta;
            isMoving = true;
        }
        // if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
        //     position.x += speed * delta;
        //     isMoving = true;
        // }
        // if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
        //     position.x -= speed * delta;
        //     isMoving = true;
        // }
        if (waveActive) {
            shootTimer += delta;

            if (shootTimer >= FireRate) {
                shoot();
                shootTimer = 0;
            }
        }
        
        // อัปเดตเวลา Animation เฉพาะตอนที่เคลื่อนที่เท่านั้น
        if (isMoving) {
            stateTime += delta;
        } else {
            stateTime = 0;
        }

        float drawnWidth = frames_walk[0].getWidth() * SCALE;
        //เเกน y
        if (position.y < 0) {
            position.y = 0;
        }
        if (position.y > 450 - drawnWidth + (drawnWidth / 2f)) {
            position.y = 450 - drawnWidth + (drawnWidth / 2f);
        }
        //เเกน x
        position.x = 150;
    }

    public void draw(SpriteBatch batch) {
        Texture currentTexture;

        if (isMoving) {
            if (isAutofire == true) {
                int index = (int) (stateTime / frameDuration) % walkOrder.length;
                currentTexture = frames_walk_atk[walkOrder[index]];
            } else {
                int index = (int) (stateTime / frameDuration) % walkOrder.length;
                currentTexture = frames_walk[walkOrder[index]];
            }
        } else {
            if (isAutofire == true) {
                currentTexture = stop_walk_atk;
            } else {
                currentTexture = stop_walk;
            }
        }

        float width = currentTexture.getWidth() * SCALE;
        float height = currentTexture.getHeight() * SCALE;

        batch.draw(currentTexture, position.x, position.y, width, height);
    }

    public void dispose() {
        for (int i = 0; i < 3; i++) {
            if (frames_walk_atk != null) {
                frames_walk_atk[i].dispose();
            }
            if (frames_walk != null) {
                frames_walk[i].dispose();
            }
        }
        stop_walk_atk.dispose();
        stop_walk.dispose();
    }
    public Hitbox getHitbox(){
        return town.dmgbox;
    }

    public Bullet shoot() {
        return new Bullet(275, position.y + 25, Damage());
    }

    public float Damage() {
        return Base_DMG * ((100 + Boost_Damage) / 100);
    }

    public void setSpeed() {
        Speed += 5;
    }

    public void setDamage() {
        Boost_Damage += 5;
    }

    public void setFirerate() {
        Boost_Firerate -= 0.1f;
    }

    public void setXP(int xp) {
        XP += xp;
        if (XP >= Max_XP) {
            XP -= Max_XP;
            LV += 1;
            isLevelUp = true;
            Max_XP += 10;
        }
    }

    public void setMP() {
        Gate_Skill += 10 * ((100 + Boost_Gate) / 100);
        if (Gate_Skill > 100) {
            Gate_Skill = 100;
        }
    }

    public void setBoostXP() {
        Boost_XP += 5;
    }

    public void setBoostGate() {
        Boost_Gate += 5;
    }

    public void setMaxHP() {
        if (town.MaxHealth+10 > 100){
            town.MaxHealth = 100;
        }
        else{
            town.MaxHealth += 10;
        }
    }
        

    public void Poison() {
        if (!ActivatedPoison) {
            ActivatedPoison = true;
        }
    }

    public void Burn() {
        if (!ActivatedFlame) {
            ActivatedFlame = true;
        }
    }

    public void Frost() {
        if (!ActivatedFrost) {
            ActivatedFrost = true;
        }
    }

    public void Electric() {
        if (!ActivatedElectric) {
            ActivatedElectric = true;
        }
    }

    public void Wind() {
        if (!ActivatedWind) {
            ActivatedWind = true;
        }
    }

    public void Common(String x) {
        if (x.equals("SpeedBoost")) {
            setSpeed();
        } else if (x.equals("FirerateUp")) {
            setFirerate();
        } else {
            setDamage();
        }
    }

    public void Rare(String x) {
        if (x.equals("TowerHealth")) {
            setMaxHP();
        } else if (x.equals("ExpBoost")) {
            setBoostXP();
        } else {
            setBoostGate();
        }
    }

    public void Epic(String x) {
        if (x.equals("Poison")) {
            Poison();
        } else if (x.equals("Frost")) {
            Frost();
        } else if (x.equals("Flame")) {
            Burn();
        } else if (x.equals("Wind")) {
            Wind();
        } else {
            Electric();
        }
    }

    public void Legendary(String x) {
        if (x.equals("Thunderball")) {
            Base_DMG = 15;
        } else if (x.equals("Laser")) {
            Base_DMG = 5;
            FireRate = 0.5f;
        } else {
            Base_DMG = 30;
            FireRate = 1.5f;
        }
    }

    public void changeGate(String gate) {
        this.Name_Gate = gate;
    }

    public void UseSkill(){
        if(Gate_Skill == 100 && isGateActive == false){
            isGateActive = true;
            if(Name_Gate.equals("EnchantedMagic")){
                Boost_Damage += 100;
            }
            if(Name_Gate.equals("MinigunSpell")){
                
            }
            if(Name_Gate.equals("BaseRegen")){
                
            }
            if(Name_Gate.equals("ShockWave")){
                
            }
            if(Name_Gate.equals("AdrenalineRush")){
                
            }
            if(Name_Gate.equals("BaseShield")){
                
            }
            if(Name_Gate.equals("PoisonGas")){
                
            }
            if(Name_Gate.equals("Blizzard")){
                
            }
            if(Name_Gate.equals("RingofFire")){
                
            }
            if(Name_Gate.equals("Tornado")){
                
            }
            if(Name_Gate.equals("ThunderStorm")){
                
            }
            if(Name_Gate.equals("AcornNuke")){
                
            }
            if(Name_Gate.equals("Hyperbeam")){
                
            }
            if(Name_Gate.equals("LightningBeam")){
                
            }
        }
    }

    public void EndSkill(){
        if(Name_Gate.equals("EnchantedMagic")){
            Boost_Damage -= 100;
        }
        if(Name_Gate.equals("MinigunSpell")){
            
        }
        if(Name_Gate.equals("BaseRegen")){
                
        }
        if(Name_Gate.equals("ShockWave")){
                
        }
        if(Name_Gate.equals("AdrenalineRush")){
                
        }
        if(Name_Gate.equals("BaseShield")){
                
        }
        if(Name_Gate.equals("PoisonGas")){
                
        }
        if(Name_Gate.equals("Blizzard")){
            
        }
        if(Name_Gate.equals("RingofFire")){       

        }
        if(Name_Gate.equals("Tornado")){
                
        }
        if(Name_Gate.equals("ThunderStorm")){
            
        }
        if(Name_Gate.equals("AcornNuke")){
            
        }
        if(Name_Gate.equals("Hyperbeam")){
            
        }
        if(Name_Gate.equals("LightningBeam")){
            
        }
    }
}
