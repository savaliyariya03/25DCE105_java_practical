import java.util.InputMismatchException;
import java.util.Scanner;
public class Driver {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        boolean success = false;
        int attempt = 0;
        while (!success) 
        {
            attempt++;
            try 
            {
                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();
                System.out.print("Enter operator (+, -, *, /): ");
                char op = sc.next().charAt(0);
                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();
                if (op == '/' && num2 == 0) 
                {
                    throw new DivideByZeroException("Cannot divide by zero!");
                }
                double result = switch (op) 
                {
                    case '+' -> num1 + num2;
                    case '-' -> num1 - num2;
                    case '*' -> num1 * num2;
                    case '/' -> num1 / num2;
                    default -> throw new IllegalArgumentException("Unknown operator: " + op);
                };
                System.out.printf("Result: %.2f%n", result);
                success = true;
            } 
            catch (InputMismatchException e) 
            {
                System.out.println("Error: Invalid number format. Please enter numbers only.");
                sc.nextLine(); // Clear the invalid input from buffer
            } 
            catch (DivideByZeroException e) 
            {
                System.out.println("Math Error: " + e.getMessage());
            } 
            catch (IllegalArgumentException e) 
            {
                System.out.println("Operator Error: " + e.getMessage());
            } 
            finally 
            {
                System.out.println("[Log] Attempt " + attempt + " finished.\n");
            }
        }
        sc.close();
    }
}