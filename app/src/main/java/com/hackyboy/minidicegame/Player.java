package com.hackyboy.minidicegame;

public class Player {
    private String name;
    private boolean[] dotsFilled;

    public Player(String name) {
        this.name = name;
        dotsFilled = new boolean[6];
    }

    public String getName() {
        return name;
    }

    public boolean[] getDotsFilled() {
        return dotsFilled;
    }

    public boolean fillDot(int index) {
        if (!dotsFilled[index]) {
            dotsFilled[index] = true;
            return true;
        }
        return false;
    }

    public boolean hasWon() {
        for (boolean b : dotsFilled) if (!b) return false;
        return true;
    }
}
