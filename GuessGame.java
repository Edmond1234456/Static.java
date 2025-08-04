import java.util.Scanner;
import java.util.Random;

public class GuessGame {
    private static int secret = new Random().nextInt(100) + 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int guess;

        do {
            System.out.print("Guess a number between 1 and 100: ");
            guess = scanner.nextInt();
            if (guess < secret) {
                System.out.println("Too low!");
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct!");
            }
        } while (guess != secret);
    }
}