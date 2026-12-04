package com.devops;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        App app = new App();

        System.out.println("Jenkins Day 3 Maven Project");

        System.out.println("Addition: " + app.add(10, 20));

        System.out.println("Subtraction: " + app.subtract(20, 10));

        System.out.println("Multiplication: " + app.multiply(5, 4));
    }
}
