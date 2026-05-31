/*
Problem 100: Simple Interest Calculator
Task: Write a Java program to calculate simple interest.
*/

public class Basic100 {
    public static void main(String[] args) {
        double principal = 10000;
        double rate = 7.5;
        double time = 2;
        double si = (principal * rate * time) / 100.0;
        System.out.println("Simple Interest = " + si);
    }
}

