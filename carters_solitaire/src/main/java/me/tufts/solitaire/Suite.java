package me.tufts.solitaire;

import java.awt.Color;

public enum Suite {
    HEARTS(Color.RED), 
    DIAMONDS(Color.RED),
    CLUBS(Color.BLACK),
    SPADES(Color.BLACK);

    private final Color color;

    Suite(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
