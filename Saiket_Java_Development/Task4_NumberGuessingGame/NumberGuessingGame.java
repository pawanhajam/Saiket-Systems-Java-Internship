import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Generate a random number between 1 and 100
        int randomNumber = random.nextInt(100) + 1;

        int guess = 0;
        int attempts = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess it!");

        while (guess != randomNumber) {

            System.out.print("\nEnter your guess: ");

            // Check if the user entered a valid number
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
                continue;
            }

            guess = scanner.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("Too low! Try again.");

            } else if (guess > randomNumber) {
                System.out.println("Too high! Try again.");

            } else {
                System.out.println("\nCongratulations! You guessed the correct number.");
                System.out.println("The number was: " + randomNumber);
                System.out.println("You guessed it in " + attempts + " attempts.");
            }
        }

        scanner.close();
    }
}
