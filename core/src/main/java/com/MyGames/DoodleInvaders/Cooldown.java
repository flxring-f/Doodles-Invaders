package com.MyGames.DoodleInvaders;
import java.util.Timer;
import java.util.TimerTask;

public class Cooldown {
    public void startTimer(int s,Runnable onEnd){
        Timer timer = new Timer();
        TimerTask cooldown = new TimerTask(){
            int count = s;
            public void run(){
                count--;
                if(count < 0){
                    timer.cancel();
                    onEnd.run();
                }
            }
        };
        timer.scheduleAtFixedRate(cooldown, 0, 1000);
    }
}
