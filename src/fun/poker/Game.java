package fun.poker;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * Evaluates poker hands to determine specific rankings.
 */

public class Game {

    /**
     * Determines four of a kind.
     *
     * @param hand the poker hand to evaluate
     * @return true if four cards share the same face, otherwise false
     */
    public boolean isFourOfAKind(Hand hand) {
        ArrayList<Card> cards = hand.getCards();
        Map<Face, Integer> countMap = new HashMap<>();
        for (Card card : cards) {
            Face face = card.getFace();
            countMap.put(face, countMap.getOrDefault(face,0)+1);
            if (countMap.get(face) == 4) {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines tree of a kind.
     *
     * @param hand the poker hand to evaluate
     * @return true if four cards share the same face else false
     */
    public boolean isThreeOfAKind(Hand hand) {
        ArrayList<Card> cards = hand.getCards();
        Map<Face, Integer> countMap = new HashMap<>();
        for (Card card : cards) {
            Face face = card.getFace();
            countMap.put(face, countMap.getOrDefault(face,0)+1);
            if (countMap.get(face) == 3) {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines full house 2 of a kind and 3 of a kind
     *
     * @param hand the poker hand to evaluate
     * @return true if 3 of a kind and a pair.. and false if not
     */
    public boolean isFullHouse(Hand hand) {
        ArrayList<Card> cards = hand.getCards();
        Map<Face, Integer> countMap = new HashMap<>();
        for (Card card : cards) {
            Face face = card.getFace();
            countMap.put(face, countMap.getOrDefault(face,0)+1);
            boolean hasThree = false;
            boolean hasTwo = false;
            for (int count : countMap.values()) {
                if (count == 3) {
                    hasThree = true;
                } else if (count == 2) {
                    hasTwo = true;
                }
            }
            if (hasThree && hasTwo) {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines 2X pair of a kind.
     *
     * @param hand the poker hand to evaluate
     * @return true if there are 2 pairs of face cards else false
     */
    public boolean isTwoPair(Hand hand) {
        ArrayList<Card> cards = hand.getCards();
        Map<Face, Integer> countMap = new HashMap<>();
        for (Card card : cards) {
            Face face = card.getFace();
            countMap.put(face, countMap.getOrDefault(face,0)+1);
            boolean hasTwoFirst = false;
            boolean hasTwoSecond = false;
            for (int count : countMap.values()) {
                if (count == 3) {
                    hasTwoFirst = true;
                } else if (count == 2) {
                    hasTwoSecond = true;
                }
            }
            if (hasTwoFirst && hasTwoSecond) {
                return true;
            }
        }
        return false;
    }
}
