package com.apnacollege;

import java.util.Arrays;

public class Main03 {
    public static void main(String[] args) {

        // Array
        int age = 30;
        int physics = 97;
        int chem = 98;
        int eng = 95;

        int[] marks = new int[3]; // initialise with 0;
        
        System.out.println(marks[0]);

        marks[0] = 97;
        marks[1] = 98;
        marks[2] = 95;


        System.out.println(marks);  // print class and hash mixup
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println("\n");

        //Classes name should start with upper case

        //Length function
        System.out.println(marks.length);

        //Sort function; //for this we have to import java.util.Arrays 
        Arrays.sort(marks);
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println("\n");

        // We don't need new keyword to initialize array with known element; 
        
        int[] marks2 = {97,98,95};

        System.out.println();


        //2D arrays
        int[][] finalmarks = {{97,98,95},{95,95,98}};
        System.out.println(finalmarks[0][0]);
        System.out.println(finalmarks[1][1]);
    }
}
