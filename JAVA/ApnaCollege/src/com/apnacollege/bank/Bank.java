package com.apnacollege.bank;

// Pakages

// Access Modifiers
// public private protected and default


// main always public to start execution
// default nothing to write , same pachage can only access no extra;
// protected only subclass can be access

// private if there is something inside account class then only account class can access 

// getters and setters for private 
// getters to get private info
// setters to set private values 

public class Bank {
    public static class Account {
         public String name;
        protected String email;

        private String pwd;

        // public String getPassword() {
        //     return this.password();
        // }

        // public void setPassword (String pass()) {
        //     this.password() = pass;
        // }


    }
    
    public static void main(String args[]) {
        Account account1 = new Account();
        account1.name = "Apna College";
        account1.email = "apnacollege@gmail.com";
        // account1.pwd = "abcd123";

        // account1.setPassword("abcd");
        // System.out.println(account1.getPassword());


        
    }
}
