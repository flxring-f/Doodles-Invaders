package com.MyGames.DoodleInvaders;

import java.util.Random;

import com.MyGames.DoodleInvaders.entity.SkillCard;

public class RNG {

    Random rand = new Random();

    public String CardRNG() {
        float rarity = rand.nextFloat(100);
        String[] Card;
        SkillCard skc = new SkillCard();
        if (rarity < 60.0) {
            float type_rarity = rand.nextFloat(100);
            if (type_rarity < 70) {
                Card = skc.getCommonSkill();
            } else {
                Card = skc.getCommonGate();
            }
        } else if (rarity < 85.0) {
            float type_rarity = rand.nextFloat(100);
            if (type_rarity < 70) {
                Card = skc.getRareSkill();
            } else {
                Card = skc.getRareGate();
            }
        } else if (rarity < 97.0) {
            float type_rarity = rand.nextFloat(100);
            if (type_rarity < 70) {
                Card = skc.getEpicSkill();
            } else {
                Card = skc.getEpicGate();
            }
        } else {
            float type_rarity = rand.nextFloat(100);
            if (type_rarity < 70) {
                Card = skc.getLegendarySkill();
            } else {
                Card = skc.getLegendaryGate();
            }
        }

        int list_size = Card.length;
        int card_idx = rand.nextInt(list_size);
        return Card[card_idx];
    }

    public String[] MonsterRNG(int Slime_n, int Fly_n, int Snail_n, int Mosq_n, int Big_Slime_n, int Arma_n) {
        int N = Slime_n + Fly_n + Mosq_n + Snail_n + Arma_n + Big_Slime_n;
        String[] MonsterNumList = new String[N];
        int i = 0;
        while (i < N) {
            int monum = rand.nextInt(6);
            switch (monum) {
                case 0:
                    if (Slime_n != 0) {
                        Slime_n--;
                        MonsterNumList[i] = "Slime";
                        i++;
                    }
                    break;
                case 1:
                    if (Fly_n != 0) {
                        Fly_n--;
                        MonsterNumList[i] = "Fly";
                        i++;
                    }
                    break;
                case 2:
                    if (Snail_n != 0) {
                        Snail_n--;
                        MonsterNumList[i] = "Snail";
                        i++;
                    }
                    break;
                case 3:
                    if (Mosq_n != 0) {
                        Mosq_n--;
                        MonsterNumList[i] = "Mosquito";
                        i++;
                    }
                    break;
                case 4:
                    if (Big_Slime_n != 0) {
                        Big_Slime_n--;
                        MonsterNumList[i] = "BigSlime";
                        i++;
                    }
                    break;
                default:
                    if (Arma_n != 0) {
                        Arma_n--;
                        MonsterNumList[i] = "Armadillo";
                        i++;
                    }
                    break;
            }
        }
        return MonsterNumList;
    }

    public float LaneRNG() {
        int lane = rand.nextInt(3) * 2 + 1;
        return 60f * (float) lane;
    }

    public float numRNG(){
        return rand.nextFloat(450);
    }

    public String monRNG(){
        int num = rand.nextInt(6);
        if(num == 0){
            return "Slime";
        }
        else if(num == 1){
            return "Fly";
        }
        else if(num == 2){
            return "Snail";
        }
        else if(num == 3){
            return "Mosquito";
        }
        else if(num == 4){
            return "Armadillo";
        }
        else{
            return "BigSlime";
        }
    }
}
