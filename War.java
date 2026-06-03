// Filename: War.java
// Description: HW03-Two Card Games -> War class: includes War game variables and methods.
// Author: Santi Macias
// Date Modified: 2/10/2026: Object instantiated in constructor (not in setupGame()).

public class War implements CardGame {

    // MEMBER VARIABLES:
    // Variable to store number of turns to play (updated the in setupGame()
    // method):
    private int plays; // (1)
    // Variables to truck count of rounds, and wins (and ties) for player 1 and 2:
    private int rounds; // (1)
    private int player1Wins;
    private int player2Wins;
    private int playerTies;
    // NOTE (1):
    // Using [plays] to set up the desired turns per simulation (fixed value).
    // Using [rounds] to track each turn (count).

    // Variables of class Card (not yet instantiated yet)
    private Card card1; // (2) Instantiated in constructor.
    private Card card2; // (2) Instantiated in constructor.

    // CONSTRUCTOR:
    public War() {
        this.plays = 0;
        this.rounds = 0;
        this.player1Wins = 0;
        this.player2Wins = 0;
        this.playerTies = 0;
        // UPDATE: instantiating Card objects for each player in constructor
        this.card1 = new Card(); // (2)
        this.card2 = new Card(); // (2)
    }

    // OTHER METHODS (implemented from CardGame interface):
    @Override
    public void setupGame() {
        // Printing the welcome message
        System.out.println("Shall we play a game? (" + this.getClass().getName() + ")");
        System.out.println();

        // Setting number of rounds (4 times for this assigment):
        this.plays = 4;
    }

    // PLAYS THE GAME (only 1 turn):
    @Override
    public void playTurn() {

        // Each player draws 1 card:
        card1.drawCard();
        card2.drawCard();

        // When the draw is completed, count a new round:
        this.rounds++;

        // Comparing card1 vs card2, and printing the turn results:
        // And storing the player's wins (or ties) counts:
        System.out.println("Draw #" + this.rounds + ": " + card1 + " versus " + card2);

        if (card1.getRank() > card2.getRank()) {
            System.out.println(" Player 1 wins");
            this.player1Wins++;
        } else if (card1.getRank() < card2.getRank()) {
            System.out.println(" Player 2 wins");
            this.player2Wins++;
        } else {
            System.out.println(" It's a draw");
            this.playerTies++;
        }
    }

    // PLAYS [rounds] TIMES the playTurn() method:
    @Override
    public void runSimulation() {
        for (int i = 1; i <= this.plays; i++) {
            this.playTurn();
        }
        System.out.println("");
    }

    // PRINTS the results (method to executre after running nunSimulation):
    @Override
    public void printResults() {
        System.out.println("The game ran for " + this.rounds + " turns.");
        System.out.println("Player 1 won " + this.player1Wins + " times.");
        System.out.println("Player 2 won " + this.player2Wins + " times.");
        System.out.println("Players tied " + this.playerTies + " times.");
        System.out.println();
    }
}