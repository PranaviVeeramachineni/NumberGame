import java.util.*;

public class NumberGame {

    public static boolean playRound(int roundNumber, Scanner input, Random random) {
        int min = 1, max = 100;
        int target = random.nextInt(max - min + 1) + min; 
        int attemptsAllowed = 7;
        boolean isGuessed = false;

        System.out.println("\n--- Round " + roundNumber + " ---");
        System.out.println("I have chosen a number between " + min + " and " + max + ".");
        System.out.println("You have " + attemptsAllowed + " attempts to guess it.");

        // Loop for attempts
        for (int attempt = 1; attempt <= attemptsAllowed; attempt++) {
            System.out.print("Attempt " + attempt + ": Enter your guess: ");
            int guess = input.nextInt();

            if (guess == target) {
                System.out.println("Correct! You guessed the number in " + attempt + " attempts.");
                isGuessed = true;
                break;
            } else if (guess < target) {
                System.out.println("Too low, try again!");
            } else {
                System.out.println("Too high, try again!");
            }
        }

        if (!isGuessed) {
            System.out.println("Out of attempts! The correct number was: " + target);
        }

        return isGuessed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int score = 0;     
        int round = 0;     
        boolean continueGame = true;

        System.out.println("Welcome to Number Guessing Game!");

        while (continueGame) {
            round++;
            boolean won = playRound(round, scanner, random);

            if (won) {
                score++;
            }

            System.out.println("Your current score: " + score);
            System.out.print("Do you want to play another round? (yes/no): ");
            String choice = scanner.next().trim().toLowerCase();

            if (!choice.equals("yes")) {
                continueGame = false;
            }
        }

        System.out.println("\nGame Over! Final Score: " + score + " rounds won.");
        System.out.println("Thanks for playing!");

        scanner.close();
    }
}

