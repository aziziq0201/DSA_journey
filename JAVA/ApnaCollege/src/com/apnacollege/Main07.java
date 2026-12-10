package com.apnacollege;

import java.util.Scanner;
public class Main07 {
    public static void main(String[] args) {
        //LOOPS (for,do-while, while)
        // print 1-100

        // for loops

        for(int i = 1; i <= 100; i++) {
            System.out.print(i);
            System.out.print(" ");  // Here i is local variable which can be use under for loop only
        }
        System.out.println();

        // While loops 100-1
        int j = 100;
        while(j >= 1) {
            System.out.print(j);
            System.out.print(" ");
            j--;
        }
        System.out.println();

        // Do-While;
        int k = 1;
        do {
            System.out.print(k);
            System.out.print(" ");
            k++;
        }while(k <= 50);
        System.out.println();




        Scanner sc = new Scanner(System.in);
        int number;
        do {
            System.out.print("input a number : ");
            number = sc.nextInt();
            System.out.print("Here is your number : ");
            System.out.println(number);
        }while(number >= 0);
        System.out.println("The END");




        //Break && continue only used in loop like for while and do while

        int i = 0;
        while(true) {
            if (i == 3) {
                i++;
                continue;
            }
            System.out.print(i);
            System.out.print(" ");
            i++;
            if(i > 5) break;
            
        }
        System.out.println();


    }
}
