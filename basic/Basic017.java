/*
Problem 017: Sum of Digits
Task: Write a Java program to find the sum of digits in a number.
*/

public class Basic017 {
    public static void main(String[] args) {
        int n = 5487;
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        System.out.println("Sum of digits = " + sum);
    }
}

