package com.MyGames.DoodleInvaders;
import com.badlogic.gdx.math.*;;

public class Hitbox {
    private float x_axis,y_axis,width,height;
    private Rectangle box;
    public Hitbox(float x,float y,float w,float h){
        this.x_axis = x;
        this.y_axis = y;
        this.width = w;
        this.height = h;
        box = new Rectangle(x_axis,y_axis,width*0.8f,height*0.8f);
    }
    public void update(float stateTime){
        
    }
}
