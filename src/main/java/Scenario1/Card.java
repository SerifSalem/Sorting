package Scenario1;

import java.util.Random;

// Card - Represents a single standard playing card
public class Card implements Comparable<Card> {

    private static final String[] RANKS = {
            "2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
    private static final String[] SUITS = {"Clubs","Diamonds","Hearts","Spades"};
    private static final Random RAND = new Random();
    private String rank;     private String suit;

    public Card() {
        this.rank = RANKS[RAND.nextInt(RANKS.length)];
        this.suit = SUITS[RAND.nextInt(SUITS.length)];
    }

    public Card(int rankIndex, int suitIndex) {
        this.rank = RANKS[rankIndex];
        this.suit = SUITS[suitIndex];
    }

    public String getRank() {return rank;}
    public String getSuit() {return suit;}
    public int getRankValue() {return rankValue(this.rank);}
    private int rankValue(String r) {
        for (int i = 0; i < RANKS.length; i++) {
            if (RANKS[i].equals(r)) {return i;}
        }
        return -1;
    }


    public boolean equals(Card other) {
        return this.rank.equals(other.rank) && this.suit.equals(other.suit);
    }

    public boolean isSameSuit(Card other) {return this.suit.equals(other.suit);}

    @Override
    public String toString() {return rank + " of " + suit;}

    // compareTo(Card other) - Returns: 1, -1, 0r 0
    @Override
    public int compareTo(Card other) {
        int thisValue = this.getRankValue();
        int otherValue = other.getRankValue();
        if (thisValue > otherValue) {return 1;}
        else if (thisValue < otherValue) {return -1;}
        else {return 0;}
    }
}

