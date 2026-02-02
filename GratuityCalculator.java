import java.util.Scanner;  // Import Scanner

public class GratuityCalculator {
    public static void main(String[] args) {
        
        // Create Scanner object
        Scanner input = new Scanner(System.in);  // TODO 2: Create Scanner
        
        // Get user input
        // Prompt for subtotal
        System.out.print("Enter the subtotal: ");
        // Read subtotal into a double variable
        double subtotal = input.nextDouble();
        
        // Prompt for gratuity rate
        System.out.print("Enter the gratuity rate (e.g., 15 for 15%): ");
        // Read gratuity rate into a double variable
        double gratuityRate = input.nextDouble();
        
        // Calculate gratuity
        double gratuity = subtotal * (gratuityRate / 100);
        
        // total
        double total = subtotal + gratuity;
        
        // Display gratuity using printf
        System.out.printf("Gratuity: $%.2f%n", gratuity);
        
        // Display total using printf
        System.out.printf("Total: $%.2f%n", total);
        
        input.close();
    }
}