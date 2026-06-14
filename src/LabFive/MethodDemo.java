package LabFive;
import java.util.Scanner;

public class MethodDemo {
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        double squareRoot = Math.sqrt(number);
        long factorialResult = factorial(number);
//HEHEHAJA
        System.out.println("\n--- Results ---");
        System.out.println("Number: " + number);
        System.out.println("Square Root (using Math.sqrt()): " + squareRoot);
        System.out.println("Factorial (using user-defined method): " + factorialResult);
        scanner.close();
    }
}
