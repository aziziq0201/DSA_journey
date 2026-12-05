package com.apnacollege;

public class Main4 {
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


        //Constants;
        int age = 30;
        age = 31;
        age = 32;

        final float PI = 3.14F;
        // PI = 1.1F; // We can't change anything if we intialize we final keyword 
        // We can do if final was not present;
        

    }
}
