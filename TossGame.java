import java.util.Random;
import java.util.Scanner;

public class TossGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Enter Player 1:");
        String p1 = sc.nextLine();

        System.out.println("Enter Player 2:");
        String p2 = sc.nextLine();

        int toss = rand.nextInt(2);
        String winner = (toss == 0) ? p1 : p2;

        System.out.println("Winner: " + winner);
    }
}