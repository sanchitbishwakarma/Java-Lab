package LabNine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

class Student {
    String name;
    int rollNumber;

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    // Override toString() for display
    @Override
    public String toString() {
        return "Student [Name: " + name + ", Roll Number: " + rollNumber + "]";
    }

    // Override equals() for HashSet comparison
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return rollNumber == student.rollNumber && Objects.equals(name, student.name);
    }

    // Override hashCode() for HashSet
    @Override
    public int hashCode() {
        return Objects.hash(name, rollNumber);
    }
}

public class CollectionDemo {

    public static void main(String[] args) {

        // Creating ArrayList to store Student objects
        ArrayList<Student> studentList = new ArrayList<>();

        // Adding Student objects (including duplicates)
        studentList.add(new Student("Olly", 101));
        studentList.add(new Student("Jack", 102));
        studentList.add(new Student("Oggy", 103));
        studentList.add(new Student("Olly", 101));  // Duplicate
        studentList.add(new Student("Jack", 102));    // Duplicate

        // Displaying ArrayList using for-each loop
        System.out.println("--- ArrayList (Allows Duplicates) ---");
        System.out.println("Total elements: " + studentList.size());

        for (Student student : studentList) {
            System.out.println(student);
        }

        // Creating HashSet to store Student objects
        HashSet<Student> studentSet = new HashSet<>();

        // Adding Student objects (including duplicates)
        studentSet.add(new Student("Olly", 101));
        studentSet.add(new Student("Jack", 102));
        studentSet.add(new Student("Oggy", 103));
        studentSet.add(new Student("Olly", 101));  // Duplicate - won't be added
        studentSet.add(new Student("Jack", 102));    // Duplicate - won't be added

        // Displaying HashSet
        System.out.println("\n--- HashSet (No Duplicates) ---");
        System.out.println("Total elements: " + studentSet.size());

        for (Student student : studentSet) {
            System.out.println(student);
        }
    }
}
