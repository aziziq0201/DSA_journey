package com.apnacollege;

// Interfaces 
interface Animal {
    int eyes = 2;  // public static and final;
    void walk();
    // void eat() {
    //     System.out.println();
    // }

    // can't make anything, no constructor non- abstract function should not be present




    // Animal() {

    // }
}

interface Herbivore {

}

class Horse implements Animal , Herbivore{
    public void walk() {
        System.out.println("Walks on 4 legs");
    }
}

public class oops08 {
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();
        
    }
}


// static - accessible for all thing public private common for class 