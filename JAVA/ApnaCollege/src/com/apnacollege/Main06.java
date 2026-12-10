package com.apnacollege;

import java.util.Scanner;

public class Main06 {
    public static void main(String[] args) {
        // Comparison Operators;

        // a == b;
        // a != b;
        // a < b;
        // a > b;
        // a >= b;
        // a <= b;

        // Conditional statement

        //if-else-else-if

        boolean isSunUp = true;
        if(isSunUp == true)
            System.out.println("Day");
        else
            System.out.println("Night");


        // Logical Operators && || !
        // && AND
        int a = 30;
        int b = 40;
        if(a < 50 && b < 50) 
            System.out.println("Both less than 50");
        // || !


        Scanner sc = new Scanner(System.in);
        //pen = 10; notebook = 40;

        int cash = sc.nextInt();
        if(cash < 10) {
            System.out.println("Cannot buy Anything");
            System.out.println("Get more cash !");
        }
        else if(cash > 10 && cash < 50) {
            System.out.println("Can get one thing");

        }
        else 
            System.out.println("Can get both");


        
        // switch case
        int day = 2; // 1-Monday; 2-Tuesday

        switch(day) {
            case 1 :
                System.out.println("Monday");
                break;
            case 2 :
                System.out.println("Tuesday");
                break;
            default :
                System.out.println("Wed-Sun");
        }

    }
}
