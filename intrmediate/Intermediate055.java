/*
Problem 055: Check Anagram
Task: Write a Java program to check whether two strings are anagrams.
*/

import java.util.Arrays;

public class Intermediate055 {
    static boolean isAnagram(String a, String b) {
        char[] first = a.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] second = b.replaceAll("\\s+", "").toLowerCase().toCharArray();
        Arrays.sort(first);
        Arrays.sort(second);
        return Arrays.equals(first, second);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent") ? "Anagram" : "Not Anagram");
    }
}

