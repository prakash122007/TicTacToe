public class TicTacToe {

    // 3x3 board initialized with empty cells
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {

        // Test cases
        System.out.println(isValidMove(1, 1)); // true
        System.out.println(isValidMove(3, 1)); // false (out of bounds)

        board[1][1] = 'X'; // occupy cell
        System.out.println(isValidMove(1, 1)); // false (already filled)
    }

    // UC5: Validate move
    static boolean isValidMove(int row, int col) {

        // 1. Check boundaries (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // 2. Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        // 3. Valid move
        return true;
    }
}