package com.mcnz.maven;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Testing -> addition module
        int result = calc.add(10, 5);

        if (result == 15) {
            System.out.println("Addition Test passed");
        } else {
            System.out.println("Addition Test Failed");
        }
    }
}