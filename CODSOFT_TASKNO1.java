import java.util.Random;
import java.util.Scanner;

public class CODSOFT_TASKNO1{

    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int roundsPlayed = 0;
        int roundsWon = 0;
        boolean playAgain = true;

        System.out.println("=== WELCOME TO THE NUMBER GUESSING GAME ===");
        System.out.printf("Guess the number between %d and %d. You have %d attempts per round.%n",
                MIN_RANGE, MAX_RANGE, MAX_ATTEMPTS);

        while (playAgain) {
            roundsPlayed++;
            int targetNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
            int attemptsUsed = 0;
            boolean guessedCorrectly = false;

            System.out.printf("%n--- Round %d ---%n", roundsPlayed);

            while (attemptsUsed < MAX_ATTEMPTS) {
                int remaining = MAX_ATTEMPTS - attemptsUsed;
                int userGuess = getValidGuess(scanner, remaining);
                attemptsUsed++;

                if (userGuess == targetNumber) {
                    int roundScore = (MAX_ATTEMPTS - attemptsUsed + 1) * 10;
                    totalScore += roundScore;
                    roundsWon++;
                    guessedCorrectly = true;

                    System.out.printf("Correct! You guessed %d in %d attempt(s). +%d points!%n",
                            targetNumber, attemptsUsed, roundScore);
                    break;
                } else if (userGuess < targetNumber) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }
            }

            if (!guessedCorrectly) {
                System.out.printf("Out of attempts! The secret number was %d.%n", targetNumber);
            }

            System.out.printf("Current Stats -> Rounds Won: %d/%d | Total Score: %d%n",
                    roundsWon, roundsPlayed, totalScore);

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("\n=== FINAL SUMMARY ===");
        System.out.printf("Total Rounds Played: %d | Rounds Won: %d | Final Score: %d%n",
                roundsPlayed, roundsWon, totalScore);
        System.out.println("Thanks for playing!");

        scanner.close();
    }

    private static int getValidGuess(Scanner scanner, int remainingAttempts) {
        while (true) {
            System.out.printf("Attempts left: %d | Enter your guess (%d-%d): ",
                    remainingAttempts, MIN_RANGE, MAX_RANGE);

            if (scanner.hasNextInt()) {
                int guess = scanner.nextInt();
                if (guess >= MIN_RANGE && guess <= MAX_RANGE) {
                    return guess;
                }
                System.out.printf("Out of bounds! Please enter a number between %d and %d.%n",
                        MIN_RANGE, MAX_RANGE);
            } else {
                String invalidInput = scanner.next();
                System.out.printf("Invalid input '%s'. Please enter a valid integer.%n", invalidInput);
            }
        }
    }
}