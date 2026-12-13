//Packages

package com.apnacollege;
import java.util.*;
import com.apnacollege.bank.*;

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
public class oops06 {
    public static void main(String args[]) {
        Triangle t1 = new Triangle();   
        t1.color = "red";

        Bank.Account account1 = new Bank.Account();
        account1.name = "customer1";


    }
}
