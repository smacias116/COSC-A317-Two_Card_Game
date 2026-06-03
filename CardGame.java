// Filename: CardGame.java
// Description: HW03-Two Card Games -> CardGame interface: for War & Blackjack classes.
// Author: Santi Macias
// Date Modified: 2/5/2026

public interface CardGame {

    // Setup the game (print the welcome message, initialize variables, etc.):
    public void setupGame();

    // Plays 1 turn of the game, print the turn results, and notes the win (or tie):
    public void playTurn();

    // Plays multiple turns (number of turns is fixed in setupGame() method):
    public void runSimulation();

    // Prints the results (to be executed after running runSimulation()):
    public void printResults();
}