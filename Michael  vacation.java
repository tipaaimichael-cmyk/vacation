//Michael Tipai olomunyak
//S08-8430-2024
// Apublic classto calculate vacation costs
public class VacationCostCalculator {
    /*calculate the total cost of a vacation based on accommodation, meal, and activities costs
     * 
     * return The total cost of the vacation
     */
    public static double calculateTotalCost(double accommodationCost, double mealCost, double activityCost) {
        
        return accommodationCost + mealCost + activityCost;
    }

    // Main method to test the calculateTotalCost method
    public static void main(String[] args) {
        // Define sample costs
        double accommodationCost = 2070;
        double mealCost =3500;
        double activityCost = 5760;

        // Calculate the total cost
        double totalCost = calculateTotalCost(2070,3500,5760);

        // Print the total cost
        System.out.println("Total Vacation Cost: Ksh" + totalCost);
    }
}