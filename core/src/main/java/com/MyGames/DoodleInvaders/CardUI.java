package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class CardUI extends Table {
    private Image iconImage;
    public CardUI() {
        iconImage = new Image();
        this.add(iconImage).size(Gdx.graphics.getWidth()*0.29f).pad(-30).padBottom(75).row();
        
    }
    public void updateData(String nameSkill,Runnable onClick) {
        
        this.iconImage.setDrawable(new TextureRegionDrawable(new Texture("ui/"+nameSkill+".png")));

        this.clearListeners();
        
        this.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onClick.run();
            }
        });
    }
}
