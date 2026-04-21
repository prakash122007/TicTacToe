import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Display board
        for (int i = 0; i < 5; i++) {
            if (i % 2 == 0) {
                System.out.println("   |   |   ");
            } else {
                System.out.println("---+---+---");
            }
        }

        // Take input
        System.out.print("Enter position (1-9): ");
        int position = sc.nextInt();

        // Display input
        System.out.println("You selected: " + position);

        sc.close();
    }
}