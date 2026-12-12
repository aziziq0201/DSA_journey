// Inheritence
// base class/child class
// paarent class

// single level, multi level, hierarchial Inheritenceand hybrid inheritance

package com.apnacollege;

class Shape {
    public void area() {
        System.out.println("Displays Area");
    }
}

class Triangle extends Shape {
    String color;
    public void area(int l, int h) {
        System.out.println(1/2*l*h);
    }
}

class Circle extends Shape {
    public void area(int r) {
        System.out.println(3.14*r*r);
    }
}

class EquilateralTriangle extends Triangle {
    public void area(int l, int h) {
        System.out.println(1/2*l*h);
    }
}
public class oops05 {
    public static void main(String args[]) {
        Triangle t1 = new Triangle();
        t1.color = "red";

    }
}



// Packages
/*
good format for by writing related code 
built-in packages & */