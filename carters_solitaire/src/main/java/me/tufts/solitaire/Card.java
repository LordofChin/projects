package me.tufts.solitaire;

import java.awt.Rectangle;

public class Card 
{
    private static Rectangle bounds = new Rectangle(0, 0, 100, 140);
    private final Suite suite;
    private final Rank rank;

    public Card(Suite suite, Rank rank) 
    {
        this.suite = suite;
        this.rank = rank;
    }

    public Rectangle getBounds() 
    {
        return bounds;
    }
    public Suite getSuite() 
    {
        return suite;
    }
    public Rank getRank() 
    {
        return rank;
    }

    public boolean isSuccessor(Card other) 
    {
        return this.rank.getValue() == other.rank.getValue() + 1;
    }
    public boolean isSameSuite(Card other)
    {
        return this.suite == other.suite;
    }
}
