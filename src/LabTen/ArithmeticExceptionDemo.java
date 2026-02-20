package LabTen;
import java.util.Scanner;

public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- ArithmeticException Demo ---");

        try {
            System.out.print("Enter numerator: ");
            int numerator = scanner.nextInt();

            System.out.print("Enter denominator: ");
            int denominator = scanner.nextInt();

            // This may throw ArithmeticException
            int result = numerator / denominator;

            System.out.println("Result: " + numerator + " / " + denominator + " = " + result);

        } catch (ArithmeticException e) {
            System.out.println("\nError: Cannot divide by zero!");
            System.out.println("Exception Message: " + e.getMessage());

        } finally {
            System.out.println("\n--- Finally Block ---");
            System.out.println("Exception handling completed.");
            scanner.close();
        }
    }
}