package fun.poker;

import java.util.ArrayList;
/**
 * Represents a poker hand consisting of five cards.
 */
public class Hand {
    private ArrayList<Card> cards;


    public Hand(Card c1, Card c2, Card c3, Card c4, Card c5) {
        cards = new ArrayList<>();
        cards.add(c1);
        cards.add(c2);
        cards.add(c3);
        cards.add(c4);
        cards.add(c5);
    }
    /**
     * Here are the cards in your hand
        * @return the cards in your hand
     */
    public ArrayList<Card> getCards() {
        return cards;
    }
}
