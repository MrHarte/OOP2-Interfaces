package com.champlain.oop2assignment2;

public class Card implements Comparable<Card>{
    private Rank aRank= Rank.ACE;
    private Suit aSuit= Suit.HEARTS;

    /**
     *
     * @param pRank Rank of Card
     * @param pSuit Suit of Card
     * @throws IllegalArgumentException If Rank or Suit s null
     */
    public Card(Rank pRank, Suit pSuit) {
        if (pRank == null || pSuit == null){
            throw new IllegalArgumentException("Rank or Suit can't be null");
        }
        this.aRank = pRank;
        this.aSuit = pSuit;
    }

    public Rank getRank() {
        return this.aRank;
    }

    public Suit getSuit() {
        return this.aSuit;
    }

    @Override
    public String toString(){
        return this.aRank + " " + " OF " + " " + this.aSuit;
    }

    @Override
    public int compareTo(Card other) {
        int cardRank = this.aRank.ordinal() - other.getRank().ordinal();
        int cardSuit = this.aSuit.ordinal() - other.getSuit().ordinal();

        if (cardRank != 0) {
            return cardRank;
        }else {
            return cardSuit;
        }

    }
}
