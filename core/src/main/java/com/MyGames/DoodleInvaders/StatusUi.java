package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class StatusUi {

    private OrthographicCamera camera;
    private Viewport viewport;

    public StatusUi() {

        camera = new OrthographicCamera();
        viewport = new ScreenViewport(camera);

        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        // System.out.print(Gdx.graphics.getWidth() + " " + Gdx.graphics.getHeight());
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void drawUIPlayer(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont font,
            int hp, int maxHp,
            int mp, int maxMp,
            int level) {

        viewport.apply();

        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);

        float hpWidth = (hp / (float) maxHp) * 300;
        float mpWidth = (mp / (float) maxMp) * 300;

        float textX = 20;
        float barX = 160;

        float hpY = Gdx.graphics.getHeight()*0.97f;
        float mpY = hpY-40;

        // TEXT
        batch.begin();
        font.draw(batch, "HP: " + hp + "/" + maxHp, textX, hpY);
        font.draw(batch, "MP: " + mp + "/" + maxMp, textX, mpY);
        font.draw(batch, "LV: " + level, textX, mpY - 40);
        batch.end();

        // BAR
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(1, 0, 0, 1);
        shapeRenderer.rect(barX, hpY - 15, hpWidth, 20);

        shapeRenderer.setColor(0, 0, 1, 1);
        shapeRenderer.rect(barX, mpY - 15, mpWidth, 20);

        shapeRenderer.end();

        // FRAME
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        shapeRenderer.rect(barX, hpY - 15, 300, 20);
        shapeRenderer.rect(barX, mpY - 15, 300, 20);

        shapeRenderer.end();
    }

    public void drawUIBoss(ShapeRenderer shapeRenderer, SpriteBatch batch, BitmapFont font,
            int hp, int maxHp) {

        viewport.apply();

        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);

        float hpWidth = (hp / (float) maxHp) * 600;

        float barX = 400;
        float barY = 720;

        // TEXT
        batch.begin();
        font.draw(batch, "BOSS: " + hp + "/" + maxHp, barX, barY + 40);
        batch.end();

        // BAR
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(1, 0, 0, 1);
        shapeRenderer.rect(barX, barY, hpWidth, 25);

        shapeRenderer.end();

        // FRAME
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        shapeRenderer.rect(barX, barY, 600, 25);

        shapeRenderer.end();
    }
}
