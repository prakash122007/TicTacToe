import java.util.*;

public class TicTacToe {

    static char[] board = {'1','2','3','4','5','6','7','8','9'};
    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        while (!gameOver) {

            printBoard();

            int move;

            if (isHumanTurn) {
                System.out.print("Enter move (1-9): ");
                move = sc.nextInt();
            } else {
                do {
                    move = rand.nextInt(9) + 1;
                } while (!isValidMove(move));

                System.out.println("Computer chose: " + move);
            }

            if (isValidMove(move)) {
                placeMove(move);
            } else {
                System.out.println("Invalid move!");
                continue;
            }

            if (checkWin()) {
                printBoard();
                System.out.println(isHumanTurn ? "You win!" : "Computer wins!");
                gameOver = true;
                break;
            }

            if (checkDraw()) {
                printBoard();
                System.out.println("Draw!");
                gameOver = true;
                break;
            }

            isHumanTurn = !isHumanTurn;
        }

        sc.close();
    }

    public static void printBoard() {
        System.out.println();
        System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("--+---+--");
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("--+---+--");
        System.out.println(board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    public static boolean isValidMove(int move) {
        return board[move - 1] != 'X' && board[move - 1] != 'O';
    }

    public static void placeMove(int move) {
        board[move - 1] = isHumanTurn ? 'X' : 'O';
    }

    public static boolean checkWin() {
        int[][] win = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };

        for (int[] pos : win) {
            if (board[pos[0]] == board[pos[1]] &&
                board[pos[1]] == board[pos[2]]) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkDraw() {
        for (char c : board) {
            if (c != 'X' && c != 'O') {
                return false;
            }
        }
        return true;
    }
}