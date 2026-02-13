
import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int totalScore = 0;
        int roundsWon = 0;
        boolean playAgain = true;

        System.out.println("Welcome to the Guessing Game!");

        while (playAgain) {
            int numberToGuess = random.nextInt(100) + 1; // 1 to 100
            int attemptsLeft = 7;
            boolean wonRound = false;

            System.out.println("\n--- New Round ---");
            System.out.println("I've picked a number between 1 and 100. You have 7 tries!");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                
                // Validate that the user entered an integer
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    scanner.next(); // Clear the invalid input
                    continue;
                }

                int userGuess = scanner.nextInt();
                attemptsLeft--;

                if (userGuess == numberToGuess) {
                    int points = (attemptsLeft + 1) * 10;
                    totalScore += points;
                    roundsWon++;
                    System.out.println("🎉 Correct! You earned " + points + " points.");
                    wonRound = true;
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Attempts remaining: " + attemptsLeft);
                } else {
                    System.out.println("Too high! Attempts remaining: " + attemptsLeft);
                }
            }

            if (!wonRound) {
                System.out.println("Game Over! The number was: " + numberToGuess);
            }

            System.out.println("Current Score: " + totalScore + " | Rounds Won: " + roundsWon);
            System.out.print("Play another round? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.startsWith("y");
        }

        System.out.println("\nFinal Stats - Score: " + totalScore + " | Rounds: " + roundsWon);
        System.out.println("Thanks for playing!");
        scanner.close();
    }
}