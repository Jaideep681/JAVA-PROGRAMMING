
import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ram = new Random();
        System.out.println("Welcome to the Guessing Game");
        System.out.println("I choosing any number between 1 to 100, you try to guess it...");
        System.out.println("Let's start a game...");

        int value = ram.nextInt(100) + 1;
        int userGuess = 0;
        
        while (userGuess != value) {
            System.out.print("Enter your guess: ");
            userGuess=sc.nextInt();
            if (userGuess < value) {
                System.out.println("Too low, try again...");
            } else if (userGuess > value) {
                System.out.println("Too high, try again...");
            } else {
                System.out.println("Congratulations! You got it, yahhhh!!");
            }
        }
        sc.close();
    }
}
