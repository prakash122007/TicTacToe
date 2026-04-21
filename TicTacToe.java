import java.util.Random;

public class TicTacToe {

    // Board (3x3)
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    // Computer symbol
    static char computerSymbol = 'O';

    // Main method
    public static void main(String[] args) {
        System.out.println("Before Computer Move:");
        printBoard();

        computerMove();

        System.out.println("\nAfter Computer Move:");
        printBoard();
    }

    // UC7: Computer makes random valid move
    static void computerMove() {
        Random rand = new Random();
        int slot, row, col;

        while (true) {
            // Step 1: Random slot (1–9)
            slot = rand.nextInt(9) + 1;

            // Step 2: Convert to row & column
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            // Step 3: Check if empty
            if (board[row][col] == '-') {
                board[row][col] = computerSymbol;
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // Print Board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(
                board[i][0] + " | " +
                board[i][1] + " | " +
                board[i][2]
            );
        }
    }
}