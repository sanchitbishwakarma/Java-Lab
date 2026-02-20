package LabSix;

// File: VisibilityDemo.java

class AccessModifiers {
    public int publicVar = 10; // everywhere
    private int privateVar = 20; // only within this class
    protected int protectedVar = 30; // within package and subclasses
    int defaultVar = 40; // within same package only

    public void publicMethod() {
        System.out.println("Public Method - everywhere");
    }

    private void privateMethod() {
        System.out.println("Private Method - only in this class");
    }

    protected void protectedMethod() {
        System.out.println("Protected Method - in package and subclasses");
    }

    void defaultMethod() {
        System.out.println("Default Method - in same package");
    }

    public void accessPrivate() {
        System.out.println("Private Variable (accessed via public method): " + privateVar);
        privateMethod();
    }
}

public class VisibilityDemo {
    public static void main(String[] args) {
        AccessModifiers obj = new AccessModifiers();

        System.out.println("\n[ Accessing Variables ]");
        System.out.println("Public Variable: " + obj.publicVar);
        System.out.println("Protected Variable: " + obj.protectedVar);
        System.out.println("Default Variable: " + obj.defaultVar);
//        System.out.println(obj.privateVar);  // Got Error: private access

        System.out.println("\n[ Accessing Methods ]");
        obj.publicMethod();
        obj.protectedMethod();
        obj.defaultMethod();
//         obj.privateMethod();  // Got Error: private access

        System.out.println("\n[ Accessing Private via Public Method ]");
        obj.accessPrivate();
    }
}