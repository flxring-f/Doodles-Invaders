package com.MyGames.DoodleInvaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;

public class SelectSkill extends Table {

    private CardUI[] cards = new CardUI[3];
    private RNG random;
    private SkillSelectionListener listener;
    private String[] skill;

    public SelectSkill(SkillSelectionListener listener) {

        Texture backgroundTexture = new Texture("ui/chooseskillbackground.png");
        this.setBackground(new TextureRegionDrawable(new TextureRegion(backgroundTexture)));

        this.listener = listener;
        this.setFillParent(true);
        this.setVisible(false);
        this.center();

        for (int i = 0; i < 3; i++) {

            cards[i] = new CardUI();

            cards[i].setTransform(true);
            cards[i].setOrigin(Align.center); // สำคัญ

            addButtonEffect(cards[i]);

            // ต้องกำหนดขนาด ไม่งั้น scale ไม่ทำงาน
            this.add(cards[i]).size(220, 320).pad(20);
        }

        random = new RNG();
        skill = new String[3];
    }

    public void open() {

        this.setVisible(true);
        this.getColor().a = 0;

        this.addAction(Actions.fadeIn(0.2f));

        for (int i = 0; i < 3; i++) {

            skill[i] = random.CardRNG();
            final int index = i;

            cards[i].updateData(skill[i], () -> {

                GamePlay.isGamePaused = false;
                close();

                listener.onSkillPicked(skill[index]);

            });

            cards[i].setScale(0);

            cards[i].addAction(
                    Actions.delay(
                            0.1f * i,
                            Actions.scaleTo(1f, 1f, 0.5f, Interpolation.swingOut)
                    )
            );
        }
    }

    private void close() {

        this.addAction(Actions.sequence(
                Actions.fadeOut(0.2f),
                Actions.run(() -> this.setVisible(false))
        ));
    }

    private void addButtonEffect(final Actor actor) {

        final Music hoverSound = Gdx.audio.newMusic(Gdx.files.internal("sound/bottom_pass.mp3"));
        hoverSound.setVolume(0.4f);

        actor.addListener(new InputListener() {

            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {

                if (pointer == -1) {

                    if (hoverSound.isPlaying()) {
                        hoverSound.stop();
                    }

                    hoverSound.play();

                    actor.clearActions(); // ป้องกัน animation ซ้อน

                    actor.addAction(
                            Actions.scaleTo(0.9f, 0.9f, 0.1f)
                    );
                }
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {

                if (pointer == -1) {

                    actor.clearActions();

                    actor.addAction(
                            Actions.scaleTo(1f, 1f, 0.1f)
                    );
                }
            }
        });
    }
}
