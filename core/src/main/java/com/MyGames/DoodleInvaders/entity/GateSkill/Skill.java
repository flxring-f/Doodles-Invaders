package com.MyGames.DoodleInvaders.entity.GateSkill;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;

public abstract class Skill {

    public Vector2 position = new Vector2();
    public float speed = 500f;
    public TextureAtlas.AtlasRegion Skill;
    public boolean active = true;
    private boolean stop;

    public abstract void draw(SpriteBatch batch);

    public abstract void update(float delta);

    public abstract boolean checkActive();
}
