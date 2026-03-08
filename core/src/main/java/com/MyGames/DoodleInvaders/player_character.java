package com.MyGames.DoodleInvaders;

import com.MyGames.DoodleInvaders.entity.Tower;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Player_character {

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
    public boolean isGateActive = false;
    private Cooldown cd = new Cooldown();

    //status variable
    int LV, Speed, Base_DMG, XP, Max_XP, Gate_Skill, Max_Gate, Boost_XP, Boost_Gate;
    float FireRate;

    int Boost_Damage, Weakness, StunChance, Burn, Knockback, Slow, Boost_Firerate, Boost_Speed;
    String BulletType = "MagicNormal";
    String Name_Gate = "RingOfFire";
    String[] SkillData;
    boolean ActivatedPoison, ActivatedFrost, ActivatedFlame, ActivatedWind, ActivatedElectric, isLevelUp;
    float shootTimer = 0f;
    Tower town;
    public boolean gate_hitbox_made = false;
    public SkillHitbox Ult_Hitbox;

    public Player_character(Tower town) {
        for (int i = 0; i < 3; i++) {
            frames_walk[i] = new Texture("player/OC_walk" + (i + 1) + ".png");
            frames_walk_atk[i] = new Texture("player/OC_walk-atk" + (i + 1) + ".png");
        }

        position = new Vector2(1280 / 2f, 50);

        LV = 1;
        Speed = 10;
        Base_DMG = 20;
        FireRate = 1f;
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
            position.y += speed * ((100 + (float) Speed) / 100) * delta;
            isMoving = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            position.y -= speed * ((100 + (float) Speed) / 100) * delta;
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
        // if (waveActive) {
        //     shootTimer += delta;

        //     if (shootTimer >= FireRate) {
        //         shoot();
        //         shootTimer = 0;
        //     }
        // }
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

    public Hitbox getHitbox() {
        return town.dmgbox;
    }

    public Bullet shoot() {
        return new Bullet(275, position.y + 25, Damage(), BulletType);
    }

    public int Damage() {
        return Base_DMG * ((100 + Boost_Damage) / 100);
    }

    public void setSpeed() {
        Speed += 5;
    }

    public void setDamage() {
        Boost_Damage += 5;
    }

    public void setFirerate() {
        Boost_Firerate += 5;
    }

    public void setXP(int xp) {
        XP += xp * (float)((100 + (float)Boost_XP) / 100);
        if (XP >= Max_XP) {
            XP -= Max_XP;
            LV += 1;
            isLevelUp = true;
            Max_XP += 10;
        }
    }

    public void setMP() {
        Gate_Skill += 10 * (float)((100 + (float)Boost_Gate) / 100);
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
        town.MaxHealth += 10;
        town.Health += 10;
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

    public void changeGate(String gate) {
        this.Name_Gate = gate;
        isGateActive = false;
    }

    public void UseSkill() {
        if (Gate_Skill == 100 && isGateActive == false) {
            isGateActive = true;
            if (Name_Gate.equals("EnchantedMagic")) {
                Boost_Damage += 100;
                Runnable onEnd = new Runnable() {
                    public void run() {
                        Boost_Damage -= 100;
                        Gate_Skill = 0;
                        isGateActive = false;
                    }
                };
                cd.startTimer(5, onEnd);
            }
            if (Name_Gate.equals("Minigun_Spell")) {
                int tmp = Boost_Firerate;
                Boost_Firerate = 80;
                Runnable onEnd = new Runnable() {
                    public void run() {
                        Boost_Firerate = tmp;
                        Gate_Skill = 0;
                        isGateActive = false;
                    }
                };
                cd.startTimer(3, onEnd);
            }
            if (Name_Gate.equals("Base_Regen")) {
                town.Health += (int) (town.MaxHealth / 4);
                if (town.Health >= town.MaxHealth) {
                    town.Health = town.MaxHealth;
                }
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("Shock_Wave")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, position.y, 1280, 60, (Base_DMG * ((100 + Boost_Damage) / 100)) / 5, 0, 0, 0, 0, 100);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("Adrenaline_Rush")) {
                Boost_Damage += 20;
                Boost_Speed += 20;
                Boost_Firerate += 20;
                Runnable onEnd = new Runnable() {
                    public void run() {
                        Boost_Damage -= 20;
                        Boost_Speed -= 20;
                        Boost_Firerate -= 20;
                        Gate_Skill = 0;
                        isGateActive = false;
                    }
                };
                cd.startTimer(5, onEnd);
            }
            if (Name_Gate.equals("Base_Shield")) {
                if (!town.ShieldEnable) {
                    town.ShieldEnable = true;
                    Gate_Skill = 0;
                    isGateActive = false;
                }
            }
            if (Name_Gate.equals("PoisonGas")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, 0, 25, 0, 0, 10, 0);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("Blizzard")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, 0, 10, 25, 0, 0, 0);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("RingOfFire")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, (Base_DMG * ((100 + Boost_Damage) / 100)) / 2, 25, 0, 0, 20, 0);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("Tornado")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, 0, 0, 0, 0, 0, 250);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("ThunderStorm")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, (Base_DMG * ((100 + Boost_Damage) / 100)) / 4, 0, 0, 25, 0, 0);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("AcornNuke")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, (Base_DMG * ((100 + Boost_Damage) / 100)) * 5, 0, 0, 0, 0, 0);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("HyperBeam")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, (Base_DMG * ((100 + Boost_Damage) / 100)) + (Base_DMG * ((100 + Boost_Damage) / 100)) / 2, 0, 0, 0, 0, 150);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("LightningBeam")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, 0, 1280, 450, (Base_DMG * ((100 + Boost_Damage) / 100)) * 3, 0, 0, 100, 0, 0);
                Gate_Skill = 0;
                isGateActive = false;
            }
            if (Name_Gate.equals("AdminPower")) {
                gate_hitbox_made = true;
                Ult_Hitbox = new SkillHitbox(Name_Gate,275, position.y, 1280, 60, 0, 0, 0, 0, 0, 150);
                Gate_Skill = 0;
                isGateActive = false;
            }
        }
    }

    public void getCard(String x) {
        if (x.equals("Speed_Boost")) {
            setSpeed();
        } else if (x.equals("Firerate_Boost")) {
            setFirerate();
        } else if (x.equals("Damage_Boost")) {
            setDamage();
        } else if (x.equals("Base_HP_Up")) {
            setMaxHP();
        } else if (x.equals("EXP_Boost")) {
            setBoostXP();
        } else if (x.equals("GateSkill_Boost")) {
            setBoostGate();
        } else if (x.equals("Poison_Magic")) {
            Poison();
        } else if (x.equals("Frost_Magic")) {
            Frost();
        } else if (x.equals("Flame_Magic")) {
            Burn();
        } else if (x.equals("Wind_Magic")) {
            Wind();
        } else if (x.equals("Electric_Magic")) {
            Electric();
        } else if (x.equals("ThunderBall")) {
            Base_DMG = 25;
            BulletType = "ThunderBall";
        } else if (x.equals("PiercingLaser")) {
            Base_DMG = 10;
            FireRate = 0.5f;
            BulletType = "PiercingLaser";
        } else if (x.equals("ExplosionMagic")) {
            Base_DMG = 40;
            FireRate = 1.5f;
            BulletType = "ExplosionMagic";
        } else {
            changeGate(x);
        }
    }
}
