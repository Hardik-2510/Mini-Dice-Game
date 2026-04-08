package com.hackyboy.minidicegame;

import java.util.Random;

public class DiceRoller {
    private Random random = new Random();

    public int roll() {
        return random.nextInt(6) + 1;
    }
}
