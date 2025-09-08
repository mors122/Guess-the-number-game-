import java.util.Scanner;
import java.util.Random;
public class GuessTheNumber {
	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		int numberToGuess = rand.nextInt(100) + 1;
		int guess;
		int attempts = 0;
		System.out.println("I have chose number between 1 and 100. Try to guess it!");
		do {
			System.out.print("Enter your guess: ");
			guess = sc.nextInt();
			attempts++;
			if (guess > numberToGuess) {
				System.out.println("Too high!");
			} else if  (guess < numberToGuess) {
				System.out.println("Too low!");
			} else  {
				System.out.println("Congratulations! you guess the number in " + attempts + "tries.");
			}
			} while (guess != numberToGuess);
			}
    
    
}