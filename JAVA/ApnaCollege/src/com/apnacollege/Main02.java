package com.apnacollege;

public class Main02 {
    public static void main(String[] args) {
        // Strings
        // Concatenate

        String name1 = "Aman";
        String name2 = "Akku";

        String name3 = name1 +" and "+ name2;

        System.out.println(name3);
        
        // char at
        System.out.println(name1.charAt(0));
        System.out.println(name1.charAt(1));
        System.out.println(name1.charAt(2));
    
        // Length
        System.out.println(name1.length());
        System.out.println(name2.length());
        System.out.println(name3.length());



        // replace
        String name4 = name1.replace('a','b');
        System.out.println(name4);
        System.out.println((name1));


        // substring
        System.out.println(name3.substring(0,4));
        System.out.println(name3.substring(5,9));
    }
}
