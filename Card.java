// Filename: Card.java
// Description: Card class: includes card properties and methods.
// Author: Santi Macias
// Date Modified: 2/5/2026

public class Card {

    // Member variables
    private int rank;
    private int suit;

    // The ranks and suits names (for French playing cards)
    private static final String[] rankNames = {
        "Ace", "Two", "Three", "Four", "Five", "Six", "Seven",
        "Eight", "Nine", "Ten", "Jack", "Queen", "King"
    };

    private static final String[] suitNames = {
        "Clubs", "Diamonds", "Hearts", "Spades"
    };

    // Constructor
    public Card() {
        this.rank = 0;
        this.suit = 0;
    }

    // Accessor functions
    public int getRank() {
        return rank;
    }

    public int getSuit() {
        return suit;
    }

    // Setter functions
    public void setRank(int num) {
        this.rank = num;
    }

    public void setSuit(int num) {
        this.suit = num;
    }

    // Function to draw a random card:
    // Set the rank/suit values (numbers) of the card.
    // According to French cards: ranks from 1-13, and suits from 0-3.
    public void drawCard() {
        // For random selection -> [min + (int) (Math.random() * ((max - min) + 1))]
        int index;

        // Set a random rank (1 through 13)
        // Max equal to rankNames length (rank is 1-based).
        index = 1 + (int) (Math.random() * ((rankNames.length - 1) + 1));
        setRank(index);

        // Set a random suit (0 through 3)
        // Max equal to suitNames length - 1 (suit is 0-based).
        index = 0 + (int) (Math.random() * (((suitNames.length - 1) - 0) + 1));
        setSuit(index);
    }

    // Overriding toString() method used when printing the object.
    // Now prints the card's rank/suit names (not numbers)
    @Override
    public String toString() {
        // As rank is 1-based, using -1 to access to its name array.
        return rankNames[getRank() - 1] + " of " + suitNames[getSuit()];
    }
}