package Opg5;

public class Card {
    Suits suit;
    int value;

    public Card(Suits suit, int value) {
        if (value < 1 || value > 13) {
            throw new IllegalArgumentException("Ugyldigt valg af value: " + value);
        }
        this.value = value;
        this.suit = suit;
    }

    public boolean beats(Card c) {
        if (this.suit != c.suit) {
            return this.suit.ordinal() < c.suit.ordinal();
        }
        return this.value > c.value;
    }
}

/*
Tider:
07-01 : 13:20
12-01 : 06:10
 */