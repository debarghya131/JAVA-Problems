/*
Problem 039: GCD and LCM
Task: Write a Java program to find the GCD and LCM of two numbers.
*/

public class Basic039 {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int gcd = gcd(a, b);
        int lcm = (a / gcd) * b;
        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }
}

