/*
Problem 004: Fibonacci Series
Task: Write a Java program to print the first N Fibonacci numbers.
*/

public class Basic004 {
    public static void main(String[] args) {
        int terms = 10;
        long a = 0, b = 1;
        for (int i = 0; i < terms; i++) {
            System.out.print(a);
            if (i + 1 < terms) {
                System.out.print(" ");
            }
            long c = a + b;
            a = b;
            b = c;
        }
    }
}

