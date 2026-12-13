package com.apnacollege;

class Student {
    String name;
    static String school;

    public static void changeSchool() {
        school = "newschool";
    }
}
public class oops09 {
    public static void main(String[] args) {
        Student.school = "abc";
        Student student1 = new Student();
        student1.name = "tony";

        System.out.println(student1.school);
    }
}
