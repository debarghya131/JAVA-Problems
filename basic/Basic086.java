/*
Problem 086: Reverse a Number
Task: Write a Java program to reverse the digits of a number.
*/

public class Basic086 {
    public static void main(String[] args) {
        int n = 12345;
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        System.out.println("Reversed = " + reversed);
    }
}

