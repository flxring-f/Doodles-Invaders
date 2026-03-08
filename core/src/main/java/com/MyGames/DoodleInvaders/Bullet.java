package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class Bullet {

    public Vector2 position = new Vector2();
    public float FireRate;
    public float speed = 500f;
    public float damage;

    public TextureAtlas.AtlasRegion ammo;
    private Animation<TextureRegion> animation;
    private float stateTime = 0f;

    public Hitbox ammobox;
    public boolean active = true;

    private boolean stop;
    private String name = "";

    public Bullet(float x, float y, float dmg, String name) {

        this.position.set(x, y);
        this.name = name;
        this.damage = dmg;

        if (name.equals("MagicNormal")) {

            ammo = Main.atlas.findRegion("MagicNormal");
            ammobox = new Hitbox(x, y, 20, 20);

        } else if (name.equals("Frost_Magic")) {

            ammo = Main.atlas.findRegion("Magic_frost");
            ammobox = new Hitbox(x, y, 19.2f, 10.8f);

        } else if (name.equals("Flame_Magic")) {

            ammo = Main.atlas.findRegion("Magic_fire");
            ammobox = new Hitbox(x, y, 19.2f, 10.8f);

        } else if (name.equals("Poison_Magic")) {

            ammo = Main.atlas.findRegion("PoisonMagic");
            ammobox = new Hitbox(x, y, 20, 0);

        } else if (name.equals("ThunderBall")) {

            animation = new Animation<>(
                    0.07f,
                    Main.atlas.findRegions("ThunderBall"),
                    Animation.PlayMode.LOOP
            );

            ammobox = new Hitbox(x, y, 80, 80);

        } else if (name.equals("Wind_Magic")) {

            animation = new Animation<>(
                    0.07f,
                    Main.atlas.findRegions("WindMagic"),
                    Animation.PlayMode.LOOP
            );

            ammobox = new Hitbox(x, y, 80, 80);

        } else if (name.equals("PiercingLaser")) {

            animation = new Animation<>(
                    0.05f,
                    Main.atlas.findRegions("PiercingLaser"),
                    Animation.PlayMode.LOOP
            );

            ammobox = new Hitbox(x, y + 250, 1000, 50);

        } else {

            animation = new Animation<>(
                    0.06f,
                    Main.atlas.findRegions("ExplosionMagic"),
                    Animation.PlayMode.LOOP
            );

            ammobox = new Hitbox(x, y, 80, 80);
        }
    }

    public void draw(SpriteBatch batch) {

        if (name.equals("MagicNormal") || name.equals("Frost") || name.equals("Flame_Magic") || name.equals("Poison_Magic")) {

            batch.draw(ammo, position.x, position.y, 30, 30);

        } else {

            TextureRegion frame = animation.getKeyFrame(stateTime, true);

            if (name.equals("PiercingLaser")) {
                batch.draw(frame, position.x - 25, position.y - 35, 1280, 150);
            } else {
                batch.draw(frame, position.x, position.y, 80, 80);
            }
        }
    }

    public void update(float delta) {

        if (GamePlay.isGamePaused) {
            return;
        }

        stateTime += delta;

        if (!name.equals("PiercingLaser")) {
            position.x += speed * delta;
        }

        ammobox.update(position.x, position.y);

        if (position.x > Gdx.graphics.getWidth()) {
            active = false;
        }
    }

    public Hitbox getHitbox() {
        return ammobox;
    }

    public boolean checkActive() {
        return active;
    }

    public void dispose() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispose'");
    }
}
