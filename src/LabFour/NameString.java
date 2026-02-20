package LabFour;

public class NameString {
    public static void main(String[] args) {
        String firstName = "Sanchit";
        String lastName = "Bishwakarma";

        int firstNameLength = firstName.length();
        int lastNameLength = lastName.length();

        System.out.println("--- String Length Demo ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Length: " + firstNameLength);
        System.out.println();
        System.out.println("Last Name: " + lastName);
        System.out.println("Length: " + lastNameLength);

        String fullName = firstName.concat(" ").concat(lastName);

        System.out.println();
        System.out.println("--- Concatenation Demo ---");
        System.out.println("Full Name: " + fullName);
        System.out.println("Length of Full Name: " + (fullName.length()-1));
    }
}