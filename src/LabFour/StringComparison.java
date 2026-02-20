package LabFour;

public class StringComparison {
    public static void main(String[] args) {
        String string1 = "Hello";
        String string2 = "Hello";
        String string3 = "World";

        // equals()
        System.out.println("string1 equals string2: " + string1.equals(string2));
        System.out.println("string1 equals string3: " + string1.equals(string3));

        // compareTo()
        System.out.println("string1 compareTo string2: " + string1.compareTo(string2));
        System.out.println("string1 compareTo string3: " + string1.compareTo(string3));

        // StringBuffer
        StringBuffer sb = new StringBuffer("Learning Java is fun!");
        System.out.println("Original: " + sb);
        System.out.println("Length: " + sb.length());

        sb.reverse();
        System.out.println("Reversed: " + sb);
    }
}
