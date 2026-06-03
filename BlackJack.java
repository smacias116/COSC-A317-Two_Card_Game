// Filename: BlackJack.java
// Description: HW03-Two Card Games -> BlackJack class: includes BlackJack game variables and methods.
// Author: Santi Macias
// Date Modified: 2/10/2026: Object instantiated in constructor (not in setupGame()).

public class BlackJack implements CardGame {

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

    // Creating 4 instances of Card class (2 Cards per player):
    private Card player1Card1; // (2) Instantiated in constructor.
    private Card player1Card2; // (2) Instantiated in constructor.
    private Card player2Card1; // (2) Instantiated in constructor.
    private Card player2Card2; // (2) Instantiated in constructor..

    // CONSTRUCTOR:
    public BlackJack() {
        this.plays = 0;
        this.rounds = 0;
        this.player1Wins = 0;
        this.player2Wins = 0;
        this.playerTies = 0;
        // UPDATE: instantiating Card objects for each player in constructor
        this.player1Card1 = new Card(); // (2)
        this.player1Card2 = new Card(); // (2)
        this.player2Card1 = new Card(); // (2)
        this.player2Card2 = new Card(); // (2)
    }

    // OTHER METHODS (implemented from CardGame interface):
    @Override
    public void setupGame() {
        // Printing the welcome message
        System.out.println("Shall we play a game? (" + this.getClass().getName() + ")");
        System.out.println();

        // Initializing variables:
        // - Setting number of rounds (4 times for this assigment):
        this.plays = 4;
        // - instantiating Card objects for each player:

    }

    // PLAYS THE GAME (only 1 turn):
    @Override
    public void playTurn() {

        // Each player draw 2 cards:
        // (While loop to ensure that card 1 and card 2 are different)
        player1Card1.drawCard();
        player1Card2.drawCard();
        while (player1Card1.getRank() == player1Card2.getRank()) {
            player1Card2.drawCard();
        }
        player2Card1.drawCard();
        player2Card2.drawCard();
        while (player2Card1.getRank() == player2Card2.getRank()) {
            player2Card2.drawCard();
        }

        // When the draw is completed, count a new round:
        this.rounds++;

        // Comparing cards from player 1 vs player 2, and printing the turn results:
        // And storing the player's wins (or ties) counts:
        System.out.println("Draw #" + this.rounds + ": " + player1Card1 + " and " + player1Card2
                + " versus " + player2Card1 + " and " + player2Card2);

        if (player1Card1.getRank() + player1Card2.getRank() > player2Card1.getRank() + player2Card2.getRank()) {
            System.out.println(" Player 1 wins");
            this.player1Wins++;
        } else if (player1Card1.getRank() + player1Card2.getRank() < player2Card1.getRank() + player2Card2.getRank()) {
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