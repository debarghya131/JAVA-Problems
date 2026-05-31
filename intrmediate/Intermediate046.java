/*
Problem 046: Count Vowels
Task: Write a Java program to count the number of vowels in a string.
*/

public class Intermediate046 {
    public static void main(String[] args) {
        String text = "Freshers interview preparation";
        int count = 0;
        for (char ch : text.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) >= 0) {
                count++;
            }
        }
        System.out.println("Vowels = " + count);
    }
}

