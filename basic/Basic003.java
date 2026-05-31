/*
Problem 003: Factorial of a Number
Task: Write a Java program to calculate the factorial of a number.
*/

public class Basic003 {
    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.println("Factorial = " + factorial(n));
    }
}

