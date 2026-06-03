// Filename: PlayGame.java
// Description: PlayGame class: STARTUP CLASS
// Author: Santi Macias
// Date Modified: 2/5/2026

public class PlayGame {

    // MAIN FUNCTION
    public static void main(String[] args) {

        // Declaring variables of type CardGame (interface):
        CardGame gameWar = new War();               // Assigning War class object.
        CardGame gameBlackJack = new BlackJack();   // Assigning BlackJack class object.

        // PLAYING to WAR game:
        gameWar.setupGame();
        gameWar.runSimulation();
        gameWar.printResults();

        // PLAYING to BLACK JACK game:
        gameBlackJack.setupGame();
        gameBlackJack.runSimulation();
        gameBlackJack.printResults();
    }
}