/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gussethenumber;
import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        int numberToGuess = 7;  // Step 1: fixed number
        int guess = 0;
        
        Scanner scanner = new Scanner(System.in);
        
        // Step 4: loop until the guess is correct
        while (guess != numberToGuess) {
            System.out.print("Guess a number between 1 and 10: ");
            guess = scanner.nextInt();  // Step 2: read user input
            
            // Step 3: check if wrong
            if (guess != numberToGuess) {
                System.out.println("Try again!");
            }
        }
        
        // Step 5: correct guess
        System.out.println("Congratulations! You guessed it!");
        
        scanner.close();
    }
}

