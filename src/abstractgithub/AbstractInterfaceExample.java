package abstractgithub;

abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }


    abstract void makeSound(); // Abstract method (must be implemented in subclass)

    // Concrete method (already implemented, subclasses can use directly)
    void eat() {
        System.out.println(name + " is eating.");
    }
}

// Subclass extends Abstract Class
class Dog extends Animal {
    Dog(String name) {
        super(name); // calling Animal constructor
    }

    @Override
    void makeSound() { // implementing abstract method
        System.out.println(name + " says: Woof Woof!");
    }
}

// ---------- Interface ----------
interface Vehicle {
    void start();  // abstract by default
    void stop();   // abstract by default
}

// Class implements Interface
class Car implements Vehicle {
    String brand;

    Car(String brand) {
        this.brand = brand;
    }

    @Override
    public void start() {
        System.out.println(brand + " Car started with key.");
    }

    @Override
    public void stop() {
        System.out.println(brand + " Car stopped.");
    }
}


public class AbstractInterfaceExample {
    public static void main(String[] args) {

        Dog dog = new Dog("Buddy"); // ---------- Abstract Class Usage ----------
        dog.eat();       // Concrete method from abstract class
        dog.makeSound(); // Abstract method implemented in Dog

        System.out.println(); // separator

        // ---------- Interface Usage ----------
        Car car = new Car("Toyota");
        car.start(); // method from interface
        car.stop();  // method from interface
    }
}