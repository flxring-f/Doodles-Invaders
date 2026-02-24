package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Slime extends Monster {

    private float speed = 100f; // กำหนดค่าเริ่มต้น
    private float HP = 10f;
    private float frameDuration = 0.12f;
    private final float SCALE = 0.15f;
    private float stateTime = 0;
    private Texture[] frames_walk = new Texture[3]; // ปรับเป็น 3 ตาม Loop
    private boolean isAlive = true;
    private Vector2 position;
    
    // สร้างตัวแปรไว้เก็บ batch ที่ส่งมา
    private SpriteBatch batch;

    // 1. แก้ไข Constructor: เอา void ออก และเก็บค่า batch ไว้
    public Slime(SpriteBatch batch) {
        this.batch = batch;
        for (int i = 0; i < 3; i++) {
            // หมายเหตุ: จริงๆ ควรโหลดจากข้างนอกแล้วส่งเข้ามาจะประหยัด RAM กว่าครับ
            frames_walk[i] = new Texture("monster/Normal_Slime_Walk" + (i + 1) + ".png");
        }
        position = new Vector2(1280 / 2f, 50);
    }

    public void update(float delta) { // รับค่า delta มาจาก render loop
        if (HP <= 0) {
            isAlive = false;
        }
        
        if (isAlive) {
            stateTime += delta; // เพิ่มเวลาเพื่อให้ Animation ขยับ
            position.x -= speed * delta;
        }
    }

    public void draw() {
        if (!isAlive) return;

        int index = (int) (stateTime / frameDuration) % frames_walk.length;
        Texture currentTexture = frames_walk[index];

        float width = currentTexture.getWidth() * SCALE;
        float height = currentTexture.getHeight() * SCALE;

        batch.draw(currentTexture, position.x, position.y, width, height);
    }
    
    public void dispose() {
        for (Texture tex : frames_walk) {
            if (tex != null) tex.dispose();
        }
    }
}