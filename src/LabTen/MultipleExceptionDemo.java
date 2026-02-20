package LabTen;

public class MultipleExceptionDemo {
    public static void main(String[] args) {
        String[] numbers = {"10", "20", "thirty", "40"};

        try {
            for (int i = 0; i <= numbers.length; i++) {
                int num = Integer.parseInt(numbers[i]);
                System.out.println("Index " + i + ": " + num);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        } finally {
            System.out.println("Program execution completed.");
        }
    }
}