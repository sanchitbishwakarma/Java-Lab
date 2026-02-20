package LabSix;

public class AutoboxingDemo {
    public static void main(String[] args) {
        int primitiveValue = 100;
        Integer wrappedValue = primitiveValue;

        System.out.println(">> Autoboxing Demo");
        System.out.println("Primitive int value: " + primitiveValue);
        System.out.println("Wrapped Integer object: " + wrappedValue);

        int unwrappedValue = wrappedValue;

        System.out.println("\n>> Unboxing Demo");
        System.out.println("Wrapped Integer object: " + wrappedValue);
        System.out.println("Unwrapped int value: " + unwrappedValue);

        System.out.println("\n>> Other Wrapper Classes");

        double primitiveDouble = 3.14;
        Double wrappedDouble = primitiveDouble;
        System.out.println("Double: " + wrappedDouble);

        char primitiveChar = 'A';
        Character wrappedChar = primitiveChar;
        System.out.println("Character: " + wrappedChar);

        boolean primitiveBoolean = true;
        Boolean wrappedBoolean = primitiveBoolean;
        System.out.println("Boolean: " + wrappedBoolean);
    }
}