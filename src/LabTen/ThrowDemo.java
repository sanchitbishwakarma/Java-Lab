package LabTen;

public class ThrowDemo {
    // Method that throws exception
    public static void validateAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        }
        System.out.println("Valid age: " + age);
    }

    public static void main(String[] args) {

        System.out.println("--- Throw Keyword Demo ---");

        try {
            validateAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Validation completed.");
        }
    }
}
