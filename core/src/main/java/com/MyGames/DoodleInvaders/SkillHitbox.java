package com.MyGames.DoodleInvaders;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.InputAdapter;

public class SkillHitbox{
    public String name;
    public Rectangle box;
    public int dmg;
    public int weakness;
    public int slowness;
    public float stun_chance;
    public int burn_damage;
    public int knockback_pixel;
    public SkillHitbox(String name,float x,float y,float w,float h,int dmg,int weakness,int slowness,float stun_chance,int burn_damage,int knockback_pixel){
        box = new Rectangle(x,y,w,h);
        this.name = name;
        this.dmg = dmg;
        this.weakness = weakness;
        this.slowness = slowness;
        this.stun_chance = stun_chance;
        this.burn_damage = burn_damage;
        this.knockback_pixel = knockback_pixel;
    }
}
