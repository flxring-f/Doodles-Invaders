package com.MyGames.DoodleInvaders;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.InputAdapter;

public class Hitbox {
    public Rectangle box;
    public Hitbox(float x,float y,float w,float h){
        box = new Rectangle(x,y,w,h);
    }
    public void update(float x,float y){
        if (GamePlay.isGamePaused){
            return;
        }
        box.setPosition(x,y);
    }
    public void draw(ShapeRenderer shapeRenderer) {
        shapeRenderer.rect(box.x, box.y, box.width, box.height);
    }
    public void dispose(){
        
    }
}
