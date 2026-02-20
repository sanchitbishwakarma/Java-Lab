package LabThree;
import java.util.Scanner;

public class HighestScore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] scores = new int[4][3];
        String[] subjects = {"Math", "Science", "English"};

        System.out.println("Enter scores of 4 students in 3 subjects:");
        System.out.println("(Subjects: Math, Science, English)\n");

        for (int i = 0; i < 4; i++) {
            System.out.println("Student " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("  Enter " + subjects[j] + " score: ");
                scores[i][j] = scanner.nextInt();
            }
            System.out.println();
        }

        System.out.println("--- Score Table ---");
        System.out.println("Student\t\tMath\tScience\tEnglish");
        System.out.println("-------\t\t----\t-------\t-------");
        for (int i = 0; i < 4; i++) {
            System.out.print("Student " + (i + 1) + "\t");
            for (int j = 0; j < 3; j++) {
                System.out.print(scores[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\n--- Highest Score in Each Subject ---");

        for (int j = 0; j < 3; j++) {
            int highest = scores[0][j];  // Assume first student has highest
            int studentNumber = 1;

            // Compare with other students
            for (int i = 1; i < 4; i++) {
                if (scores[i][j] > highest) {
                    highest = scores[i][j];
                    studentNumber = i + 1;
                }
            }

            System.out.println(subjects[j] + ": Highest = " + highest +
                    " (Student " + studentNumber + ")");
        }
        scanner.close();
    }
}
