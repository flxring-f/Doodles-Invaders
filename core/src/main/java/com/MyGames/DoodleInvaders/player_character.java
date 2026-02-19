package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class player_character {
    private Texture img;
    private Vector2 position;
    private float speed = 500f; 
    private final float SCALE = 0.15f; 

    public player_character() {
        img = new Texture("player/Oc_stop.png"); 
        position = new Vector2(1280 / 2f - (img.getWidth() * SCALE) / 2f, 50); 
    }

    public void update(float delta) {
        // การเดิน
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            position.y += speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            position.y -= speed * delta;
        }

        // ขอบ
        float drawnWidth = img.getWidth() * SCALE;
        if (position.y < 0) position.y = 0;
        if (position.y > 1280 - drawnWidth) position.y = 1280 - drawnWidth+(drawnWidth/2f);
    }

    public void draw(SpriteBatch batch) {
        float width = img.getWidth() * SCALE;
        float height = img.getHeight() * SCALE;
        batch.draw(img, position.x, position.y, width, height);
    }

    public void dispose() {
        if (img != null) img.dispose(); 
    }
}