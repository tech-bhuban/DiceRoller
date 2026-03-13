


import java.util.Random;
import java.util.Scanner;

public class DiceRoller {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);
        
        System.out.println("DICE ROLLER GAME");
        
        while(true) {
            System.out.println("\n1. Roll Dice");
            System.out.println("2. Exit");
            System.out.print("Choose: ");
            
            int choice = input.nextInt();
            
            if(choice == 1) {
                int dice1 = random.nextInt(6) + 1;
                int dice2 = random.nextInt(6) + 1;
                int total = dice1 + dice2;
                
                System.out.println("Dice 1: " + dice1);
                System.out.println("Dice 2: " + dice2);
                System.out.println("Total: " + total);
                
                if(total == 7 || total == 11) {
                    System.out.println("You win! 🎉");
                } else if(total == 2 || total == 3 || total == 12) {
                    System.out.println("Craps! You lose! 💔");
                } else {
                    System.out.println("Try again!");
                }
            }
            else if(choice == 2) {
                System.out.println("Thanks for playing!");
                break;
            }
        }
        
        input.close();
    }
}

// # Dice Roller Game

// ## What it does
// Rolls two dice and tells you if you win or lose.

// ## How it works
// 1. Click Roll Dice
// 2. Program rolls two random dice (1-6)
// 3. Shows each dice and total
// 4. Tells if you win or lose

// ## Rules
// - **Win**: Total is 7 or 11
// - **Lose**: Total is 2, 3, or 12
// - **Try Again**: Any other number

// ## Example