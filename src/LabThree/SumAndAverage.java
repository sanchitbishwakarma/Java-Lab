package LabThree;
import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        int sum = 0;
        double average;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            sum = sum + numbers[i];
        }
        average = (double) sum / 10;

        System.out.println("\n--- Results ---");
        System.out.println("Array elements: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println("\nSum = " + sum);
        System.out.println("Average = " + average);

        scanner.close();
    }
}