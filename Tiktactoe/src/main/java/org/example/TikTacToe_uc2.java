package org.example;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TikTacToe_uc2 {
    public static void main(String[] args) {
        String player1 = "Player 1";
        String player2 = "Player 2";

        Random rand = new Random();
        boolean player1Starts = rand.nextBoolean();

        char player1Symbol;
        char player2Symbol;
        String currentPlayer;

        if (player1Starts) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = player1;
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = player2;
        }

        System.out.println(player1 + " Symbol: " + player1Symbol);
        System.out.println(player2 + " Symbol: " + player2Symbol);
        System.out.println("First Turn: " + currentPlayer);
    }

}
