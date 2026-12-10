package com.apnacollege;

public class Main01 {

    public static void main(String[] args) {
        // out first program 
        System.out.println("Hello World");
        System.out.print("Hello Java");


        //Variables
        String name  = "Aman";
        int age = 30;
        String neighbour = "Akku";

        String friend = neighbour;


        //2 types primitive & non-primitive or reference


        //primitive
        /*
        byte - 1 (-128,127);
        short - 2
        int - 4 (1,2,3,4);
        long - 8
        float - 4 (3.14);
        double - 8;
        char - 2 (a,b,c,d);
        boolean - 1 (true/false); 
         */


        byte age2 = 30;
        int phone = 1234567890;
        long phone2 = 12345678900L;
        float pi = 3.14F;
        char letter = '@';
        boolean isAdult = false;



        //non-primitive types
        // string array etc
        String name2 = "Aman";
        System.out.println("\n");
        System.out.println(name2.length());
        String name3 = "apu";
        System.out.println("\n");
        System.out.println(name3.length());


        String friend2 = new String("Akku");

    }
}