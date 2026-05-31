/*
Problem 022: Binary Search
Task: Write a Java program to perform binary search on a sorted array.
*/

public class Intermediate022 {
    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 7, 11, 15, 18, 21};
        int target = 15;
        System.out.println("Index = " + binarySearch(arr, target));
    }
}

