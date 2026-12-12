// Polymorphism
/* two types of polymorphism
first function overloading and        compile time polymorphism
second is function overwriting;         run time polymorphism
*/



package com.apnacollege;

class Student {
    String name;
    int age;
    
    public void printInfo(String name) {
        System.out.println(name);
    }

    public void printInfo(int age) {
        System.out.println(age);
    }

    public void printInfo(String name, int age) {
        System.out.println(name + " " + age);
    }
}



public class oops04 {
    public static void main() {
        Student s1 = new Student();
        s1.name = "aman";
        s1.age = 24;

        s1.printInfo(s1.age);
        s1.printInfo(s1.name);
        s1.printInfo(s1.name, s1.age);
    }
}
