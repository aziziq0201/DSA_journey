package com.apnacollege;

import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        //Maths Class;
        // 5, 6
        System.out.println(Math.max(5,6));
        System.out.println(Math.min(5,6));


        // random return random value from 0.0 to 1.0 that will be in long form 

        System.out.println((int)(Math.random()*100));


        //How to give input or take input from user;
        // Import java.util.Scanner;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age : ");
        
        int age = sc.nextInt();
        System.out.println(age);
        
        System.out.print("Enter age : ");
        float age2 = sc.nextFloat();
        System.out.println(age2);
        System.out.println();

        // To input a string
        System.out.println("Enter your name : ");
        String name =  sc.next(); // Till find a space or enter mean take just single token
        System.out.println(name);

        sc.nextLine(); // To avoid unnecessary nextline char issue same like in c use getchar();

        System.out.println("Enter your full line : ");
        String name2 =  sc.nextLine();
        System.out.println(name2);
        System.out.println();
    }
}
