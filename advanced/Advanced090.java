/*
Problem 090: Lowest Common Ancestor
Task: Write a Java program to find the lowest common ancestor in a binary tree.
*/

public class Advanced090 {
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node lca(Node root, int a, int b) {
        if (root == null || root.data == a || root.data == b) {
            return root;
        }
        Node left = lca(root.left, a, b);
        Node right = lca(root.right, a, b);
        if (left == null) return right;
        if (right == null) return left;
        return root;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        Node ancestor = lca(root, 4, 5);
        System.out.println(ancestor != null ? ancestor.data : "Not Found");
    }
}

