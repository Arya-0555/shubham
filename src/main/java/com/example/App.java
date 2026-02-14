package com.example;

public class App {
    // Your original method
    public int add(int a, int b) {
        return a + b;
    }

    // Adding the entry point to run the code
    public static void main(String[] args) {
        App myApp = new App(); // Create an instance to call the non-static method
        int result = myApp.add(5, 10);
        System.out.println("The sum is: " + result);
    }
}
