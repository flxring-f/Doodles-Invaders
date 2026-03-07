package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Screen; 
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx; 
import com.badlogic.gdx.graphics.GL20; 
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch; 
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class SelectSkill extends Table{ //เรียกใช้objตัวนี้เมื่อxpเต็ม
    //classนี้จะเป็นหน้าจอที่ให้เราเลือกสกิลที่จะใช้ในเกมเราจะสร้างobjectนี้ขึ้นมาเพื่อแสดงผลว่าเราเลือกสกิลอะไรและเมื่อเลือกแล้วจะกลับไปที่GamePlayเพื่อใช้สกิลที่เราเลือก
    private CardUI[] cards = new CardUI[3];
    private RNG random;
    private SkillSelectionListener listener;
    private String skill[];

    public SelectSkill(SkillSelectionListener listener){
        Texture backgroundTexture = new Texture("ui/chooseskillbackground.png");
        this.setBackground(new TextureRegionDrawable(new TextureRegion(backgroundTexture)));
        this.listener = listener;
        this.setFillParent(true); // ให้เต็มหน้าจอ
        this.setVisible(false);

        for (int i = 0; i < 3; i++) {
            cards[i] = new CardUI();
            this.add(cards[i]).pad(20); // ใส่ระยะห่างระหว่างการ์ด
        }
        random = new RNG();
        skill = new String[3];
    }
    public void open() {
        for (int i = 0;i<3;i++){
            skill[i] = random.CardRNG();
        }
        for(int j = 0;j<3;j++){
            int k = j;
        cards[0].updateData(skill[k], () -> {
                this.close(); // ปิดหน้าต่างตัวเองเมื่อเลือกเสร็จ
                listener.onSkillPicked(skill[k]); // ส่งข้อมูลกลับไปหาเกมหลัก
            });
        }
        this.setVisible(true);
        this.addAction(Actions.fadeIn(0.3f));
    }
    private void close() {
        this.setVisible(false);
    }
}

