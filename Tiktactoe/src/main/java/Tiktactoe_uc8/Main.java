public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's turn");
                // You can add human move logic here
                isHumanTurn = false;
            } else {
                System.out.println("Computer's turn");
                // You can add computer move logic here
                isHumanTurn = true;
            }

            // Temporary condition to stop loop (remove later when full game is added)
            gameOver = true;
        }
    }
}