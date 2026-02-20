package LabEleven;

import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriteDemo {
    public static void main(String[] args) {
        String fileName = "src\\LabEleven\\output.txt";
        Scanner scanner = new Scanner(System.in);

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

            System.out.println("Enter text (type EXIT to finish):");
            String line;
            while (!(line = scanner.nextLine()).equalsIgnoreCase("EXIT")) {
                writer.write(line);
                writer.newLine();
            }

            writer.close();
            System.out.println("Data written to " + fileName);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}