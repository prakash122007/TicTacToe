
public class TicTacToe {

    public static void main(String[] args) {
        int slot = 7; // Example input (you can change 1–9)

        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + row);
        System.out.println("Column: " + col);
    }

    // Method to get row index (0–2)
    static int getRowFromSlot(int slot) {
        if (slot < 1 || slot > 9) {
            System.out.println("Invalid slot! Enter value between 1 and 9.");
            return -1;
        }
        return (slot - 1) / 3;
    }

    // Method to get column index (0–2)
    static int getColFromSlot(int slot) {
        if (slot < 1 || slot > 9) {
            System.out.println("Invalid slot! Enter value between 1 and 9.");
            return -1;
        }
        return (slot - 1) % 3;
    }
}