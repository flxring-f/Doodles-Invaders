package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class StatusUi {
    FitViewport viewport;
    public void drawUIPlayer(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont font,
            int hp, int maxHp,
            int mp, int maxMp,
            int level) {
        
        float hpWidth = (hp / (float) maxHp) * 300;
        float mpWidth = (mp / (float) maxMp) * 300;

        float textX = 20;
        float barX = 160;   // จุดเริ่มหลอดหลังตัวหนังสือ

        // TEXT
        batch.begin();
        font.draw(batch, "HP: " + hp + "/" + maxHp, textX, 700);
        font.draw(batch, "MP: " + mp + "/" + maxMp, textX, 670);
        font.draw(batch, "LV: " + level, textX, 640);
        batch.end();

        // HP BAR
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(1, 0, 0, 1);
        shapeRenderer.rect(barX, Gdx.graphics.getHeight()*0.96f-5, hpWidth, 20);

        // MP BAR
        shapeRenderer.setColor(0, 0, 1, 1);
        shapeRenderer.rect(barX, Gdx.graphics.getHeight()*0.91f+5, mpWidth, 20);
        shapeRenderer.end();

        // กรอบ
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.rect(barX, Gdx.graphics.getHeight()*0.96f-5, 300, 20);
        shapeRenderer.rect(barX, Gdx.graphics.getHeight()*0.91f+5, 300, 20);
        shapeRenderer.end();
    }

    public void drawUIBoss(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont font,
            int hp, int maxHp) {  
          
        float hpWidth = (hp / (float) maxHp) * 600;

        float barX = 500;
        float barY = 700;

        // TEXT
        batch.begin();
        font.draw(batch, "BOSS: " + hp + "/" + maxHp, barX - 150, barY + 25);
        batch.end();

        // BAR
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(1, 0, 0, 1);
        shapeRenderer.rect(barX, barY, hpWidth, 20);
        shapeRenderer.end();

        // FRAME
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.rect(barX, barY, 600, 20);
        shapeRenderer.end();
    }
}