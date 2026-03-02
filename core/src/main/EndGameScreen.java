package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Screen; //import Screen เพื่อให้ classนี้สามารถเป็นหน้าจอที่แสดงผลเมื่อจบเกมได้
import com.badlogic.gdx.Gdx; //import Gdx เพื่อใช้ในการล้างหน้าจอและวาดข้อความบนหน้าจอ
import com.badlogic.gdx.graphics.GL20; //import GL20 เพื่อใช้ในการล้างหน้าจอและจัดการกับการแสดงผลของข้อความบนหน้าจอ
import com.badlogic.gdx.graphics.g2d.SpriteBatch; //import SpriteBatch เพื่อใช้ในการวาดข้อความบนหน้าจอและจัดการกับการแสดงผลของข้อความ   
import com.badlogic.gdx.graphics.g2d.BitmapFont; // import BitmapFont เพื่อใช้ในการแสดงข้อความบนหน้าจอ

public class EndGameScreen implements Screen { // classนี้จะเรียกใช้เมื่อจบเกมเราจะสร้างobjectนี้ขึ้นมาเพื่อแสดงผลว่าเราแพ้หรือชนะรับbooleanมาจากGamePlayเพื่อเช็คสถานะว่าเราชนะหรือแพ้แล้วแสดงผลออกมาในrender

    private boolean isWin; // ใช้เก็บสถานะว่าเราชนะหรือแพ้เพื่อแสดงผลในrender
    private SpriteBatch batch; // ใช้สำหรับวาดข้อความบนหน้าจอ
    private BitmapFont font; // ใช้สำหรับกำหนดรูปแบบของข้อความที่จะแสดงบนหน้าจอ

    public EndGameScreen(boolean isWin) { // constructor ที่รับค่า boolean เพื่อกำหนดสถานะว่าเราชนะหรือแพ้และสร้าง SpriteBatch และ BitmapFont เพื่อใช้ในการแสดงผลข้อความบนหน้าจอ
        this.isWin = isWin; // กำหนดสถานะว่าเราชนะหรือแพ้
        batch = new SpriteBatch(); // สร้าง SpriteBatch เพื่อใช้ในการวาดข้อความบนหน้าจอ
        font = new BitmapFont(); // สร้าง BitmapFont เพื่อใช้ในการกำหนดรูปแบบของข้อความที่จะแสดงบนหน้าจอ
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();

        if (isWin) {
            font.draw(batch, "YOU WIN!", 200, 300);
        } else {
            font.draw(batch, "GAME OVER", 200, 300);
        }

        batch.end();
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}