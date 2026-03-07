

package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class SelectSkill extends Table {
    private CardUI[] cards = new CardUI[3];
    private RNG random;
    private SkillSelectionListener listener;
    private String[] skill;
    private float scale = 3.0f;

    public SelectSkill(SkillSelectionListener listener) {
        // 1. ตั้งค่าพื้นหลัง
        Texture backgroundTexture = new Texture("ui/chooseskillbackground.png");
        this.setBackground(new TextureRegionDrawable(new TextureRegion(backgroundTexture)));
        
        this.listener = listener;
        this.setFillParent(true);
        this.setVisible(false);
        this.center(); // จัดทุกอย่างให้อยู่กลางหน้าจอ

        // 2. สร้างการ์ดและจัดวางให้ตรงกับตำแหน่งดอกไม้
        // ใช้ pad เพื่อเว้นระยะให้ตรงกับสัญลักษณ์ในภาพ (ปรับตัวเลข pad ได้ตามความเหมาะสมของขนาดจอ)
        for (int i = 0; i < 3; i++) {
            cards[i] = new CardUI();
            cards[i].setTransform(true); // สำคัญ: เพื่อให้หมุนหรือขยาย (Scale) ได้
            cards[i].setOrigin(cards[i].getWidth() / 2, cards[i].getHeight() / 2); // ให้เด้งออกจากจุดศูนย์กลางการ์ด
            
            this.add(cards[i]).size(200*scale,420*scale).pad(30).uniform(); 
        }

        random = new RNG();
        skill = new String[3];
    }

    public void open() {
        this.setVisible(true);
        this.getColor().a = 0;
        
        // Fade in พื้นหลัง
        this.addAction(Actions.fadeIn(0.2f));

        for (int i = 0; i < 3; i++) {
            skill[i] = random.CardRNG();
            final int index = i;

            // อัปเดตข้อมูลการ์ด
            cards[i].updateData(skill[i], () -> {
                this.close();
                listener.onSkillPicked(skill[index]);
            });

            // --- ส่วนของ Animation การ "เด้ง" ขึ้นมา ---
            cards[i].setScale(0); // เริ่มต้นจากขนาด 0 (มองไม่เห็น)
            cards[i].addAction(Actions.delay(0.1f * i, // ให้การ์ดเด้งขึ้นมาทีละใบ (เรียงกัน)
                Actions.scaleTo(1f, 1f, 0.5f, Interpolation.swingOut) // Effect เด้งแบบ Swing
            ));
        }
    }

    private void close() {
        // ก่อนปิด ให้ย่อตัวลงแล้วค่อยหายไป
        this.addAction(Actions.sequence(
            Actions.fadeOut(0.2f),
            Actions.run(() -> this.setVisible(false))
        ));
    }
}