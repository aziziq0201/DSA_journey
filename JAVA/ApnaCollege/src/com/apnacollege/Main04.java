package com.apnacollege;

public class Main04 {
    public static void main (String[] args) {
        
        //Casting

        //Implicit Casting
        double price = 100;
        double finalPrice = price + 18;

        System.out.println(finalPrice);

        // Explicit Casting
        int p = 100;
        // int fp = 100 + 18.0; // this will not work due to size issue of double under int can't fit
        int fp = 100 + (int)18.0;  
        System.out.println(fp);

        fp = 100 + (int)18.99; // After decimal it will turncate this value 
        System.out.println(fp);

        System.out.println();

        //Constants;
        int age = 30;
        age = 31;
        age = 32;

        final float PI = 3.14F; // Put constant name with upper case;
        // PI = 1.1F; // We can't change anything if we intialize we final keyword 
        // We can do if final was not present;


        System.out.println();

        // Operators
        // Arithmetic Operators;
        int a = 1;
        int b = 2;
        int sum = a+b;
        int diff = a-b;
        int mul = a*b;
        int div = a/b;
        double div2 = (double)a/(double)b;
        int mod = a % b;

        System.out.println(sum);
        System.out.println(diff);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(div2);
        System.out.println(mod);
        System.out.println(5 % 3);


        System.out.println();


        // Assignment operators is equal to used to assign values inside variable generally

        // Unary operators;
        int numb = 1;
        // numb = numb + 1;
        // System.out.println(numb);
        
        System.out.println(numb++);
        System.out.println(numb);
        System.out.println();
        System.out.println(++numb);
        System.out.println(numb);
        // There one same like unary for negative and we can use same before and after

    }
}
