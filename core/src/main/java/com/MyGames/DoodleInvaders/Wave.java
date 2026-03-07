package com.MyGames.DoodleInvaders;

import static com.MyGames.DoodleInvaders.Main.atlas;
import com.MyGames.DoodleInvaders.entityAnimate;
import com.badlogic.gdx.Game;

public class Wave {
    public boolean WaveRun = false;
    private RNG rng = new RNG();
    private Cooldown cd = new Cooldown();
    private String[] MonsterList;
    private int Slime_n, Fly_n, Snail_n, Mosq_n, Big_Slime_n, Arma_n;
    private int mon_n;
    private int mon_left = 0;
    private int current;
    public boolean WaveBoss = false;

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
        current = -1;
    }

    public void mon_died() {
        mon_left -= 1;
        if (mon_left == 0) {
            endWave();
        }
    }

    public String summon(){
        if(current == mon_n-1){
            return "STOP";
        }
        current++;
        return MonsterList[current];
    }

    public void endWave() {
        WaveRun = false;
    }

    public void startBossWave() {
        mon_left += 1;
        WaveBoss = true;
    }

    public boolean CheckBoss(){
        return WaveBoss;
    }

    public boolean CheckRun(){
        return WaveRun;
    }
}
