/*
Problem 088: Find Missing Number
Task: Write a Java program to find the missing number in the range 1..n.
*/

public class Intermediate088 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = arr.length + 1;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int value : arr) {
            actual += value;
        }
        System.out.println("Missing Number = " + (expected - actual));
    }
}

