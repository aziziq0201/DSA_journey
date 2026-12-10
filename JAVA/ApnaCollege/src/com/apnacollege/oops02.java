// constructor and destructor;

package com.apnacollege;

class Student {
    String name;
    int age;

    public void printInfo() {
        System.out.println(this.name);
        System.out.println(this.age);
    }


    //   //constructor
    // Student() {
    //     System.out.println("Constructor Called ! ");
    // }  // this is non-parametrized constructor if it is not created it will be automaticall created by oops;

    // parametrized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class oops02 {
    public static void main(String args[]) {
        Student s1 = new Student("aman",24);

        s1.printInfo();

        
    }
}
