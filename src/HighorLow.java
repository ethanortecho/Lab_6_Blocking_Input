import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(10) + 1; // 1–10 inclusive
        int guess = 0;
        boolean validGuess = false;

        do {
            System.out.print("Guess a number between 1 and 10: ");
            if (in.hasNextInt()) {
                guess = in.nextInt();
                if (guess >= 1 && guess <= 10) {
                    validGuess = true;
                } else {
                    System.out.println("Number must be between 1 and 10.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                in.next(); // clear invalid input
            }
        } while (!validGuess);

        System.out.println("The random number was: " + randomNumber);

        if (guess < randomNumber) {
            System.out.println("Your guess was too low!");
        } else if (guess > randomNumber) {
            System.out.println("Your guess was too high!");
        } else {
            System.out.println("On the money! You guessed it!");
        }
    }
}

