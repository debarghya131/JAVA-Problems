/*
Problem 024: Topological Sort
Task: Write a Java program to perform topological sorting of a DAG.
*/

import java.util.*;

public class Advanced024 {
    static void topologicalSort(List<List<Integer>> graph) {
        int n = graph.size();
        int[] indegree = new int[n];
        for (int u = 0; u < n; u++) {
            for (int v : graph.get(u)) {
                indegree[v]++;
            }
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(u + " ");
            for (int v : graph.get(u)) {
                if (--indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            graph.add(new ArrayList<>());
        }
        graph.get(5).addAll(Arrays.asList(2, 0));
        graph.get(4).addAll(Arrays.asList(0, 1));
        graph.get(2).add(3);
        graph.get(3).add(1);
        topologicalSort(graph);
    }
}

