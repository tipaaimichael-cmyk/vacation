//Michael Tipai Olomunyak
//S08-8430-2024
import java.util.Scanner;

// Define a public class to check fitness level
public class FitnessLevelChecker {

    /**
     * check the fitness level based on the number of steps taken.
     * return The fitness level (Excellent, Good, Average, or Poor)
     */
    public static String getFitnessLevel(int steps) {
        // Check the fitness level based on the number of steps
        if (steps >= 10000) {
            
            return "Excellent";
        } else if (steps >= 7000 && steps < 10000) {
            // Good fitness level for 7,000<10000 steps
            return "Good";
        } else if (steps >= 4000 && steps < 7000) {
            // Average fitness level for 4,000<7000 steps
            return "Average";
        } else {
            // Poor fitness level for less than 4,000 steps
            return "Poor";
        }
    }

    // Main method to test the getFitnessLevel method
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner Scanner= new Scanner(System.in);
        
        System.out.print("Enter your steps for today: ");
        int steps = Scanner.nextInt(); 

        // Determine the fitness level
        String fitnessLevel = getFitnessLevel(steps);
        System.out.println("Your fitness level: " + fitnessLevel);
    }
}