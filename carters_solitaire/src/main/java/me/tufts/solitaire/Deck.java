package me.tufts.solitaire;

import java.util.ArrayList;

public class Deck 
{
    public ArrayList<Card> cards;
    Deck()
    {
        this.cards = new ArrayList<>();
        
        for (Suite suite : Suite.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suite, rank));
            }
        }
    }
}
