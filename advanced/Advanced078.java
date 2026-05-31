/*
Problem 078: Trie Insert and Search
Task: Write a Java program to implement insert and search operations in a trie.
*/

import java.util.HashMap;
import java.util.Map;

public class Advanced078 {
    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd;
    }

    static class Trie {
        TrieNode root = new TrieNode();

        void insert(String word) {
            TrieNode node = root;
            for (char ch : word.toCharArray()) {
                node = node.children.computeIfAbsent(ch, k -> new TrieNode());
            }
            node.isEnd = true;
        }

        boolean search(String word) {
            TrieNode node = root;
            for (char ch : word.toCharArray()) {
                node = node.children.get(ch);
                if (node == null) {
                    return false;
                }
            }
            return node.isEnd;
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("java");
        trie.insert("javascript");
        System.out.println(trie.search("java"));
        System.out.println(trie.search("jav"));
    }
}

