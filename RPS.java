import java.util.Scanner;
import java.util.Random;

public class RPS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int u, c;
        String[] moves = {"Rock", "Paper", "Scissors"};
        while (true) {
            System.out.print("Enter 0(Rock), 1(Paper), 2(Scissors), 3(Quit): ");
            u = sc.nextInt();
            if (u == 3) break;
            if (u < 0 || u > 2) {
                System.out.println("Invalid input. Try again.");
                continue;
            }
            c = r.nextInt(3);
            System.out.println("You: " + moves[u]);
            System.out.println("Computer: " + moves[c]);
            if (u == c) {
                System.out.println("Draw!");
            } else if ((u == 0 && c == 2) || (u == 1 && c == 0) || (u == 2 && c == 1)) {
                System.out.println("You win!");
            } else {
                System.out.println("You lose!");
            }
            System.out.println();
        }
        sc.close();
    }
}