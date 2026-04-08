package fun.poker.test;

import fun.poker.*;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    Game game;
    Hand hand;


    @org.junit.jupiter.api.BeforeEach
    void setUp(){
        game = new Game();
    }


    @org.junit.jupiter.api.Test
    void isFourOfAKind() {
        hand = new Hand(new Card(Face.NINE, Suit.CLUBS),new Card(Face.NINE, Suit.HEARTS),new Card(Face.NINE, Suit.SPADES),new Card(Face.NINE, Suit.DIAMONDS),new Card(Face.TEN, Suit.CLUBS));
        assertEquals(game.isFourOfAKind(hand),true);
    }

    @org.junit.jupiter.api.Test
    void isThreeOfAKind() {
        hand = new Hand(new Card(Face.NINE, Suit.CLUBS),new Card(Face.NINE, Suit.HEARTS),new Card(Face.NINE, Suit.SPADES),new Card(Face.NINE, Suit.DIAMONDS),new Card(Face.TEN, Suit.CLUBS));
        assertEquals(game.isThreeOfAKind(hand),true);
    }

    @org.junit.jupiter.api.Test
    void isFullHouse() {
        hand = new Hand(new Card(Face.NINE, Suit.CLUBS),new Card(Face.NINE, Suit.HEARTS),new Card(Face.NINE, Suit.SPADES),new Card(Face.EIGHT, Suit.DIAMONDS),new Card(Face.EIGHT  , Suit.CLUBS));
        assertEquals(game.isFullHouse(hand),true);
    }

    @org.junit.jupiter.api.Test
    void isTwoPair() {
        hand = new Hand(new Card(Face.NINE, Suit.CLUBS),new Card(Face.NINE, Suit.HEARTS),new Card(Face.NINE, Suit.SPADES),new Card(Face.EIGHT, Suit.DIAMONDS),new Card(Face.EIGHT  , Suit.CLUBS));
        assertEquals(game.isTwoPair(hand),true);
    }
}