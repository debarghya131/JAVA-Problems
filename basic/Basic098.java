/*
Problem 098: Palindrome Number
Task: Write a Java program to check whether a number is a palindrome.
*/

public class Basic098 {
    public static void main(String[] args) {
        int n = 1221;
        int original = n;
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        System.out.println(original == reversed ? "Palindrome" : "Not Palindrome");
    }
}

