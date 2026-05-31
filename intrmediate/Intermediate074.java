/*
Problem 074: Remove Duplicate Values
Task: Write a Java program to remove duplicate values from an array.
*/

import java.util.LinkedHashSet;
import java.util.Set;

public class Intermediate074 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> set = new LinkedHashSet<>();
        for (int value : arr) {
            set.add(value);
        }
        System.out.println(set);
    }
}

