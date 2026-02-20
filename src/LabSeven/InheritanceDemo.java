package LabSeven;

class Animal { // super class
    public void eat() {
        System.out.println("The animal");
    }
    public void sleep() {
        System.out.println("The sleeping animal");
    }
}

class Dog extends Animal {
    @Override
    public void eat() {
        System.out.println("The dog");
    }
    public void bark() {
        System.out.println("The barking dog");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Dog dog = new Dog();

        System.out.println("== Single Inheritance Demo ==");
        dog.eat();
        dog.sleep();
        dog.bark();
    }
}