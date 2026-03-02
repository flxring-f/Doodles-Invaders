package com.MyGames.DoodleInvaders;



import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class entityAnimate {

    private Texture[] frames_walk;
    private Texture stop_walk = new Texture("player/OC_stop.png");
    private Texture stop_walk_atk = new Texture("player/OC_stop_atk.png");
    private int[] walkOrder; // ลำดับเฟรมทุกอันที่ มี index = 3
    private float stateTime = 0;
    private float frameDuration = 0.12f;
    private Vector2 position;
    private float speed = 500f;
    private final float SCALE = 0.15f;
    private boolean isMoving = false;
    private Hitbox box;

    /*status variable
    ===========================================================




    ===========================================================
     */
    public entityAnimate(String Monster) {
        switch (Monster) {
            case "Slime":
                walkOrder = new int[4];
                for (int i = 0;i<4;i++){
                    walkOrder[i] = i;
                }
                for (int i = 0; i < 4; i++) {
                    frames_walk[i] = new Texture("monster/Normal_Slime_walk" + (i + 1) + ".png");
            }
                break;
            case "Fly":
                walkOrder = new int[4];
                for (int i = 0;i<4;i++){
                    walkOrder[i] = i;
                }
                for (int i = 0; i < 4; i++) {
                    frames_walk[i] = new Texture("monster/Fly_walk" + (i + 1) + ".png");
            }
                break;
            case "Mosquito":
                walkOrder = new int[3];
                for (int i = 0;i<3;i++){
                    walkOrder[i] = i;
                }
                for (int i = 0; i < 3; i++) {
                    frames_walk[i] = new Texture("monster/Mosquitoe_walk" + (i + 1) + ".png");
            }
                break;
            case "Armadillo":
                walkOrder = new int[4];
                for (int i = 0;i<4;i++){
                    walkOrder[i] = i;
                }
                for (int i = 0; i < 4; i++) {
                    frames_walk[i] = new Texture("monster/Armadillo_walk" + (i + 1) + ".png");
            }
                break;
            case "Snail":
                walkOrder = new int[9];
                for (int i = 0;i<9;i++){
                    walkOrder[i] = i;
                }
                for (int i = 0; i < 9; i++) {
                    frames_walk[i] = new Texture("monster/Snail_walk" + (i + 1) + ".png");
            }
                break;
            default:
                walkOrder = new int[4];
                for (int i = 0;i<4;i++){
                    walkOrder[i] = i;
                }
                for (int i = 0; i < 4; i++) {
                    frames_walk[i] = new Texture("monster/Normal_Slime_walk" + (i + 1) + ".png");
            }
                break;
        }
        box = new Hitbox(position.x, position.y, frames_walk[0].getWidth(), frames_walk[0].getHeight()); //ไปแก้ให้ตรงเอาเองทุกเฟรมนะ
        position = new Vector2(1280+frames_walk[0].getWidth(), 50);
    }

    public void update(float delta) {
        
    }

    public void draw(SpriteBatch batch) {
        
    }

    public void dispose() {
    }
}
