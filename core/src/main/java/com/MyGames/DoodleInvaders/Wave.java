package com.MyGames.DoodleInvaders;

import static com.MyGames.DoodleInvaders.Main.atlas;
import com.MyGames.DoodleInvaders.entityAnimate;
import com.badlogic.gdx.Game;

public class Wave {

    private RNG rng = new RNG();
    private Cooldown cd = new Cooldown();
    private String[] MonsterList;
    private int Slime_n, Fly_n, Snail_n, Mosq_n, Big_Slime_n, Arma_n;
    private int mon_n;
    private int mon_left;

    public void startWave(int sl, int fl, int sn, int mq, int bsl, int ar) {
        Slime_n = sl;
        Fly_n = fl;
        Snail_n = sn;
        Mosq_n = mq;
        Big_Slime_n = bsl;
        Arma_n = ar;
        mon_n = sl + fl + sn + mq + bsl + ar;
        mon_left = mon_n;
        MonsterList = rng.MonsterRNG(sl, fl, sn, mq, bsl, ar);
        for (int i = 0; i < mon_n; i++) {
            int k = i;
            Runnable spawn = new Runnable() {
                public void run() {
                    float position_y = rng.LaneRNG();
                    entityAnimate summon = new entityAnimate(atlas, MonsterList[k], position_y);
                }
            };
            cd.startTimer(2, spawn);
        }

    }

    public void mon_died() {
        mon_left -= 1;
        if (mon_left == 0) {
            endWave();
        }
    }

    public void endWave() {
        //หยุดยิง
        //รอเรียก wave ใหม่
    }

    public void startBossWave() {

    }
}
