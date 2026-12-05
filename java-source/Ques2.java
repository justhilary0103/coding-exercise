import com.Utils.Calculator;
import java.util.Scanner; // Import package in main program

public class Ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create object of Calculator
        Calculator c = new Calculator();

        try {
            // Prompt the user to input TWO integers
            System.out.print("Enter first integer: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second integer: ");
            int num2 = sc.nextInt();

            // Use Calculator methods
            System.out.println("\nAddition: " + c.add(num1, num2));
            System.out.println("Subtraction: " + c.subtract(num1, num2));12

            // Perform  a division operation
            int result = num1 / num2;
            System.out.println("Division: " + result);

        } 
        // Exception Handling: Division by zero
        catch (ArithmeticException d) {
            System.out.println("Error: Cannot divide by zero.");
        } 
        // Exception Handling: Invalid input (non-integer)
        catch (NumberFormatException d) {
            System.out.println("Error: Invalid input. Please enter an integer.");
        } 
        // Finally block
        finally {
            System.out.println("\nProgram finished.");
        }
    }
}
