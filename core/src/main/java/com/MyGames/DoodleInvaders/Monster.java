package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;

public class Monster {

    public int[] walkOrder;
    private Texture[] frames_walk;
    private Vector2 position;

    public void dispost() {
        for (int i = 0; i < (frames_walk.length); i++) {
            if (frames_walk[i] != null) {
                frames_walk[i].dispose();
            }
        }
    }
}
