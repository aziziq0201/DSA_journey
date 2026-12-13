package com.apnacollege;


// class Animal {
abstract class Animal {
    // public void walk() {}
    abstract void walk();
    
    Animal() {
        System.out.println("You are creating a new animal \n");
    }
    public void eat() {
        System.out.println("Animal eats");
    }
}

class Horse extends Animal {
    Horse() {
        System.out.println("Created a horse");
    }
    public void walk() {
        System.out.println("Walks on 4 legs");
    }
}

class Chicken extends Animal{
    public void walk() {
        System.out.println("Walks on 2 legs !");
    }
}

// Encapsulation or data hiding
// access Modifiers

// abstraction
// show important thing and remove unwanted things


public class oops07 {
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();

        horse.eat();

        // constructor chaining cuz it run from parent class constructor

        // run time error cuz can't make animal type object  and run time error
        // Animal animal = new Animal();
        // animal.walk();

    }
}
