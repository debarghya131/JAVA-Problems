/*
Problem 009: Reverse Words in a Sentence
Task: Write a Java program to reverse the order of words in a sentence.
*/

public class Intermediate009 {
    public static void main(String[] args) {
        String sentence = "Java is fun to learn";
        String[] words = sentence.split(" ");
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) {
                reversed.append(" ");
            }
        }
        System.out.println(reversed);
    }
}

