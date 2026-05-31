/*
Problem 013: Second Largest Element
Task: Write a Java program to find the second largest element in an array.
*/

public class Intermediate013 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 12};
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value > largest) {
                second = largest;
                largest = value;
            } else if (value > second && value != largest) {
                second = value;
            }
        }
        System.out.println("Second Largest = " + second);
    }
}

